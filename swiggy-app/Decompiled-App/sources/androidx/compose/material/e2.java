package androidx.compose.material;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilderFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e2 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5544a;
    public final /* synthetic */ androidx.compose.ui.unit.d b;

    public /* synthetic */ e2(androidx.compose.ui.unit.d dVar, int i2) {
        this.f5544a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5544a;
        androidx.compose.ui.unit.d dVar = this.b;
        switch (i2) {
            case 0:
                ((Float) obj).getClass();
                return Float.valueOf(dVar.v0(56.0f));
            case 1:
                ((Integer) obj).getClass();
                float f2 = in.swiggy.android.widget.cart.crouton.compose.d.b;
                return Integer.valueOf((int) dVar.v0(-75.0f));
            case 2:
                ((Integer) obj).getClass();
                float f3 = in.swiggy.android.widget.cart.crouton.compose.d.b;
                return Integer.valueOf((int) dVar.v0(-75.0f));
            default:
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
                documentBuilderFactoryNewInstance.setNamespaceAware(true);
                Element documentElement = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new InputSource(new ByteArrayInputStream(bArr))).getDocumentElement();
                documentElement.getClass();
                org.jetbrains.compose.resources.vector.xmldom.a aVar = new org.jetbrains.compose.resources.vector.xmldom.a(documentElement);
                dVar.getClass();
                com.payu.crashlogger.request.i iVar = new com.payu.crashlogger.request.i();
                iVar.f25131a = new ArrayList();
                float fE = org.jetbrains.compose.resources.vector.a.e(org.jetbrains.compose.resources.vector.c.b(aVar, ComposeSessionReplayConstants.CSS.WIDTH), dVar);
                float fE2 = org.jetbrains.compose.resources.vector.a.e(org.jetbrains.compose.resources.vector.c.b(aVar, ComposeSessionReplayConstants.CSS.HEIGHT), dVar);
                String strB = org.jetbrains.compose.resources.vector.c.b(aVar, "viewportWidth");
                float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float f5 = strB != null ? Float.parseFloat(strB) : 0.0f;
                String strB2 = org.jetbrains.compose.resources.vector.c.b(aVar, "viewportHeight");
                if (strB2 != null) {
                    f4 = Float.parseFloat(strB2);
                }
                androidx.compose.ui.graphics.vector.e eVar = new androidx.compose.ui.graphics.vector.e(fE, fE2, f5, f4, 0L, 0, Intrinsics.e(org.jetbrains.compose.resources.vector.c.b(aVar, "autoMirrored"), "true"), 97);
                org.jetbrains.compose.resources.vector.c.e(aVar, eVar, iVar);
                return new org.jetbrains.compose.resources.f(eVar.c());
        }
    }
}
