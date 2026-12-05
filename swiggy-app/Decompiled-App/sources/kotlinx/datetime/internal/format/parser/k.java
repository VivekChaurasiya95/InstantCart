package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.functions.Function1;
import okio.e0;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88384a;

    public /* synthetic */ k(int i2) {
        this.f88384a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f88384a) {
            case 0:
                g gVar = (g) obj;
                gVar.getClass();
                StringBuilder sb = new StringBuilder("position ");
                sb.append(gVar.f88380a);
                sb.append(": '");
                return androidx.camera.camera2.internal.l.t(sb, (String) gVar.b.invoke(), '\'');
            case 1:
                okio.internal.i iVar = (okio.internal.i) obj;
                iVar.getClass();
                e0 e0Var = okio.internal.g.f88853d;
                return Boolean.valueOf(in.swiggy.dls.componentkit.restaurantlist.usecase.a.g(iVar.f88857a));
            case 2:
                ((okio.internal.i) obj).getClass();
                return Boolean.TRUE;
            case 3:
                ((byte[]) obj).getClass();
                throw new IllegalStateException("Android platform doesn't support SVG format.");
            case 4:
                org.jetbrains.compose.resources.o oVar = (org.jetbrains.compose.resources.o) obj;
                oVar.getClass();
                return oVar.b;
            default:
                org.jetbrains.compose.resources.vector.xmldom.a aVar = (org.jetbrains.compose.resources.vector.xmldom.a) obj;
                aVar.getClass();
                String nodeName = ((Node) aVar.f85741a).getNodeName();
                nodeName.getClass();
                return Boolean.valueOf(nodeName.equals("item"));
        }
    }
}
