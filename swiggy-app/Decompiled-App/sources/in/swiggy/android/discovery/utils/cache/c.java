package in.swiggy.android.discovery.utils.cache;

import android.animation.ArgbEvaluator;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.accounts.servicelines.o;
import in.swiggy.android.dish.customisation.viewmodels.h0;
import in.swiggy.android.dish.customisation.viewmodels.i0;
import in.swiggy.android.dish.customisation.viewmodels.t;
import in.swiggy.android.dish.customisation.viewmodels.u;
import in.swiggy.android.dls.compose.theme.z;
import in.swiggy.android.widgetitem.dishfirst.x;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.r0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43128a;

    public /* synthetic */ c(o oVar) {
        this.f43128a = 18;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f43128a) {
            case 0:
                return Unit.f87273a;
            case 1:
                return new LinkedHashSet();
            case 2:
                return "";
            case 3:
                int iIntValue = in.swiggy.android.commonsui.ui.h.blue_placeholder;
                Integer num = com.bumptech.glide.d.f14991h;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(iIntValue);
            case 4:
                int iIntValue2 = in.swiggy.android.commonsui.ui.h.blue_placeholder;
                Integer num2 = com.bumptech.glide.d.f14991h;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                return Integer.valueOf(iIntValue2);
            case 5:
                in.swiggy.android.dish.model.b bVar = in.swiggy.android.dish.model.c.Companion;
                return new r0(kotlinx.serialization.internal.h.f88527a, e0.f88518a);
            case 6:
                in.swiggy.android.dish.model.b bVar2 = in.swiggy.android.dish.model.c.Companion;
                return new kotlinx.serialization.internal.e(e0.f88518a, 0);
            case 7:
                return Unit.f87273a;
            case 8:
                return Unit.f87273a;
            case 9:
                return Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            case 10:
                return new in.swiggy.android.menucommons.generator.b();
            case 11:
                return p0.e(new Pair(i0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.v4_variant_item)), new Pair(t.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.v4_more_customization_item)), new Pair(u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.item_v4_padding_customization)), new Pair(in.swiggy.android.menucommons.viewmodel.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.v4_addon_group_title_layout)));
            case 12:
                return p0.e(new Pair(in.swiggy.android.dish.customisation.viewmodels.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.v4_addon_item)), new Pair(t.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.v4_more_customization_item)), new Pair(u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.item_v4_padding_customization)), new Pair(in.swiggy.android.menucommons.viewmodel.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.v4_addon_group_title_layout)));
            case 13:
                return p0.e(new Pair(in.swiggy.android.dish.customisation.viewmodels.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.v4_addon_group_item)), new Pair(h0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.v4_variant_group_item)));
            case 14:
                return p0.e(new Pair(in.swiggy.android.dish.toppicks.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.menu_merchandised_carousal_item_v4)), new Pair(in.swiggy.android.dish.reorder.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.menu_reorder_widget_v4)), new Pair(in.swiggy.android.dish.reorder.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.menu_reorder_revamped_widget_v4)));
            case 15:
                return p0.e(new Pair(in.swiggy.android.dish.dishviewmodels.i0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.item_dish_grid_layout)), new Pair(in.swiggy.android.widgetitem.dishfirst.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, x.grid_dish_compact_item)));
            case 16:
                return p0.e(new Pair(in.swiggy.android.dish.pdp.viewmodels.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.combo_pdp_item_layout)));
            case 17:
                return p0.e(new Pair(in.swiggy.android.dish.customisation.viewmodels.j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.combo_customisation_item_layout)), new Pair(in.swiggy.android.dish.customisation.viewmodels.l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.combo_group_layout)));
            case 18:
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                return Unit.f87273a;
            case 21:
                return Unit.f87273a;
            case 22:
                return androidx.compose.runtime.j.p(0);
            case 23:
                return androidx.compose.runtime.t.p(Boolean.FALSE);
            case 24:
                return new in.swiggy.android.dls.compose.theme.x();
            case 25:
                return new z();
            case 26:
                return new ArgbEvaluator();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Unit.f87273a;
            case 28:
                return Unit.f87273a;
            default:
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(int i2) {
        this.f43128a = i2;
    }
}
