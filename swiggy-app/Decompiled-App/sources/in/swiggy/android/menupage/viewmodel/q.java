package in.swiggy.android.menupage.viewmodel;

import android.view.View;
import android.view.ViewParent;
import com.airbnb.lottie.LottieAnimationView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.mvvm.viewmodels.a0;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EdpEntityMastHeadWidgetItem;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56928a;

    public /* synthetic */ q(int i2) {
        this.f56928a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f56928a) {
            case 0:
                in.swiggy.android.commons.utils.w.l("MenuFragmentViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 1:
                in.swiggy.android.commons.utils.w.l("MenuSearchViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 2:
                in.swiggy.android.commons.utils.w.l("MenuTabSectionViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 3:
                Throwable th = (Throwable) obj;
                th.getClass();
                in.swiggy.android.commons.utils.w.l("MenuFilterInlineViewModelV2", th);
                return Unit.f87273a;
            case 4:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 5:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 6:
                String str = (String) obj;
                str.getClass();
                return str;
            case 7:
                ((View) obj).getClass();
                return Boolean.TRUE;
            case 8:
                in.swiggy.android.mrocrouton.a aVar = (in.swiggy.android.mrocrouton.a) obj;
                aVar.getClass();
                return aVar.b;
            case 9:
                in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 10:
                MroCartEntry mroCartEntry = (MroCartEntry) obj;
                mroCartEntry.getClass();
                return defpackage.w.m(mroCartEntry.getContext().getScope(), ":", mroCartEntry.getContext().getRestaurantId());
            case 11:
                MroCartEntry mroCartEntry2 = (MroCartEntry) obj;
                mroCartEntry2.getClass();
                return defpackage.w.m(mroCartEntry2.getContext().getScope(), ":", mroCartEntry2.getContext().getRestaurantId());
            case 12:
                return Unit.f87273a;
            case 13:
                in.swiggy.android.commons.utils.w.l(kotlin.jvm.internal.q.a(a0.class).f(), (Throwable) obj);
                return Unit.f87273a;
            case 14:
                Object obj2 = (ViewParent) obj;
                obj2.getClass();
                View view = obj2 instanceof View ? (View) obj2 : null;
                if (view != null) {
                    return view.getParent();
                }
                return null;
            case 15:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 16:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 17:
                ((Integer) obj).intValue();
                int i2 = EdpEntityMastHeadWidgetItem.f58499j;
                return Unit.f87273a;
            case 18:
                String str2 = (String) obj;
                str2.getClass();
                return str2;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((com.swiggy.android.dw.renderer.view.utils.analytics.a) obj).getClass();
                return Unit.f87273a;
            case 20:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
                lottieAnimationView.getClass();
                lottieAnimationView.m();
                return Unit.f87273a;
            case 21:
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) obj;
                lottieAnimationView2.getClass();
                lottieAnimationView2.i();
                return Unit.f87273a;
            case 22:
                ((com.swiggy.android.dw.renderer.view.utils.analytics.a) obj).getClass();
                return Unit.f87273a;
            case 23:
                ((Long) obj).longValue();
                return Unit.f87273a;
            case 24:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 25:
                in.swiggy.android.commons.utils.w.l("FoodBytesViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 26:
                String str3 = (String) obj;
                str3.getClass();
                return str3.length() == 0 ? "null" : str3;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                String str4 = (String) obj;
                str4.getClass();
                return str4.length() == 0 ? "null" : str4;
            case 28:
                String str5 = (String) obj;
                str5.getClass();
                return str5.length() == 0 ? "null" : str5;
            default:
                String str6 = (String) obj;
                str6.getClass();
                return str6.length() == 0 ? "null" : str6;
        }
    }
}
