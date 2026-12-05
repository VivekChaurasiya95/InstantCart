package in.swiggy.android.dls.compose.addbutton;

import androidx.compose.animation.core.l0;
import androidx.compose.ui.text.x0;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.docamerapaybill.fragments.CameraFragment;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
import in.swiggy.android.mndutils.navigation.u4;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.NavSection;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class u implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44177a;

    public /* synthetic */ u(int i2) {
        this.f44177a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f44177a) {
            case 0:
                return Integer.valueOf(-((int) (((double) ((Integer) obj).intValue()) * 1.2d)));
            case 1:
                return Integer.valueOf((int) (((double) ((Integer) obj).intValue()) * 1.2d));
            case 2:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 3:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 4:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 5:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 6:
                ((x0) obj).getClass();
                return Unit.f87273a;
            case 7:
                ((x0) obj).getClass();
                return Unit.f87273a;
            case 8:
                ((x0) obj).getClass();
                return Unit.f87273a;
            case 9:
                ((x0) obj).getClass();
                return Unit.f87273a;
            case 10:
                l0 l0Var = (l0) obj;
                l0Var.getClass();
                l0Var.f2591a = 1332;
                l0Var.a(0, Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)).b = in.swiggy.android.dls.compose.utils.c.f44954a;
                l0Var.a(666, Float.valueOf(290.0f));
                return Unit.f87273a;
            case 11:
                l0 l0Var2 = (l0) obj;
                l0Var2.getClass();
                l0Var2.f2591a = 1332;
                l0Var2.a(666, Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)).b = in.swiggy.android.dls.compose.utils.c.f44954a;
                l0Var2.a(l0Var2.f2591a, Float.valueOf(290.0f));
                return Unit.f87273a;
            case 12:
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                androidx.compose.ui.semantics.z.a(b0Var);
                return Unit.f87273a;
            case 13:
                int i2 = CameraFragment.g1;
                in.swiggy.android.commons.utils.w.h("CameraFragment", "Model downloaded ready");
                return Unit.f87273a;
            case 14:
                Exception exc = (Exception) obj;
                exc.getClass();
                in.swiggy.android.commons.utils.w.i("CameraFragment", "Error closing image proxy", exc);
                return Unit.f87273a;
            case 15:
                String str = (String) obj;
                str.getClass();
                return str;
            case 16:
                String str2 = (String) obj;
                str2.getClass();
                String string = StringsKt.y0(str2).toString();
                if (string.length() <= 0) {
                    return string;
                }
                char cCharAt = string.charAt(0);
                if (Character.isLetter(cCharAt)) {
                    cCharAt = Character.toTitleCase(cCharAt);
                }
                return cCharAt + string.substring(1);
            case 17:
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c) obj;
                cVar.getClass();
                return cVar.b;
            case 18:
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                in.swiggy.android.dodigitalmenu.ui.fragment.j jVar = DoDigitalMenuFragment.Companion;
                b0Var2.getClass();
                androidx.compose.ui.semantics.z.a(b0Var2);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.e eVar = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.e) obj;
                eVar.getClass();
                return eVar.f82398d;
            case 20:
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.e eVar2 = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.e) obj;
                eVar2.getClass();
                return eVar2.f82399e;
            case 21:
                in.swiggy.android.commons.utils.w.l("DoDigitalMenuSearchViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 22:
                return Boolean.TRUE;
            case 23:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return defpackage.w.m((String) entry.getKey(), ":", CollectionsKt.b0(CollectionsKt.r0((Set) entry.getValue()), ",", null, null, null, 62));
            case 24:
                in.swiggy.android.commons.utils.w.l("e0", (Throwable) obj);
                return Unit.f87273a;
            case 25:
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                return Boolean.valueOf(weakReference.get() == null);
            case 26:
                NavSection navSection = (NavSection) obj;
                navSection.getClass();
                return navSection.getTabEntity().getData().getTitle();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.commons.utils.w.l(in.swiggy.android.doeventdetail.viewmodels.b.Z1, (Throwable) obj);
                return Unit.f87273a;
            case 28:
                ((u4) obj).getClass();
                return Unit.f87273a;
            default:
                in.swiggy.android.commons.utils.w.l("c", (Throwable) obj);
                return Unit.f87273a;
        }
    }
}
