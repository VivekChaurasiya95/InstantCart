package in.swiggy.android.instamart_base.product;

import android.view.VelocityTracker;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.instamart_base.store.ServiceabilityStatus;
import in.swiggy.android.instamart_base.store.ServiceabilityType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_base.store.data.c;
import in.swiggy.android.instamart_base.store.data.d;
import in.swiggy.android.instamart_base.store.data.e;
import in.swiggy.android.instamart_base.store.data.g;
import in.swiggy.android.instamart_base.store.data.h;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54205a;

    public /* synthetic */ a(int i2) {
        this.f54205a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f54205a) {
            case 0:
                return PrebookInfo._childSerializers$_anonymous_();
            case 1:
                return PrebookInfo._childSerializers$_anonymous_$0();
            case 2:
                return PrebookInfo._childSerializers$_anonymous_$1();
            case 3:
                return SalePrice._childSerializers$_anonymous_();
            case 4:
                return SalePrice._childSerializers$_anonymous_$0();
            case 5:
                return StealDealInfo._childSerializers$_anonymous_();
            case 6:
                return StealDealInfo._childSerializers$_anonymous_$0();
            case 7:
                return Variation._childSerializers$_anonymous_();
            case 8:
                return Variation._childSerializers$_anonymous_$0();
            case 9:
                return Variation._childSerializers$_anonymous_$1();
            case 10:
                return Variation._childSerializers$_anonymous_$2();
            case 11:
                return Variation._childSerializers$_anonymous_$3();
            case 12:
                return Variation._childSerializers$_anonymous_$4();
            case 13:
                return Variation._childSerializers$_anonymous_$5();
            case 14:
                return Variation._childSerializers$_anonymous_$6();
            case 15:
                return Variation._childSerializers$_anonymous_$7();
            case 16:
                ServiceabilityStatus[] serviceabilityStatusArrValues = ServiceabilityStatus.values();
                serviceabilityStatusArrValues.getClass();
                return new b0("in.swiggy.android.instamart_base.store.ServiceabilityStatus", serviceabilityStatusArrValues);
            case 17:
                ServiceabilityType[] serviceabilityTypeArrValues = ServiceabilityType.values();
                serviceabilityTypeArrValues.getClass();
                return new b0("in.swiggy.android.instamart_base.store.ServiceabilityType", serviceabilityTypeArrValues);
            case 18:
                StoreType[] storeTypeArrValues = StoreType.values();
                storeTypeArrValues.getClass();
                return new b0("in.swiggy.android.instamart_base.store.StoreType", storeTypeArrValues);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                d dVar = e.Companion;
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case 20:
                g gVar = h.Companion;
                return new kotlinx.serialization.internal.e(c.f54211a, 0);
            case 21:
                return new CornerRadius(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO);
            case 22:
                return new in.swiggy.android.dls.button.c(ButtonType.Tertiary, "Return to Search", null, null, true, null, 224);
            case 23:
                return UUID.randomUUID().toString();
            case 24:
                return new in.swiggy.dls.componentkit.util.d(new in.swiggy.dls.componentkit.util.e(Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp)));
            case 25:
                return Unit.f87273a;
            case 26:
                in.swiggy.android.commonapp.navigator.e eVar = SplitPageOverlayFragment.W1;
                return VelocityTracker.obtain();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Unit.f87273a;
            case 28:
                int i2 = IrctcActivity.I;
                return new in.swiggy.android.irctc.activity.a();
            default:
                return p0.e(new Pair(in.swiggy.android.itemcollection.quicks.viewmodel.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.itemcollection.c.item_collection_quicks_dish_item)), new Pair(in.swiggy.android.itemcollection.quicks.viewmodel.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.itemcollection.c.item_collection_quicks_dish_title)));
        }
    }
}
