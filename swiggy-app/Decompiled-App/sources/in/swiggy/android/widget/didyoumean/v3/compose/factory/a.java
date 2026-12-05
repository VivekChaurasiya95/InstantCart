package in.swiggy.android.widget.didyoumean.v3.compose.factory;

import android.content.Context;
import android.view.TextureView;
import androidx.camera.camera2.internal.l;
import androidx.compose.animation.c0;
import androidx.compose.animation.v;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.z;
import androidx.compose.ui.unit.d;
import androidx.compose.ui.unit.k;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.feature.listing.facets.model.i;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.discovery.facets.compose.factory.g;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70245a;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f70245a) {
            case 0:
                in.swiggy.android.widget.didyoumean.v3.compose.kit.a aVar = (in.swiggy.android.widget.didyoumean.v3.compose.kit.a) obj;
                aVar.getClass();
                return aVar.f70257a;
            case 1:
                Context context = (Context) obj;
                context.getClass();
                return new TextureView(context);
            case 2:
                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj;
                bVar.getClass();
                return bVar.f70641a;
            case 3:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.d(false);
                return Unit.f87273a;
            case 4:
                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar2 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj;
                bVar2.getClass();
                return Boolean.valueOf(bVar2.f70645f && bVar2.f70642c != null);
            case 5:
                Pair pair = (Pair) obj;
                pair.getClass();
                return l.q("\"", g.e((String) pair.f87263a), "\":\"", g.e((String) pair.b), "\"");
            case 6:
                i iVar = (i) obj;
                iVar.getClass();
                return Boolean.valueOf(iVar.b() == null);
            case 7:
                i iVar2 = (i) obj;
                iVar2.getClass();
                Integer numB = iVar2.b();
                if (numB != null) {
                    return numB;
                }
                return Integer.MAX_VALUE;
            case 8:
                i iVar3 = (i) obj;
                iVar3.getClass();
                return Integer.valueOf(iVar3.a());
            case 9:
                ((androidx.compose.animation.l) obj).getClass();
                return new v(c0.q(new com.mixpanel.android.sessionreplay.models.a(22)).a(c0.e(null, 3)), c0.t(new a(10)).a(c0.f(null, 3)));
            case 10:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 11:
                return Unit.f87273a;
            case 12:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 13:
                return Unit.f87273a;
            case 14:
                f fVar = (f) obj;
                fVar.getClass();
                return Boolean.valueOf(fVar.a().contains(q.a(GridEntity.class)));
            case 15:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 16:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case 17:
                ((com.swiggy.android.dw.renderer.compose.g) obj).getClass();
                return Unit.f87273a;
            case 18:
                w0 w0Var2 = (w0) obj;
                w0Var2.getClass();
                w0Var2.t(-1.0f);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                w0 w0Var3 = (w0) obj;
                w0Var3.getClass();
                w0Var3.G(w0Var3.s.l0() * (-1.0f));
                return Unit.f87273a;
            case 20:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                z.a(b0Var);
                return Unit.f87273a;
            case 21:
                w0 w0Var4 = (w0) obj;
                w0Var4.getClass();
                w0Var4.G(w0Var4.s.l0() * (-1.0f));
                return Unit.f87273a;
            case 22:
                w0 w0Var5 = (w0) obj;
                w0Var5.getClass();
                w0Var5.o(0.95f);
                w0Var5.t(0.97f);
                w0Var5.G(-(w0Var5.s.l0() * 1.5f));
                w0Var5.D(com.facebook.appevents.cloudbridge.c.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f));
                return Unit.f87273a;
            case 23:
                ((d) obj).getClass();
                return new k(8589934590L);
            case 24:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 25:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 26:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Unit.f87273a;
            case 28:
                ((b0) obj).getClass();
                return Unit.f87273a;
            default:
                ((b0) obj).getClass();
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a(int i2) {
        this.f70245a = i2;
    }
}
