package in.swiggy.android.feature.collection.compose;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.material.g;
import androidx.databinding.h;
import androidx.databinding.z;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.home.stackedwidget.StackedItemViewPager;
import in.swiggy.android.feature.kycDownloader.KycDownloaderBottomSheetFragment;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.mxn.databinding.n2;
import io.reactivex.m;
import io.reactivex.t;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements io.reactivex.functions.b, io.reactivex.functions.c, androidx.asynclayoutinflater.view.e, com.google.android.gms.tasks.f, com.google.android.gms.tasks.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48025a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f48025a = i2;
        this.b = obj;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f48025a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((androidx.compose.animation.core.a) obj2).invoke(obj);
                break;
            case 1:
                ((in.swiggy.android.dodigitalmenu.navigator.b) obj2).invoke(obj);
                break;
            case 2:
                ((in.swiggy.android.dodigitalmenu.navigator.b) obj2).invoke(obj);
                break;
            case 3:
                ((in.swiggy.android.dosplitbill.presentation.ui.b) obj2).invoke(obj);
                break;
            case 4:
                ((in.swiggy.android.feature.filters.viewmodel.e) obj2).invoke(obj);
                break;
            case 5:
                ((in.swiggy.android.feature.filters.viewmodel.e) obj2).invoke(obj);
                break;
            case 6:
                ((in.swiggy.android.feature.home.helpers.a) obj2).invoke(obj);
                break;
            case 7:
                ((in.swiggy.android.feature.home.helpers.a) obj2).invoke(obj);
                break;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            default:
                ((in.swiggy.android.dls.span.d) obj2).invoke(obj);
                break;
            case 14:
                ((in.swiggy.android.feature.progressivebanner.f) obj2).invoke(obj);
                break;
            case 15:
                ((in.swiggy.android.dodigitalmenu.navigator.b) obj2).invoke(obj);
                break;
            case 16:
                ((in.swiggy.android.feature.search.instamart.d) obj2).invoke(obj);
                break;
            case 17:
                ((in.swiggy.android.feature.search.instamart.d) obj2).invoke(obj);
                break;
            case 18:
                ((in.swiggy.android.dodigitalmenu.navigator.b) obj2).invoke(obj);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.android.feature.menuv2.viewmodel.c) obj2).invoke(obj);
                break;
            case 20:
                ((in.swiggy.android.dodigitalmenu.navigator.b) obj2).invoke(obj);
                break;
            case 21:
                ((in.swiggy.android.feature.menuv2.viewmodel.c) obj2).invoke(obj);
                break;
            case 22:
                ((in.swiggy.android.giftingCart.b) obj2).invoke(obj);
                break;
            case 23:
                ((in.swiggy.android.food.feature.offers.bottomsheet.a) obj2).invoke(obj);
                break;
            case 24:
                ((androidx.compose.animation.core.a) obj2).invoke(obj);
                break;
            case 25:
                ((in.swiggy.android.food.feature.offers.bottomsheet.a) obj2).invoke(obj);
                break;
            case 26:
                ((in.swiggy.android.instamartcommons.fragments.splitPageOverlay.f) obj2).invoke(obj);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((in.swiggy.android.food.feature.offers.bottomsheet.a) obj2).invoke(obj);
                break;
            case 28:
                ((r1) obj2).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        int i2 = this.f48025a;
        Object obj2 = this.b;
        switch (i2) {
            case 8:
                obj.getClass();
                ((in.swiggy.android.dosplitbill.presentation.ui.b) obj2).invoke(obj);
                return Boolean.TRUE;
            case 9:
                obj.getClass();
                return (m) ((in.swiggy.android.feature.home.helpers.a) obj2).invoke(obj);
            default:
                obj.getClass();
                return (t) ((in.swiggy.android.feature.home.helpers.b) obj2).invoke(obj);
        }
    }

    @Override // androidx.asynclayoutinflater.view.e
    public void b(int i2, View view, ViewGroup viewGroup) {
        g gVar = (g) this.b;
        int i3 = StackedItemViewPager.f49067j;
        view.getClass();
        z zVarA = h.a(view);
        if (zVarA instanceof n2) {
            gVar.invoke(zVarA);
        }
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        KycDownloaderBottomSheetFragment kycDownloaderBottomSheetFragment = (KycDownloaderBottomSheetFragment) this.b;
        w.l("KycDownloaderBottomSheetFragment", exc);
        kycDownloaderBottomSheetFragment.v1().M3();
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        ((in.swiggy.android.dodigitalmenu.navigator.b) this.b).invoke(obj);
    }
}
