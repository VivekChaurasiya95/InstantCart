package in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request;

import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishStyle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerStyle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/RestaurantDetailsParams;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class RestaurantDetailsParams {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f65121a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CartDishStyle f65122c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/RestaurantDetailsParams$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/RestaurantDetailsParams;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return RestaurantDetailsParams$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    public final DishStyle a() {
        List list;
        LabelFont labelFontA;
        CartDishStyle cartDishStyle = this.f65122c;
        if (cartDishStyle != null) {
            List list2 = cartDishStyle.f65100a;
            list = null;
            if (list2 != null) {
                List<CartSocialMarkerStyle> list3 = list2;
                ArrayList arrayList = new ArrayList(b0.q(list3, 10));
                for (CartSocialMarkerStyle cartSocialMarkerStyle : list3) {
                    SocialMarkerType socialMarkerType = cartSocialMarkerStyle.f65102a;
                    String str = cartSocialMarkerStyle.b;
                    String str2 = cartSocialMarkerStyle.f65103c;
                    if (str2 != null) {
                        LabelFont.INSTANCE.getClass();
                        labelFontA = LabelFont.Companion.a(str2);
                    } else {
                        labelFontA = null;
                    }
                    arrayList.add(new SocialMarkerStyle(socialMarkerType, str, labelFontA, cartSocialMarkerStyle.f65104d));
                }
                list = arrayList;
            }
            if (list == null) {
                list = EmptyList.f87280a;
            }
            if (list == null) {
                list = EmptyList.f87280a;
            }
        } else {
            list = EmptyList.f87280a;
        }
        return new DishStyle(list);
    }
}
