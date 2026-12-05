package androidx.work.impl.utils;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.EditText;
import androidx.compose.runtime.y2;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import app.rive.RiveKt$Rive$8$1$1$1;
import com.amazonaws.mobileconnectors.remoteconfiguration.Attributes;
import com.amazonaws.mobileconnectors.remoteconfiguration.ConfigurationSyncCallback;
import com.amazonaws.mobileconnectors.remoteconfiguration.RemoteConfigurationManager;
import com.amazonaws.mobileconnectors.remoteconfiguration.exceptions.ConfigurationNotFoundException;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.ConfigurationDb;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.ConfigurationImpl;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.gear.LocalConfigInstanceIdGenerationHelper;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfigurationImpl;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.net.RequestThrottledException;
import com.facebook.AccessToken;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.i0;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.s1;
import com.google.android.exoplayer2.source.h0;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource$RtspPlaybackException;
import com.google.android.exoplayer2.source.rtsp.a0;
import com.google.android.exoplayer2.source.rtsp.c0;
import com.google.android.exoplayer2.source.rtsp.d0;
import com.google.android.exoplayer2.source.rtsp.x;
import com.google.android.exoplayer2.source.rtsp.y;
import com.google.android.exoplayer2.source.rtsp.z;
import com.google.android.exoplayer2.source.x0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.l0;
import com.google.common.collect.t1;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import com.google.firebase.messaging.ImageDownload;
import com.google.mlkit.genai.common.GenAiException;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import com.mixpanel.android.util.RemoteService$ServiceUnavailableException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.Charsets;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12728a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12729c;

    public /* synthetic */ c(androidx.work.impl.q qVar, UUID uuid) {
        this.f12728a = 1;
        this.b = qVar;
        this.f12729c = uuid;
    }

    private final void a() {
        com.google.android.exoplayer2.mediacodec.f fVar = (com.google.android.exoplayer2.mediacodec.f) this.f12729c;
        MediaCodec mediaCodec = (MediaCodec) this.b;
        synchronized (fVar.f17919a) {
            try {
                if (fVar.f17929l) {
                    return;
                }
                long j2 = fVar.f17928k - 1;
                fVar.f17928k = j2;
                if (j2 > 0) {
                    return;
                }
                if (j2 < 0) {
                    IllegalStateException illegalStateException = new IllegalStateException();
                    synchronized (fVar.f17919a) {
                        fVar.f17930m = illegalStateException;
                    }
                    return;
                }
                fVar.b();
                if (mediaCodec != null) {
                    try {
                        try {
                            mediaCodec.start();
                        } catch (Exception e2) {
                            IllegalStateException illegalStateException2 = new IllegalStateException(e2);
                            synchronized (fVar.f17919a) {
                                fVar.f17930m = illegalStateException2;
                            }
                        }
                    } catch (IllegalStateException e3) {
                        synchronized (fVar.f17919a) {
                            fVar.f17930m = e3;
                        }
                    }
                }
                return;
                throw th;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b() {
        String str;
        ImmutableList immutableListK;
        ImmutableList immutableListM;
        in.swiggy.android.mndutils.m mVar = (in.swiggy.android.mndutils.m) this.f12729c;
        ImmutableList immutableList = (ImmutableList) this.b;
        com.google.android.exoplayer2.source.rtsp.m mVar2 = (com.google.android.exoplayer2.source.rtsp.m) mVar.f57184c;
        mVar2.getClass();
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = mVar2.f18760g;
        SparseArray sparseArray = mVar2.f18759f;
        Pattern pattern = x.b;
        String str2 = "";
        if (!pattern.matcher((CharSequence) immutableList.get(0)).matches()) {
            Matcher matcher = x.f18821a.matcher((CharSequence) immutableList.get(0));
            com.google.android.exoplayer2.util.c.e(matcher.matches());
            String strGroup = matcher.group(1);
            strGroup.getClass();
            x.a(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            Uri.parse(strGroup2);
            int iIndexOf = immutableList.indexOf("");
            com.google.android.exoplayer2.util.c.e(iIndexOf > 0);
            List listSubList = immutableList.subList(1, iIndexOf);
            com.google.android.gms.auth.api.signin.internal.h hVar = new com.google.android.gms.auth.api.signin.internal.h(29);
            hVar.C(listSubList);
            com.google.android.exoplayer2.source.rtsp.n nVar = new com.google.android.exoplayer2.source.rtsp.n(hVar);
            new com.google.common.base.k(x.f18827h, 0).e(immutableList.subList(iIndexOf + 1, immutableList.size()));
            String strB = nVar.b("CSeq");
            strB.getClass();
            int i2 = Integer.parseInt(strB);
            com.google.android.exoplayer2.source.rtsp.m mVar3 = (com.google.android.exoplayer2.source.rtsp.m) jVar.f4174c;
            androidx.compose.foundation.lazy.staggeredgrid.j jVar2 = new androidx.compose.foundation.lazy.staggeredgrid.j(in.swiggy.android.tejas.r.ERROR_CODE_IRCTC_LANDING_FAILURE, new com.google.android.exoplayer2.source.rtsp.n(new com.google.android.gms.auth.api.signin.internal.h(mVar3.f18756c, mVar3.f18764k, i2)), str2);
            com.google.android.exoplayer2.source.rtsp.n nVar2 = (com.google.android.exoplayer2.source.rtsp.n) jVar2.b;
            int i3 = jVar2.f4173a;
            com.google.android.exoplayer2.util.c.e(nVar2.b("CSeq") != null);
            l0 l0Var = new l0();
            if (i3 == 200) {
                str = in.swiggy.android.tejas.oldapi.models.googleplace.c.OK_RESPONSE;
            } else if (i3 == 461) {
                str = "Unsupported Transport";
            } else if (i3 == 500) {
                str = "Internal Server Error";
            } else if (i3 == 505) {
                str = "RTSP Version Not Supported";
            } else if (i3 == 301) {
                str = "Move Permanently";
            } else if (i3 == 302) {
                str = "Move Temporarily";
            } else if (i3 == 400) {
                str = "Bad Request";
            } else if (i3 == 401) {
                str = "Unauthorized";
            } else if (i3 == 404) {
                str = "Not Found";
            } else {
                if (i3 != 405) {
                    switch (i3) {
                        case 454:
                            str = "Session Not Found";
                            break;
                        case 455:
                            str = "Method Not Valid In This State";
                            break;
                        case 456:
                            str = "Header Field Not Valid";
                            break;
                        case 457:
                            str = "Invalid Range";
                            break;
                        default:
                            kotlinx.io.a.w();
                            immutableListK = null;
                            break;
                    }
                    mVar3.f18762i.d(immutableListK);
                    jVar.f4173a = Math.max(jVar.f4173a, i2 + 1);
                    return;
                }
                str = "Method Not Allowed";
            }
            int i4 = com.google.android.exoplayer2.util.x.f19759a;
            Locale locale = Locale.US;
            l0Var.I("RTSP/1.0 " + i3 + " " + str);
            ImmutableListMultimap immutableListMultimap = nVar2.f18767a;
            t1 it = immutableListMultimap.e().iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                ImmutableList immutableListG = immutableListMultimap.g(str3);
                for (int i5 = 0; i5 < immutableListG.size(); i5++) {
                    l0Var.I(String.format(Locale.US, "%s: %s", str3, immutableListG.get(i5)));
                }
            }
            l0Var.I("");
            l0Var.I((String) jVar2.f4174c);
            immutableListK = l0Var.K();
            mVar3.f18762i.d(immutableListK);
            jVar.f4173a = Math.max(jVar.f4173a, i2 + 1);
            return;
        }
        Matcher matcher2 = pattern.matcher((CharSequence) immutableList.get(0));
        com.google.android.exoplayer2.util.c.e(matcher2.matches());
        String strGroup3 = matcher2.group(1);
        strGroup3.getClass();
        int i6 = Integer.parseInt(strGroup3);
        int iIndexOf2 = immutableList.indexOf("");
        com.google.android.exoplayer2.util.c.e(iIndexOf2 > 0);
        List listSubList2 = immutableList.subList(1, iIndexOf2);
        com.google.android.gms.auth.api.signin.internal.h hVar2 = new com.google.android.gms.auth.api.signin.internal.h(29);
        hVar2.C(listSubList2);
        com.google.android.exoplayer2.source.rtsp.n nVar3 = new com.google.android.exoplayer2.source.rtsp.n(hVar2);
        String strE = new com.google.common.base.k(x.f18827h, 0).e(immutableList.subList(iIndexOf2 + 1, immutableList.size()));
        String strB2 = nVar3.b("CSeq");
        strB2.getClass();
        int i7 = Integer.parseInt(strB2);
        f.b bVar = mVar2.f18755a;
        y yVar = (y) sparseArray.get(i7);
        if (yVar == null) {
            return;
        }
        sparseArray.remove(i7);
        int i8 = yVar.b;
        try {
            if (i6 != 200) {
                if (i6 != 401) {
                    if (i6 == 301 || i6 == 302) {
                        if (mVar2.n != -1) {
                            mVar2.n = 0;
                        }
                        String strB3 = nVar3.b("Location");
                        if (strB3 == null) {
                            bVar.E("Redirection without new location.", null);
                            return;
                        }
                        Uri uri = Uri.parse(strB3);
                        mVar2.f18761h = x.e(uri);
                        mVar2.f18763j = x.c(uri);
                        Uri uri2 = mVar2.f18761h;
                        String str4 = mVar2.f18764k;
                        jVar.getClass();
                        jVar.K(jVar.x(2, str4, ImmutableMap.k(), uri2));
                        return;
                    }
                } else if (mVar2.f18763j != null && !mVar2.p) {
                    ImmutableList immutableListG2 = nVar3.f18767a.g(com.google.android.exoplayer2.source.rtsp.n.a("WWW-Authenticate"));
                    if (immutableListG2.isEmpty()) {
                        throw ParserException.b("Missing WWW-Authenticate header in a 401 response.", null);
                    }
                    for (int i9 = 0; i9 < immutableListG2.size(); i9++) {
                        com.google.android.exoplayer2.util.r rVarD = x.d((String) immutableListG2.get(i9));
                        mVar2.f18766m = rVarD;
                        if (rVarD.f19746a == 2) {
                            break;
                        }
                    }
                    jVar.I();
                    mVar2.p = true;
                    return;
                }
                String strG = x.g(i8);
                StringBuilder sb = new StringBuilder(strG.length() + 12);
                sb.append(strG);
                sb.append(" ");
                sb.append(i6);
                com.google.android.exoplayer2.source.rtsp.m.d(mVar2, new RtspMediaSource$RtspPlaybackException(sb.toString()));
                return;
            }
            switch (i8) {
                case 1:
                case 3:
                case 7:
                case 8:
                case 9:
                case 11:
                case 12:
                    return;
                case 2:
                    c0 c0VarA = d0.a(strE);
                    z zVarA = z.f18831c;
                    String str5 = (String) c0VarA.f18699a.get("range");
                    if (str5 != null) {
                        try {
                            zVarA = z.a(str5);
                        } catch (ParserException e2) {
                            bVar.E("SDP format error.", e2);
                            return;
                        }
                    }
                    ImmutableList immutableListA = com.google.android.exoplayer2.source.rtsp.m.a(c0VarA, mVar2.f18761h);
                    if (immutableListA.isEmpty()) {
                        bVar.E("No playable track.", null);
                        return;
                    } else {
                        bVar.F(zVarA, immutableListA);
                        mVar2.o = true;
                        return;
                    }
                case 4:
                    ImmutableList immutableListJ = ImmutableList.j(x.b(nVar3.b("Public")));
                    if (mVar2.f18765l != null) {
                        return;
                    }
                    if (!immutableListJ.isEmpty() && !immutableListJ.contains(2)) {
                        bVar.E("DESCRIBE not supported.", null);
                        return;
                    }
                    Uri uri3 = mVar2.f18761h;
                    String str6 = mVar2.f18764k;
                    jVar.getClass();
                    jVar.K(jVar.x(2, str6, ImmutableMap.k(), uri3));
                    return;
                case 5:
                    com.google.android.exoplayer2.util.c.i(mVar2.n == 2);
                    mVar2.n = 1;
                    mVar2.q = false;
                    long j2 = mVar2.r;
                    if (j2 != -9223372036854775807L) {
                        mVar2.r(com.google.android.exoplayer2.util.x.O(j2));
                        return;
                    }
                    return;
                case 6:
                    String strB4 = nVar3.b("Range");
                    z zVarA2 = strB4 == null ? z.f18831c : z.a(strB4);
                    try {
                        String strB5 = nVar3.b("RTP-Info");
                        immutableListM = strB5 == null ? ImmutableList.m() : a0.a(mVar2.f18761h, strB5);
                    } catch (ParserException unused) {
                        immutableListM = ImmutableList.m();
                    }
                    ImmutableList immutableListJ2 = ImmutableList.j(immutableListM);
                    com.google.android.exoplayer2.util.c.i(mVar2.n == 1);
                    mVar2.n = 2;
                    if (mVar2.f18765l == null) {
                        com.google.android.exoplayer2.source.rtsp.l lVar = new com.google.android.exoplayer2.source.rtsp.l(mVar2);
                        mVar2.f18765l = lVar;
                        if (!lVar.b) {
                            lVar.b = true;
                            lVar.f18753a.postDelayed(lVar, 30000L);
                        }
                    }
                    mVar2.r = -9223372036854775807L;
                    mVar2.b.D(com.google.android.exoplayer2.util.x.D(zVarA2.f18833a), immutableListJ2);
                    return;
                case 10:
                    String strB6 = nVar3.b("Session");
                    String strB7 = nVar3.b("Transport");
                    if (strB6 == null || strB7 == null) {
                        throw ParserException.b("Missing mandatory session or transport header", null);
                    }
                    Matcher matcher3 = x.f18823d.matcher(strB6);
                    if (!matcher3.matches()) {
                        throw ParserException.b(strB6, null);
                    }
                    String strGroup4 = matcher3.group(1);
                    strGroup4.getClass();
                    String strGroup5 = matcher3.group(2);
                    if (strGroup5 != null) {
                        try {
                            Integer.parseInt(strGroup5);
                        } catch (NumberFormatException e3) {
                            throw ParserException.b(strB6, e3);
                        }
                        break;
                    }
                    com.google.android.exoplayer2.util.c.i(mVar2.n != -1);
                    mVar2.n = 1;
                    mVar2.f18764k = strGroup4;
                    mVar2.e();
                    return;
                default:
                    throw new IllegalStateException();
            }
            com.google.android.exoplayer2.source.rtsp.m.d(mVar2, new RtspMediaSource$RtspPlaybackException(e));
        } catch (ParserException e4) {
            com.google.android.exoplayer2.source.rtsp.m.d(mVar2, new RtspMediaSource$RtspPlaybackException(e4));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        RemoteConfiguration remoteConfiguration;
        long j2;
        boolean z;
        int i2;
        long j3 = -9223372036854775807L;
        String string = null;
        com.mixpanel.android.sessionreplay.models.i iVar = null;
        final int i3 = 1;
        final int i4 = 0;
        z = false;
        boolean z2 = false;
        switch (this.f12728a) {
            case 0:
                WorkDatabase workDatabase = (WorkDatabase) this.f12729c;
                androidx.work.impl.q qVar = (androidx.work.impl.q) this.b;
                androidx.work.impl.model.x xVarD = workDatabase.D();
                xVarD.getClass();
                androidx.room.x xVarA = androidx.room.x.a(0, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)");
                WorkDatabase_Impl workDatabase_Impl = xVarD.f12671a;
                workDatabase_Impl.b();
                Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
                try {
                    ArrayList arrayList = new ArrayList(cursorG.getCount());
                    while (cursorG.moveToNext()) {
                        arrayList.add(cursorG.getString(0));
                    }
                    cursorG.close();
                    xVarA.k();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        d.a(qVar, (String) it.next());
                    }
                    qVar.b.f12353d.getClass();
                    workDatabase.y().k(new androidx.work.impl.model.d("last_cancel_all_time_ms", Long.valueOf(System.currentTimeMillis())));
                    return;
                } catch (Throwable th) {
                    cursorG.close();
                    xVarA.k();
                    throw th;
                }
            case 1:
                androidx.work.impl.q qVar2 = (androidx.work.impl.q) this.b;
                String string2 = ((UUID) this.f12729c).toString();
                string2.getClass();
                d.a(qVar2, string2);
                return;
            case 2:
                RiveKt$Rive$8$1$1$1.onSurfaceTextureUpdated$lambda$0((y2) this.f12729c, (TextureView) this.b);
                return;
            case 3:
                RemoteConfigurationManager remoteConfigurationManager = (RemoteConfigurationManager) this.f12729c;
                ConfigurationSyncCallback configurationSyncCallback = (ConfigurationSyncCallback) this.b;
                ConfigurationDb configurationDb = remoteConfigurationManager.b;
                if (configurationDb == null) {
                    remoteConfiguration = null;
                } else {
                    try {
                        remoteConfiguration = configurationDb.readRemoteConfiguration(remoteConfigurationManager.f14829a);
                        if (remoteConfiguration != null) {
                            new JSONObject(remoteConfiguration.getConfiguration().getAsJsonString());
                        } else {
                            remoteConfiguration = null;
                        }
                        break;
                    } catch (ConfigurationNotFoundException unused) {
                    } catch (JSONException unused2) {
                        remoteConfigurationManager.b.deleteConfiguration();
                    }
                }
                synchronized (remoteConfigurationManager) {
                    try {
                        Attributes attributesClone = remoteConfigurationManager.f14831d.m235clone();
                        if (remoteConfigurationManager.f14834g.isSyncAllowedRightNow() || (remoteConfigurationManager.f14834g.getCause() == 10 && remoteConfigurationManager.f14833f != attributesClone.hashCode())) {
                            String entityTag = remoteConfiguration != null ? remoteConfiguration.getEntityTag() : null;
                            String string3 = remoteConfigurationManager.f14832e.getString("localConfigurationInstanceId", null);
                            if (TextUtils.isEmpty(string3)) {
                                string3 = LocalConfigInstanceIdGenerationHelper.generateLocalConfigInstanceId(UUID.randomUUID().toString());
                                SharedPreferences.Editor editorEdit = remoteConfigurationManager.f14832e.edit();
                                editorEdit.putString("localConfigurationInstanceId", string3);
                                editorEdit.apply();
                            }
                            try {
                                try {
                                    RemoteConfiguration remoteConfigurationFetch = remoteConfigurationManager.f14830c.fetch(remoteConfigurationManager.f14829a, attributesClone, entityTag, string3);
                                    remoteConfigurationManager.f14833f = attributesClone.hashCode();
                                    remoteConfigurationManager.f14834g.updateSyncTimeAfterSuccess();
                                    if (remoteConfigurationFetch.isUpdate()) {
                                        remoteConfigurationManager.b.saveConfiguration(remoteConfigurationFetch);
                                        configurationSyncCallback.onConfigurationModified(remoteConfigurationFetch.getConfiguration());
                                    } else {
                                        RemoteConfigurationImpl remoteConfigurationImpl = new RemoteConfigurationImpl(new ConfigurationImpl(remoteConfiguration.getConfiguration().getAsJsonString(), new Date()), remoteConfiguration.getAppConfigurationId(), remoteConfiguration.getOrigin(), remoteConfiguration.getEntityTag(), false);
                                        remoteConfigurationManager.b.saveConfiguration(remoteConfigurationImpl);
                                        configurationSyncCallback.onConfigurationUnmodified(remoteConfigurationImpl.getConfiguration());
                                    }
                                } catch (Exception e2) {
                                    remoteConfigurationManager.f14834g.updateSyncTimeAfterFailure();
                                    configurationSyncCallback.onFailure(e2);
                                }
                            } catch (RequestThrottledException unused3) {
                                remoteConfigurationManager.f14834g.updateSyncTimeAfterThrottle(0L);
                                configurationSyncCallback.onThrottle(remoteConfigurationManager.f14834g.getTimeToNextSyncInMS());
                            }
                        } else {
                            configurationSyncCallback.onThrottle(remoteConfigurationManager.f14834g.getTimeToNextSyncInMS());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 4:
                View view = (View) this.f12729c;
                com.facebook.appevents.aam.d dVar = (com.facebook.appevents.aam.d) this.b;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.aam.d.class)) {
                    return;
                }
                try {
                    if (view instanceof EditText) {
                        dVar.b(view);
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.appevents.aam.d.class);
                    return;
                }
            case 5:
                Integer num = (Integer) this.f12729c;
                List list = (List) this.b;
                list.getClass();
                if (CollectionsKt.N(com.facebook.appevents.cloudbridge.l.f15962a, num) || !CollectionsKt.N(com.facebook.appevents.cloudbridge.l.b, num)) {
                    return;
                }
                if (com.facebook.appevents.cloudbridge.l.f15965e >= 5) {
                    com.facebook.appevents.cloudbridge.l.b().clear();
                    com.facebook.appevents.cloudbridge.l.f15965e = 0;
                    return;
                } else {
                    com.facebook.appevents.cloudbridge.l.b().addAll(0, list);
                    com.facebook.appevents.cloudbridge.l.f15965e++;
                    return;
                }
            case 6:
                String str = (String) this.f12729c;
                Bundle bundle = (Bundle) this.b;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.codeless.c.class)) {
                    return;
                }
                try {
                    str.getClass();
                    new com.facebook.appevents.g(com.facebook.k.a(), (String) null).d(str, bundle);
                    return;
                } catch (Throwable th4) {
                    com.facebook.internal.instrument.crashshield.a.a(th4, com.facebook.appevents.codeless.c.class);
                    return;
                }
            case 7:
                com.facebook.appevents.codeless.k kVar = (com.facebook.appevents.codeless.k) this.f12729c;
                com.facebook.appevents.codeless.j jVar = (com.facebook.appevents.codeless.j) this.b;
                try {
                    if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.codeless.k.class)) {
                        return;
                    }
                    try {
                        Timer timer = kVar.f16016c;
                        if (timer != null) {
                            timer.cancel();
                        }
                        kVar.f16017d = null;
                        Timer timer2 = new Timer();
                        timer2.scheduleAtFixedRate(jVar, 0L, 1000L);
                        kVar.f16016c = timer2;
                        return;
                    } catch (Exception e3) {
                        LogInstrumentation.e(com.facebook.appevents.codeless.k.f16014e, "Error scheduling indexing job", e3);
                        return;
                    }
                } catch (Throwable th5) {
                    com.facebook.internal.instrument.crashshield.a.a(th5, com.facebook.appevents.codeless.k.class);
                    return;
                }
            case 8:
                String str2 = (String) this.f12729c;
                com.facebook.appevents.codeless.k kVar2 = (com.facebook.appevents.codeless.k) this.b;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.codeless.k.class)) {
                    return;
                }
                try {
                    str2.getClass();
                    byte[] bytes = str2.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                        messageDigest.getClass();
                        messageDigest.update(bytes);
                        byte[] bArrDigest = messageDigest.digest();
                        StringBuilder sb = new StringBuilder();
                        bArrDigest.getClass();
                        int length = bArrDigest.length;
                        while (i4 < length) {
                            byte b = bArrDigest[i4];
                            sb.append(Integer.toHexString((b >> 4) & 15));
                            sb.append(Integer.toHexString(b & 15));
                            i4++;
                        }
                        string = sb.toString();
                    } catch (NoSuchAlgorithmException unused4) {
                    }
                    Date date = AccessToken.f15879l;
                    AccessToken accessTokenV = com.facebook.appevents.f.v();
                    if (string == null || !string.equals(kVar2.f16017d)) {
                        String str3 = com.facebook.appevents.codeless.k.f16014e;
                        kVar2.b(com.google.common.util.concurrent.c.k(str2, accessTokenV, com.facebook.k.b()), string);
                        return;
                    }
                    return;
                } catch (Throwable th6) {
                    com.facebook.internal.instrument.crashshield.a.a(th6, com.facebook.appevents.codeless.k.class);
                    return;
                }
            case 9:
                String str4 = (String) this.f12729c;
                String str5 = (String) this.b;
                str5.getClass();
                HashSet hashSet = com.facebook.appevents.suggestedevents.f.f16232e;
                com.facebook.appevents.suggestedevents.a.k(str4, str5, new float[0]);
                return;
            case 10:
                e0 e0Var = (e0) this.f12729c;
                i0 i0Var = (i0) this.b;
                int i5 = e0Var.H - i0Var.b;
                e0Var.H = i5;
                if (i0Var.f17844d) {
                    e0Var.I = i0Var.f17843c;
                    e0Var.J = true;
                }
                if (i0Var.f17846f) {
                    e0Var.K = i0Var.f17845e;
                }
                if (i5 == 0) {
                    c2 c2Var = ((i1) i0Var.f17847g).f17848a;
                    if (!e0Var.l0.f17848a.p() && c2Var.p()) {
                        e0Var.m0 = -1;
                        e0Var.n0 = 0L;
                    }
                    if (!c2Var.p()) {
                        List listAsList = Arrays.asList(((s1) c2Var).f18141h);
                        com.google.android.exoplayer2.util.c.i(listAsList.size() == e0Var.o.size());
                        for (int i6 = 0; i6 < listAsList.size(); i6++) {
                            ((com.google.android.exoplayer2.d0) e0Var.o.get(i6)).b = (c2) listAsList.get(i6);
                        }
                    }
                    if (e0Var.J) {
                        if (((i1) i0Var.f17847g).b.equals(e0Var.l0.b) && ((i1) i0Var.f17847g).f17850d == e0Var.l0.s) {
                            i3 = 0;
                        }
                        if (i3 != 0) {
                            if (c2Var.p() || ((i1) i0Var.f17847g).b.a()) {
                                j3 = ((i1) i0Var.f17847g).f17850d;
                            } else {
                                i1 i1Var = (i1) i0Var.f17847g;
                                h0 h0Var = i1Var.b;
                                long j4 = i1Var.f17850d;
                                Object obj = h0Var.f18409a;
                                a2 a2Var = e0Var.n;
                                c2Var.g(obj, a2Var);
                                j3 = j4 + a2Var.f16861e;
                            }
                        }
                        j2 = j3;
                        z = i3;
                    } else {
                        j2 = -9223372036854775807L;
                        z = 0;
                    }
                    e0Var.J = false;
                    e0Var.W0((i1) i0Var.f17847g, 1, e0Var.K, false, z, e0Var.I, j2, -1);
                    return;
                }
                return;
            case 11:
                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) this.f12729c;
                final String str6 = (String) this.b;
                b0 b0Var = (b0) jVar2.f69783c;
                int i7 = com.google.android.exoplayer2.util.x.f19759a;
                com.google.android.exoplayer2.analytics.v vVar = b0Var.f17084a.r;
                final com.google.android.exoplayer2.analytics.a aVarG = vVar.g();
                vVar.i(aVarG, 1012, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.analytics.o
                    @Override // com.google.android.exoplayer2.util.h
                    public final void invoke(Object obj2) {
                        int i8 = i4;
                        String str7 = str6;
                        a aVar = aVarG;
                        c cVar = (c) obj2;
                        switch (i8) {
                            case 0:
                                cVar.onAudioDecoderReleased(aVar, str7);
                                break;
                            default:
                                cVar.onVideoDecoderReleased(aVar, str7);
                                break;
                        }
                    }
                });
                return;
            case 12:
                a();
                return;
            case 13:
                x0 x0Var = (x0) this.f12729c;
                com.google.android.exoplayer2.extractor.s sVar = (com.google.android.exoplayer2.extractor.s) this.b;
                x0Var.y = x0Var.r == null ? sVar : new com.google.android.exoplayer2.extractor.n(-9223372036854775807L);
                x0Var.z = sVar.i();
                if (x0Var.F == -1 && sVar.i() == -9223372036854775807L) {
                    z2 = true;
                }
                x0Var.A = z2;
                x0Var.B = z2 ? 7 : 1;
                x0Var.f18948g.w(x0Var.z, sVar.h(), x0Var.A);
                if (x0Var.v) {
                    return;
                }
                x0Var.z();
                return;
            case 14:
                com.google.android.exoplayer2.source.hls.playlist.b bVar = (com.google.android.exoplayer2.source.hls.playlist.b) this.f12729c;
                Uri uri = (Uri) this.b;
                bVar.f18503i = false;
                bVar.b(uri);
                return;
            case 15:
                b();
                return;
            case 16:
                com.google.android.exoplayer2.util.r rVar = (com.google.android.exoplayer2.util.r) this.f12729c;
                com.google.android.exoplayer2.upstream.o oVar = (com.google.android.exoplayer2.upstream.o) this.b;
                synchronized (rVar.f19748d) {
                    i2 = rVar.f19746a;
                    break;
                }
                oVar.a(i2);
                return;
            case 17:
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.menu.item.compose.factory.a) this.f12729c;
                com.google.android.exoplayer2.video.u uVar = (com.google.android.exoplayer2.video.u) this.b;
                b0 b0Var2 = (b0) aVar.f73123c;
                int i8 = com.google.android.exoplayer2.util.x.f19759a;
                e0 e0Var2 = b0Var2.f17084a;
                e0Var2.j0 = uVar;
                e0Var2.f17199l.f(25, new androidx.camera.core.b0(uVar, 22));
                return;
            case 18:
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar2 = (in.swiggy.android.widget.horizontal.menu.item.compose.factory.a) this.f12729c;
                final String str7 = (String) this.b;
                b0 b0Var3 = (b0) aVar2.f73123c;
                int i9 = com.google.android.exoplayer2.util.x.f19759a;
                com.google.android.exoplayer2.analytics.v vVar2 = b0Var3.f17084a.r;
                final com.google.android.exoplayer2.analytics.a aVarG2 = vVar2.g();
                vVar2.i(aVarG2, 1019, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.analytics.o
                    @Override // com.google.android.exoplayer2.util.h
                    public final void invoke(Object obj2) {
                        int i10 = i3;
                        String str8 = str7;
                        a aVar3 = aVarG2;
                        c cVar = (c) obj2;
                        switch (i10) {
                            case 0:
                                cVar.onAudioDecoderReleased(aVar3, str8);
                                break;
                            default:
                                cVar.onVideoDecoderReleased(aVar3, str8);
                                break;
                        }
                    }
                });
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar3 = (in.swiggy.android.widget.horizontal.menu.item.compose.factory.a) this.f12729c;
                Exception exc = (Exception) this.b;
                b0 b0Var4 = (b0) aVar3.f73123c;
                int i10 = com.google.android.exoplayer2.util.x.f19759a;
                com.google.android.exoplayer2.analytics.v vVar3 = b0Var4.f17084a.r;
                com.google.android.exoplayer2.analytics.a aVarG3 = vVar3.g();
                vVar3.i(aVarG3, 1030, new com.google.android.exoplayer2.analytics.q(aVarG3, exc, i3));
                return;
            case 20:
                com.google.android.exoplayer2.video.spherical.k kVar3 = (com.google.android.exoplayer2.video.spherical.k) this.f12729c;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.b;
                SurfaceTexture surfaceTexture2 = kVar3.f19893g;
                Surface surface = kVar3.f19894h;
                Surface surface2 = new Surface(surfaceTexture);
                kVar3.f19893g = surfaceTexture;
                kVar3.f19894h = surface2;
                Iterator it2 = kVar3.f19888a.iterator();
                while (it2.hasNext()) {
                    ((b0) it2.next()).f17084a.S0(surface2);
                }
                if (surfaceTexture2 != null) {
                    surfaceTexture2.release();
                }
                if (surface != null) {
                    surface.release();
                    return;
                }
                return;
            case 21:
                ((CrashlyticsCore) this.f12729c).lambda$setCustomKeys$6((Map) this.b);
                return;
            case 22:
                ((CrashlyticsCore) this.f12729c).lambda$finishInitSynchronously$9((SettingsProvider) this.b);
                return;
            case 23:
                ((CrashlyticsCore) this.f12729c).lambda$logFatalException$8((Throwable) this.b);
                return;
            case 24:
                ((CrashlyticsCore) this.f12729c).lambda$setUserId$4((String) this.b);
                return;
            case 25:
                ((ImageDownload) this.f12729c).lambda$start$0((com.google.android.gms.tasks.i) this.b);
                return;
            case 26:
                com.mixpanel.android.mpmetrics.l lVar = (com.mixpanel.android.mpmetrics.l) this.f12729c;
                com.mixpanel.android.mpmetrics.n nVar = (com.mixpanel.android.mpmetrics.n) this.b;
                try {
                    lVar.a(nVar);
                    coil3.svg.internal.a.Z("MixpanelAPI.FeatureFlagManager", "First-time event recorded successfully: ".concat(nVar.a()));
                    return;
                } catch (RemoteService$ServiceUnavailableException e4) {
                    String str8 = "Recording API failed for event " + nVar.a() + " - Service unavailable: " + e4.getMessage() + ". Event tracked locally but server may not be notified.";
                    if (coil3.svg.internal.a.P(5)) {
                        LogInstrumentation.w("MixpanelAPI.FeatureFlagManager", str8, e4);
                        return;
                    }
                    return;
                } catch (IOException e5) {
                    String str9 = "Recording API failed for event " + nVar.a() + " - Network error: " + e5.getMessage() + ". Event tracked locally but server may not be notified.";
                    if (coil3.svg.internal.a.P(5)) {
                        LogInstrumentation.w("MixpanelAPI.FeatureFlagManager", str9, e5);
                        return;
                    }
                    return;
                } catch (JSONException e6) {
                    coil3.svg.internal.a.x("MixpanelAPI.FeatureFlagManager", "Recording API failed for event " + nVar.a() + " - Invalid request data: " + e6.getMessage() + ". This may indicate a bug.", e6);
                    return;
                } catch (Exception e7) {
                    coil3.svg.internal.a.x("MixpanelAPI.FeatureFlagManager", "Recording API failed for event " + nVar.a() + " - Unexpected error: " + e7.getClass().getName() + ComposeSessionReplayConstants.Formats.COLON_SPACE + e7.getMessage(), e7);
                    return;
                }
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                com.mixpanel.android.sessionreplay.models.f fVar = (com.mixpanel.android.sessionreplay.models.f) this.f12729c;
                com.mixpanel.android.sessionreplay.tracking.b bVar2 = (com.mixpanel.android.sessionreplay.tracking.b) this.b;
                double time = new Date().getTime() / 1000.0d;
                Point point = fVar.f23663a;
                com.mixpanel.android.sessionreplay.models.i iVar2 = new com.mixpanel.android.sessionreplay.models.i(3, new com.mixpanel.android.sessionreplay.models.s(point.x, point.y), (long) ((time * 1000.0d) - 800.0d));
                ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.DEBUG, "Received touch event: " + iVar2);
                bVar2.f23800a.J(iVar2);
                return;
            case 28:
                com.mixpanel.android.sessionreplay.models.e eVar = (com.mixpanel.android.sessionreplay.models.e) this.f12729c;
                com.mixpanel.android.sessionreplay.tracking.b bVar3 = (com.mixpanel.android.sessionreplay.tracking.b) this.b;
                boolean z3 = eVar.b;
                byte[] bArr = eVar.f23661a;
                if (z3) {
                    kotlinx.serialization.json.r rVar2 = com.mixpanel.android.sessionreplay.utils.f.f23833a;
                    try {
                        String strEncodeToString = Base64.encodeToString(bArr, 2);
                        strEncodeToString.getClass();
                        String strC = kotlin.text.r.c("\n            {\n                \"type\": 2,\n                \"data\": {\n                    \"discriminator\": \"node\",\n                    \"node\": {\n                        \"type\": 0,\n                        \"childNodes\": [\n                            {\n                                \"type\": 1,\n                                \"name\": \"html\",\n                                \"publicId\": \"\",\n                                \"systemId\": \"\",\n                                \"id\": 2\n                            },\n                            {\n                                \"type\": 2,\n                                \"tagName\": \"html\",\n                                \"childNodes\": [\n                                    {\n                                        \"type\": 2,\n                                        \"tagName\": \"head\",\n                                        \"attributes\": {},\n                                        \"childNodes\": [\n                                            {\n                                                \"type\": 2,\n                                                \"tagName\": \"style\",\n                                                \"attributes\": {},\n                                                \"childNodes\": [\n                                                    {\n                                                        \"type\": 3,\n                                                        \"textContent\": \"body { display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0px;}.phone {  padding: 10px; border-radius: 50px; background-color: rgb(51, 51, 51); box-shadow: rgba(0, 0, 0, 0.1) 0px 4px 6px; position: relative; overflow: hidden; }.phone::before, .phone::after { position: absolute; background-color: rgb(0, 0, 0); width: 50px; height: 4px; border-radius: 2px; }.phone::before { top: 8px; left: 50%; transform: translateX(-50%); }.phone::after { bottom: 8px; left: 50%; transform: translateX(-50%); }.screen { width: 100%; height: 100%; display: flex; justify-content: center; align-items: center; background-color: white; border-radius: 40px; }.screen img { width: 100%; height: auto; border-radius: 40px; }\",\n                                                        \"isStyle\": true,\n                                                        \"id\": 18\n                                                    }\n                                                ],\n                                                \"id\": 17\n                                            }\n                                        ],\n                                        \"id\": 4\n                                    },\n                                   {\n                                      \"type\":2,\n                                      \"tagName\":\"body\",\n                                      \"attributes\":{\n                                         \n                                      },\n                                      \"childNodes\":[\n                                         {\n                                            \"type\":2,\n                                            \"tagName\":\"div\",\n                                            \"attributes\":{\n                                               \"class\":\"phone\"\n                                            },\n                                            \"childNodes\":[\n                                               {\n                                                  \"type\":2,\n                                                  \"tagName\":\"div\",\n                                                  \"attributes\":{\n                                                     \"class\":\"screen\"\n                                                  },\n                                                  \"childNodes\":[\n                                                     {\n                                                        \"type\":2,\n                                                        \"tagName\":\"img\",\n                                                        \"attributes\":{\n                                                           \"src\":\"data:image/png;base64," + strEncodeToString + "\"\n                                                        },\n                                                        \"childNodes\":[\n                                                           \n                                                        ],\n                                                        \"id\":28\n                                                     }\n                                                  ],\n                                                  \"id\":29\n                                               }\n                                            ],\n                                            \"id\":27\n                                         }\n                                      ],\n                                      \"id\":25\n                                   }\n                                ],\n                                \"id\": 3\n                            }\n                        ],\n                        \"id\": 1\n                    }\n                },\n                \"timestamp\": " + new Date().getTime() + "\n            }\n            ");
                        kotlinx.serialization.json.r rVar3 = com.mixpanel.android.sessionreplay.utils.f.f23833a;
                        rVar3.getClass();
                        Object objB = rVar3.b(strC, com.mixpanel.android.sessionreplay.models.i.Companion.serializer());
                        ((com.mixpanel.android.sessionreplay.models.i) objB).f23679c = new Date().getTime();
                        iVar = (com.mixpanel.android.sessionreplay.models.i) objB;
                    } catch (Exception e8) {
                        ArrayList arrayList3 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                        com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, w.k("Error decoding main event JSON: ", e8.getMessage()));
                        com.mixpanel.android.sessionreplay.utils.a aVar4 = com.mixpanel.android.sessionreplay.utils.b.f23823a;
                        JSONObject jSONObject = new JSONObject();
                        String message = e8.getMessage();
                        if (message == null) {
                            message = "Unknown error";
                        }
                        jSONObject.put("Error", message);
                        com.mixpanel.android.sessionreplay.utils.a.a(aVar4, "[SR] Error: Decoding Main Session Event", jSONObject);
                    }
                } else {
                    kotlinx.serialization.json.r rVar4 = com.mixpanel.android.sessionreplay.utils.f.f23833a;
                    EmptyList emptyList = EmptyList.f87280a;
                    iVar = new com.mixpanel.android.sessionreplay.models.i(3, new com.mixpanel.android.sessionreplay.models.o(emptyList, kotlin.collections.z.c(new com.mixpanel.android.sessionreplay.models.m(androidx.compose.ui.unit.a.q("src", w.k("data:image/png;base64,", Base64.encodeToString(bArr, 2))))), emptyList, emptyList), new Date().getTime());
                }
                if (iVar != null) {
                    bVar3.f23800a.J(iVar);
                    return;
                }
                return;
            default:
                ((com.moengage.analytics.internal.h) this.f12729c).e((com.moengage.core.internal.model.analytics.c) this.b);
                return;
        }
    }

    public /* synthetic */ c(int i2, Object obj, Object obj2) {
        this.f12728a = i2;
        this.f12729c = obj;
        this.b = obj2;
    }
}
