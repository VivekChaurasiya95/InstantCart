package okio.internal;

import com.facebook.internal.x;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.text.StringsKt;
import okio.e0;
import okio.m;
import okio.n0;
import okio.o;
import okio.p0;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e0 f88853d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f88854a;
    public final o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f88855c;

    static {
        String str = e0.b;
        f88853d = in.swiggy.dls.componentkit.view.recycler.c.f(RemoteSettings.FORWARD_SLASH_STRING, false);
    }

    public g(ClassLoader classLoader) {
        o oVar = o.SYSTEM;
        classLoader.getClass();
        oVar.getClass();
        this.f88854a = classLoader;
        this.b = oVar;
        this.f88855c = LazyKt.lazy(new okhttp3.internal.ws.a(this, 2));
    }

    @Override // okio.o
    public final n0 appendingSink(e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.o
    public final void atomicMove(e0 e0Var, e0 e0Var2) throws IOException {
        e0Var.getClass();
        e0Var2.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.o
    public final void createDirectory(e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.o
    public final void delete(e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.o
    public final List list(e0 e0Var) throws FileNotFoundException {
        e0Var.getClass();
        e0 e0Var2 = f88853d;
        e0Var2.getClass();
        String strU = c.b(e0Var2, e0Var, true).d(e0Var2).f88826a.u();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (Pair pair : (List) this.f88855c.getF87262a()) {
            o oVar = (o) pair.f87263a;
            e0 e0Var3 = (e0) pair.b;
            try {
                List list = oVar.list(e0Var3.e(strU));
                ArrayList<e0> arrayList = new ArrayList();
                for (Object obj : list) {
                    if (in.swiggy.dls.componentkit.restaurantlist.usecase.a.g((e0) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                for (e0 e0Var4 : arrayList) {
                    e0Var4.getClass();
                    String strReplace = StringsKt.X(e0Var4.f88826a.u(), e0Var3.f88826a.u()).replace(IOUtils.DIR_SEPARATOR_WINDOWS, IOUtils.DIR_SEPARATOR_UNIX);
                    strReplace.getClass();
                    arrayList2.add(e0Var2.e(strReplace));
                }
                f0.u(arrayList2, linkedHashSet);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return CollectionsKt.E0(linkedHashSet);
        }
        m.w(e0Var, "file not found: ");
        return null;
    }

    @Override // okio.o
    public final okio.l metadataOrNull(e0 e0Var) {
        e0Var.getClass();
        if (!in.swiggy.dls.componentkit.restaurantlist.usecase.a.g(e0Var)) {
            return null;
        }
        e0 e0Var2 = f88853d;
        e0Var2.getClass();
        String strU = c.b(e0Var2, e0Var, true).d(e0Var2).f88826a.u();
        for (Pair pair : (List) this.f88855c.getF87262a()) {
            okio.l lVarMetadataOrNull = ((o) pair.f87263a).metadataOrNull(((e0) pair.b).e(strU));
            if (lVarMetadataOrNull != null) {
                return lVarMetadataOrNull;
            }
        }
        return null;
    }

    @Override // okio.o
    public final okio.k openReadOnly(e0 e0Var) throws FileNotFoundException {
        e0Var.getClass();
        if (!in.swiggy.dls.componentkit.restaurantlist.usecase.a.g(e0Var)) {
            m.w(e0Var, "file not found: ");
            return null;
        }
        e0 e0Var2 = f88853d;
        e0Var2.getClass();
        String strU = c.b(e0Var2, e0Var, true).d(e0Var2).f88826a.u();
        Iterator it = ((List) this.f88855c.getF87262a()).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            try {
                return ((o) pair.f87263a).openReadOnly(((e0) pair.b).e(strU));
            } catch (FileNotFoundException unused) {
            }
        }
        m.w(e0Var, "file not found: ");
        return null;
    }

    @Override // okio.o
    public final okio.k openReadWrite(e0 e0Var, boolean z, boolean z2) throws IOException {
        e0Var.getClass();
        throw new IOException("resources are not writable");
    }

    @Override // okio.o
    public final n0 sink(e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.o
    public final p0 source(e0 e0Var) throws IOException {
        e0Var.getClass();
        if (!in.swiggy.dls.componentkit.restaurantlist.usecase.a.g(e0Var)) {
            m.w(e0Var, "file not found: ");
            return null;
        }
        e0 e0Var2 = f88853d;
        e0Var2.getClass();
        URL resource = this.f88854a.getResource(c.b(e0Var2, e0Var, false).d(e0Var2).f88826a.u());
        if (resource == null) {
            m.w(e0Var, "file not found: ");
            return null;
        }
        URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(resource.openConnection());
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        inputStream.getClass();
        return x.G0(inputStream);
    }
}
