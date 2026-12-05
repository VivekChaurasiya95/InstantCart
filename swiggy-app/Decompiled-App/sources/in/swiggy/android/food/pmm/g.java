package in.swiggy.android.food.pmm;

import android.os.Handler;
import android.os.Looper;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.fragments.AddressFragment;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.giftingCartKit.models.GiftingItemType;
import in.swiggy.android.imCart.data.GiftBagType;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51031a;

    public /* synthetic */ g(int i2) {
        this.f51031a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f51031a) {
            case 0:
                return Unit.f87273a;
            case 1:
                return p0.e(new Pair(in.swiggy.android.viewmodels.j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_suggestion_v2)));
            case 2:
                return p0.e(new Pair(c0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.item_dish_v4_info)));
            case 3:
                return Unit.f87273a;
            case 4:
                return Unit.f87273a;
            case 5:
                int i2 = AddressFragment.C0;
                throw null;
            case 6:
                int i3 = DeleteVDConfirmationDialogFragment.C0;
                return Unit.f87273a;
            case 7:
                int i4 = DeleteVDConfirmationDialogFragment.C0;
                return Unit.f87273a;
            case 8:
                in.swiggy.android.commonapp.navigator.a aVar = SaveRecipientDetailsBottomDialogFragment.i2;
                return Unit.f87273a;
            case 9:
                in.swiggy.android.commonapp.navigator.a aVar2 = SaveRecipientDetailsBottomDialogFragment.i2;
                return Unit.f87273a;
            case 10:
                in.swiggy.android.commonapp.navigator.a aVar3 = SaveRecipientDetailsBottomDialogFragment.i2;
                return null;
            case 11:
                in.swiggy.android.commonapp.navigator.a aVar4 = SaveRecipientDetailsBottomDialogFragment.i2;
                return null;
            case 12:
                return Unit.f87273a;
            case 13:
                return Unit.f87273a;
            case 14:
                return Unit.f87273a;
            case 15:
                return Unit.f87273a;
            case 16:
                return new in.swiggy.android.commonsui.view.decorations.d(true, Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp));
            case 17:
                return Unit.f87273a;
            case 18:
                GiftingItemType[] giftingItemTypeArrValues = GiftingItemType.values();
                giftingItemTypeArrValues.getClass();
                return new b0("in.swiggy.android.giftingCartKit.models.GiftingItemType", giftingItemTypeArrValues);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                return Unit.f87273a;
            case 21:
                return new Handler(Looper.getMainLooper());
            case 22:
                return Unit.f87273a;
            case 23:
                return new kotlinx.serialization.internal.e(in.swiggy.android.instamart_base.store.j.f54242a, 0);
            case 24:
                return new kotlinx.serialization.internal.e(in.swiggy.android.imCart.data.j.f52272a, 0);
            case 25:
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case 26:
                GiftBagType[] giftBagTypeArrValues = GiftBagType.values();
                giftBagTypeArrValues.getClass();
                return new b0("in.swiggy.android.imCart.data.GiftBagType", giftBagTypeArrValues);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new kotlinx.serialization.internal.e(in.swiggy.android.imCart.data.m.f52285a, 0);
            case 28:
                return new in.swiggy.android.commonsui.view.decorations.d(true, Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_24dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp));
            default:
                return new in.swiggy.android.commonsui.view.decorations.d(true, Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_20dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_22dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_22dp));
        }
    }
}
