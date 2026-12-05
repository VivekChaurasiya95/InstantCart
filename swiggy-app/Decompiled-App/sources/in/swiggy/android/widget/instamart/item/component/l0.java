package in.swiggy.android.widget.instamart.item.component;

import android.graphics.drawable.ColorDrawable;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.widget.instamart.item.grid.viewModel.b2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.w1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73982a;

    public /* synthetic */ l0(int i2) {
        this.f73982a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f73982a) {
            case 0:
                return Unit.f87273a;
            case 1:
                return com.swiggy.assure.v1.x0.d(1);
            case 2:
                kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                return kotlinx.coroutines.z.limitedParallelism$default(kotlinx.coroutines.scheduling.d.f88225a, 1, null, 2, null);
            case 3:
                in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                return Boolean.valueOf(in.swiggy.android.perfkit.perfprofiling.a.b(1) == PerformanceLevel.LOW);
            case 4:
                return Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
            case 5:
                return kotlin.collections.p0.e(new Pair(b2.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.im_ck_prebook_price_details)));
            case 6:
                return Unit.f87273a;
            case 7:
                return Unit.f87273a;
            case 8:
                return com.bumptech.glide.d.a();
            case 9:
                w1 w1VarD = kotlinx.coroutines.n.d();
                kotlinx.coroutines.scheduling.e eVar2 = kotlinx.coroutines.o0.f88175a;
                return kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
            case 10:
                return new in.swiggy.android.widget.menu.filter.badge.compose.q(16.0f, true);
            case 11:
                androidx.compose.runtime.x xVar = in.swiggy.android.widget.menu.filter.badge.compose.u.f75307a;
                return null;
            case 12:
                return androidx.compose.runtime.t.p(Boolean.FALSE);
            case 13:
                return androidx.compose.runtime.t.p(new in.swiggy.android.widget.menu.header.compose.kit.a(null, null, null, null, 0L, 0L, false, 1023));
            case 14:
                return kotlin.collections.p0.c();
            case 15:
                return androidx.compose.runtime.j.o(1.0f);
            case 16:
                return androidx.compose.runtime.t.n(Long.MIN_VALUE);
            case 17:
                return androidx.compose.runtime.t.n(Long.MIN_VALUE);
            case 18:
                return new ColorDrawable(0);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return kotlin.collections.p0.e(new Pair(in.swiggy.android.widget.multisizemxn.item.o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgets.multisizemxn.d.layout_sg_image_item)), new Pair(in.swiggy.android.widget.multisizemxn.item.r.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgets.multisizemxn.d.layout_sg_lottie_item)), new Pair(in.swiggy.android.widget.multisizemxn.item.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgets.multisizemxn.d.layout_sg_dynamic_creative_item)));
            case 20:
                return Unit.f87273a;
            case 21:
                return kotlin.collections.p0.c();
            case 22:
                return kotlin.collections.p0.c();
            case 23:
                return kotlin.collections.p0.e(new Pair(in.swiggy.android.widget.primaryfilters.internal.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgets.primaryfilters.e.primary_filter_rectangular_item)), new Pair(in.swiggy.android.widget.primaryfilters.internal.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgets.primaryfilters.e.primary_filter_tabbed_item)), new Pair(in.swiggy.android.widget.primaryfilters.internal.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgets.primaryfilters.e.primary_filter_image_item)), new Pair(in.swiggy.android.widget.primaryfilters.internal.n.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgets.primaryfilters.e.veg_mode_toggle_facet_item)));
            case 24:
                return new androidx.compose.ui.unit.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            case 25:
                return Unit.f87273a;
            case 26:
                float f2 = in.swiggy.android.widget.restaurant.card.compose.u0.f77103c;
                return Integer.MAX_VALUE;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Unit.f87273a;
            case 28:
                return Unit.f87273a;
            default:
                return Unit.f87273a;
        }
    }
}
