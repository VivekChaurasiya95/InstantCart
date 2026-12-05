package okhttp3.internal.ws;

import in.swiggy.dls.componentkit.view.recycler.c;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.datetime.internal.format.parser.k;
import okio.e0;
import okio.internal.g;
import okio.internal.l;
import okio.o;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88810a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f88810a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        int iU;
        Pair pair;
        int i2 = this.f88810a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return RealWebSocket.finishReader$lambda$0$0((WebSocketWriter) obj);
            case 1:
                return RealWebSocket.writeOneFrame$lambda$0$0((RealWebSocket) obj);
            default:
                g gVar = (g) obj;
                ClassLoader classLoader = gVar.f88854a;
                o oVar = gVar.b;
                Enumeration<URL> resources = classLoader.getResources("");
                resources.getClass();
                ArrayList list = Collections.list(resources);
                list.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    Pair pair2 = null;
                    if (!it.hasNext()) {
                        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                        resources2.getClass();
                        ArrayList<URL> list2 = Collections.list(resources2);
                        list2.getClass();
                        ArrayList arrayList2 = new ArrayList();
                        for (URL url : list2) {
                            url.getClass();
                            String string = url.toString();
                            string.getClass();
                            if (x.x(string, "jar:file:", false) && (iU = StringsKt.U(6, string, "!")) != -1) {
                                String str = e0.b;
                                pair = new Pair(l.e(c.g(new File(URI.create(string.substring(4, iU)))), oVar, new k(1)), g.f88853d);
                            } else {
                                pair = null;
                            }
                            if (pair != null) {
                                arrayList2.add(pair);
                            }
                        }
                        return CollectionsKt.j0(arrayList2, arrayList);
                    }
                    URL url2 = (URL) it.next();
                    url2.getClass();
                    if (Intrinsics.e(url2.getProtocol(), "file")) {
                        String str2 = e0.b;
                        pair2 = new Pair(oVar, c.g(new File(url2.toURI())));
                    }
                    if (pair2 != null) {
                        arrayList.add(pair2);
                    }
                }
                break;
        }
    }
}
