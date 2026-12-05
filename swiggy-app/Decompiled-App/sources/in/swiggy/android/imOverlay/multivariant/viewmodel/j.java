package in.swiggy.android.imOverlay.multivariant.viewmodel;

import android.os.Build;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.imPdp.viewmodels.c0;
import in.swiggy.android.imPdp.views.IMPdpFragment;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.UpdateShoppingListModel;
import in.swiggy.android.instamart.config.ImReelSneakPeekTriggerMode;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.tejas.im.pdp.data.InfoCardEntity;
import in.swiggy.android.tejas.im.userPrefrence.UpdateShoppingListItem;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52620a;

    public /* synthetic */ j(int i2) {
        this.f52620a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f52620a) {
            case 0:
                return new in.swiggy.android.commonsui.view.decorations.d(false, Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp));
            case 1:
                return new in.swiggy.android.tejas.commons.transformers.e();
            case 2:
                return p0.e(new Pair("hc", "true"));
            case 3:
                return new in.swiggy.android.commonsui.view.decorations.d(true, Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_22dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp));
            case 4:
                return z.c("DISPLAY_STYLE_WITH_TEXT");
            case 5:
                return new in.swiggy.android.commonsui.view.decorations.d(true, Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp));
            case 6:
                return new in.swiggy.android.tejas.commons.transformers.f();
            case 7:
                return a0.j("DISPLAY_STYLE_WITH_TEXT", "VIEW_TYPE_OIC_V4_LITE");
            case 8:
                return Unit.f87273a;
            case 9:
                return p0.e(new Pair(in.swiggy.android.imPdp.viewmodels.a0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.imPdp.n.layout_im_pdp_nutrients_list_item)));
            case 10:
                return p0.e(new Pair(c0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.imPdp.n.layout_im_pdp_health_tag_item)));
            case 11:
                return p0.e(new Pair(in.swiggy.android.viewmodelfactoryutils.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.viewmodelfactoryutils.j.home_error_instamart_layout)));
            case 12:
                return new in.swiggy.android.commonsui.view.decorations.d(true, Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp));
            case 13:
                return new in.swiggy.android.viewmodelfactoryutils.f(in.swiggy.android.commonsui.ui.h.connection_error, null);
            case 14:
                in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                return Boolean.valueOf(in.swiggy.android.perfkit.perfprofiling.a.b(1) == PerformanceLevel.LOW);
            case 15:
                HashMap map = new HashMap();
                kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(in.swiggy.android.instamart_widgets.pdp.tabular.b.class);
                WidgetVariant widgetVariant = WidgetVariant.VARIANT_PDP;
                map.put(fVarA, widgetVariant);
                map.put(kotlin.jvm.internal.q.a(in.swiggy.android.instamart_widgets.featuredproducts.l.class), widgetVariant);
                map.put(kotlin.jvm.internal.q.a(in.swiggy.android.instamart_widgets.featuredproducts.h.class), widgetVariant);
                map.put(kotlin.jvm.internal.q.a(in.swiggy.android.instamart_widgets.pdp.actioncard.b.class), widgetVariant);
                map.put(kotlin.jvm.internal.q.a(in.swiggy.android.instamart_widgets.crossitems.b.class), widgetVariant);
                map.put(kotlin.jvm.internal.q.a(InfoCardEntity.class), widgetVariant);
                map.put(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.instamart.grid.viewModel.section.a.class), widgetVariant);
                return map;
            case 16:
                return Integer.valueOf(in.swiggy.android.imCart.customisation.b.b.get());
            case 17:
                in.swiggy.android.commonapp.navigator.a aVar2 = IMPdpFragment.g2;
                in.swiggy.android.perfkit.perfprofiling.a aVar3 = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                return Boolean.valueOf(in.swiggy.android.perfkit.perfprofiling.a.b(1) == PerformanceLevel.LOW);
            case 18:
                in.swiggy.android.commonapp.navigator.d dVar = ShoppingListFragment.C0;
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                return Boolean.valueOf(Build.VERSION.SDK_INT >= 34);
            case 21:
                return Unit.f87273a;
            case 22:
                in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.c cVar = UpdateShoppingListModel.Companion;
                return new kotlinx.serialization.internal.e(UpdateShoppingListItem.a.INSTANCE, 0);
            case 23:
                in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.c cVar2 = UpdateShoppingListModel.Companion;
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case 24:
                return com.facebook.appevents.iap.t.E();
            case 25:
                return Unit.f87273a;
            case 26:
                return new in.swiggy.android.listingkit.c();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                w1 w1VarD = kotlinx.coroutines.n.d();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                return kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
            case 28:
                return new in.swiggy.android.imshoppinglist.viewmodels.a();
            default:
                return ImReelSneakPeekTriggerMode.Companion.serializer();
        }
    }
}
