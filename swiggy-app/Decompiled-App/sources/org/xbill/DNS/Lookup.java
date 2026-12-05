package org.xbill.DNS;

import com.google.gson.internal.c;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.PrintStream;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class Lookup {
    static /* synthetic */ Class class$org$xbill$DNS$Lookup;
    private static Map defaultCaches;
    private static int defaultNdots;
    private static Resolver defaultResolver;
    private static Name[] defaultSearchPath;
    private static final Name[] noAliases = new Name[0];
    private List aliases;
    private Record[] answers;
    private boolean badresponse;
    private String badresponse_error;
    private Cache cache;
    private int credibility;
    private int dclass;
    private boolean done;
    private boolean doneCurrent;
    private String error;
    private boolean foundAlias;
    private int iterations;
    private Name name;
    private boolean nametoolong;
    private boolean networkerror;
    private boolean nxdomain;
    private boolean referral;
    private Resolver resolver;
    private int result;
    private Name[] searchPath;
    private boolean temporary_cache;
    private boolean timedout;
    private int type;
    private boolean verbose;

    static {
        refreshDefault();
    }

    public Lookup(Name name, int i2, int i3) throws Throwable {
        Type.check(i2);
        DClass.check(i3);
        if (!Type.isRR(i2) && i2 != 255) {
            c.t("Cannot query for meta-types other than ANY");
            throw null;
        }
        this.name = name;
        this.type = i2;
        this.dclass = i3;
        Class clsClass$ = class$org$xbill$DNS$Lookup;
        if (clsClass$ == null) {
            clsClass$ = class$("org.xbill.DNS.Lookup");
            class$org$xbill$DNS$Lookup = clsClass$;
        }
        synchronized (clsClass$) {
            this.resolver = getDefaultResolver();
            this.searchPath = getDefaultSearchPath();
            this.cache = getDefaultCache(i3);
        }
        this.credibility = 3;
        this.verbose = Options.check("verbose");
        this.result = -1;
    }

    private void checkDone() {
        if (!this.done || this.result == -1) {
            StringBuffer stringBuffer = new StringBuffer("Lookup of ");
            stringBuffer.append(this.name);
            stringBuffer.append(" ");
            StringBuffer stringBuffer2 = new StringBuffer(stringBuffer.toString());
            if (this.dclass != 1) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(DClass.string(this.dclass));
                stringBuffer3.append(" ");
                stringBuffer2.append(stringBuffer3.toString());
            }
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(Type.string(this.type));
            stringBuffer4.append(" isn't done");
            stringBuffer2.append(stringBuffer4.toString());
            throw new IllegalStateException(stringBuffer2.toString());
        }
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    private void follow(Name name, Name name2) {
        this.foundAlias = true;
        this.badresponse = false;
        this.networkerror = false;
        this.timedout = false;
        this.nxdomain = false;
        this.referral = false;
        int i2 = this.iterations + 1;
        this.iterations = i2;
        if (i2 >= 10 || name.equals(name2)) {
            this.result = 1;
            this.error = "CNAME loop";
            this.done = true;
        } else {
            if (this.aliases == null) {
                this.aliases = new ArrayList();
            }
            this.aliases.add(name2);
            lookup(name);
        }
    }

    public static synchronized Cache getDefaultCache(int i2) {
        Cache cache;
        DClass.check(i2);
        cache = (Cache) defaultCaches.get(Mnemonic.toInteger(i2));
        if (cache == null) {
            cache = new Cache(i2);
            defaultCaches.put(Mnemonic.toInteger(i2), cache);
        }
        return cache;
    }

    public static synchronized Resolver getDefaultResolver() {
        return defaultResolver;
    }

    public static synchronized Name[] getDefaultSearchPath() {
        return defaultSearchPath;
    }

    private void lookup(Name name) {
        SetResponse setResponseLookupRecords = this.cache.lookupRecords(name, this.type, this.credibility);
        if (this.verbose) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer("lookup ");
            stringBuffer.append(name);
            stringBuffer.append(" ");
            stringBuffer.append(Type.string(this.type));
            printStream.println(stringBuffer.toString());
            System.err.println(setResponseLookupRecords);
        }
        processResponse(name, setResponseLookupRecords);
        if (this.done || this.doneCurrent) {
            return;
        }
        Message messageNewQuery = Message.newQuery(Record.newRecord(name, this.type, this.dclass));
        try {
            Message messageSend = this.resolver.send(messageNewQuery);
            int rcode = messageSend.getHeader().getRcode();
            if (rcode != 0 && rcode != 3) {
                this.badresponse = true;
                this.badresponse_error = Rcode.string(rcode);
                return;
            }
            if (!messageNewQuery.getQuestion().equals(messageSend.getQuestion())) {
                this.badresponse = true;
                this.badresponse_error = "response does not match query";
                return;
            }
            SetResponse setResponseAddMessage = this.cache.addMessage(messageSend);
            if (setResponseAddMessage == null) {
                setResponseAddMessage = this.cache.lookupRecords(name, this.type, this.credibility);
            }
            if (this.verbose) {
                PrintStream printStream2 = System.err;
                StringBuffer stringBuffer2 = new StringBuffer("queried ");
                stringBuffer2.append(name);
                stringBuffer2.append(" ");
                stringBuffer2.append(Type.string(this.type));
                printStream2.println(stringBuffer2.toString());
                System.err.println(setResponseAddMessage);
            }
            processResponse(name, setResponseAddMessage);
        } catch (IOException e2) {
            if (e2 instanceof InterruptedIOException) {
                this.timedout = true;
            } else {
                this.networkerror = true;
            }
        }
    }

    private void processResponse(Name name, SetResponse setResponse) {
        if (setResponse.isSuccessful()) {
            RRset[] rRsetArrAnswers = setResponse.answers();
            ArrayList arrayList = new ArrayList();
            for (RRset rRset : rRsetArrAnswers) {
                Iterator itRrs = rRset.rrs();
                while (itRrs.hasNext()) {
                    arrayList.add(itRrs.next());
                }
            }
            this.result = 0;
            this.answers = (Record[]) arrayList.toArray(new Record[arrayList.size()]);
            this.done = true;
            return;
        }
        if (setResponse.isNXDOMAIN()) {
            this.nxdomain = true;
            this.doneCurrent = true;
            if (this.iterations > 0) {
                this.result = 3;
                this.done = true;
                return;
            }
            return;
        }
        if (setResponse.isNXRRSET()) {
            this.result = 4;
            this.answers = null;
            this.done = true;
        } else {
            if (setResponse.isCNAME()) {
                follow(setResponse.getCNAME().getTarget(), name);
                return;
            }
            if (!setResponse.isDNAME()) {
                if (setResponse.isDelegation()) {
                    this.referral = true;
                }
            } else {
                try {
                    follow(name.fromDNAME(setResponse.getDNAME()), name);
                } catch (NameTooLongException unused) {
                    this.result = 1;
                    this.error = "Invalid DNAME target";
                    this.done = true;
                }
            }
        }
    }

    public static synchronized void refreshDefault() {
        try {
            defaultResolver = new ExtendedResolver();
            defaultSearchPath = ResolverConfig.getCurrentConfig().searchPath();
            defaultCaches = new HashMap();
            defaultNdots = ResolverConfig.getCurrentConfig().ndots();
        } catch (UnknownHostException unused) {
            throw new RuntimeException("Failed to initialize resolver");
        }
    }

    private final void reset() {
        this.iterations = 0;
        this.foundAlias = false;
        this.done = false;
        this.doneCurrent = false;
        this.aliases = null;
        this.answers = null;
        this.result = -1;
        this.error = null;
        this.nxdomain = false;
        this.badresponse = false;
        this.badresponse_error = null;
        this.networkerror = false;
        this.timedout = false;
        this.nametoolong = false;
        this.referral = false;
        if (this.temporary_cache) {
            this.cache.clearCache();
        }
    }

    private void resolve(Name name, Name name2) {
        this.doneCurrent = false;
        if (name2 != null) {
            try {
                name = Name.concatenate(name, name2);
            } catch (NameTooLongException unused) {
                this.nametoolong = true;
                return;
            }
        }
        lookup(name);
    }

    public static synchronized void setDefaultResolver(Resolver resolver) {
        defaultResolver = resolver;
    }

    public int getResult() {
        checkDone();
        return this.result;
    }

    public Record[] run() {
        if (this.done) {
            reset();
        }
        if (!this.name.isAbsolute()) {
            Name[] nameArr = this.searchPath;
            Name name = this.name;
            if (nameArr != null) {
                if (name.labels() > defaultNdots) {
                    resolve(this.name, Name.root);
                }
                if (!this.done) {
                    int i2 = 0;
                    while (true) {
                        Name[] nameArr2 = this.searchPath;
                        if (i2 >= nameArr2.length) {
                            break;
                        }
                        resolve(this.name, nameArr2[i2]);
                        if (this.done) {
                            return this.answers;
                        }
                        if (this.foundAlias) {
                            break;
                        }
                        i2++;
                    }
                } else {
                    return this.answers;
                }
            } else {
                resolve(name, Name.root);
            }
        } else {
            resolve(this.name, null);
        }
        if (!this.done) {
            if (this.badresponse) {
                this.result = 2;
                this.error = this.badresponse_error;
                this.done = true;
            } else if (this.timedout) {
                this.result = 2;
                this.error = "timed out";
                this.done = true;
            } else if (this.networkerror) {
                this.result = 2;
                this.error = "network error";
                this.done = true;
            } else if (this.nxdomain) {
                this.result = 3;
                this.done = true;
            } else if (this.referral) {
                this.result = 1;
                this.error = CTAData.TYPE_REFERRAL;
                this.done = true;
            } else if (this.nametoolong) {
                this.result = 1;
                this.error = "name too long";
                this.done = true;
            }
        }
        return this.answers;
    }

    public Lookup(String str, int i2) throws TextParseException {
        this(Name.fromString(str), i2, 1);
    }
}
