package in.swiggy.android.feature.landing.croutonbanner;

import androidx.compose.animation.core.j0;
import com.moengage.richnotification.internal.models.g;
import com.swiggy.gandalf.widgets.v2.CartCroutonWidget;
import com.swiggy.gandalf.widgets.v2.CreativeType;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.compose.search.result.filters.v;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeCartCroutonWidget;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.dls.componentkit.basecrouton.models.CroutonBannerCreativeType;
import in.swiggy.dls.componentkit.basecrouton.models.h;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f49253a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f49254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f49255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f49256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f49257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f49258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f49259h;

    public b(j jVar, i iVar, in.swiggy.android.cappingsdk.b bVar, in.swiggy.android.analytics.interfaces.a aVar) {
        jVar.getClass();
        iVar.getClass();
        bVar.getClass();
        aVar.getClass();
        this.f49253a = jVar;
        this.b = iVar;
        this.f49254c = bVar;
        this.f49255d = aVar;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new c());
        this.f49256e = q0VarA;
        this.f49257f = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    public final c a(List list, Function1 function1, a aVar) {
        HomeConfig homeConfig;
        CroutonBannerCreativeType croutonBannerCreativeType;
        FrequencyCapping frequency_capping;
        Object objPrevious;
        h hVar = null;
        if (list != null) {
            ListIterator listIterator = list.listIterator(list.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!(((HomeConfig) objPrevious) instanceof HomeCartCroutonWidget));
            homeConfig = (HomeConfig) objPrevious;
        } else {
            homeConfig = null;
        }
        HomeCartCroutonWidget homeCartCroutonWidget = homeConfig instanceof HomeCartCroutonWidget ? (HomeCartCroutonWidget) homeConfig : null;
        if (homeCartCroutonWidget == null) {
            return new c();
        }
        CartCroutonWidget widget = homeCartCroutonWidget.getWidget();
        CreativeType creative_type = widget.getCreative_type();
        if (Intrinsics.e(creative_type, CreativeType.CREATIVE_TYPE_IMAGE.INSTANCE)) {
            croutonBannerCreativeType = CroutonBannerCreativeType.IMAGE;
        } else {
            croutonBannerCreativeType = Intrinsics.e(creative_type, CreativeType.CREATIVE_TYPE_LOTTE.INSTANCE) ? CroutonBannerCreativeType.LOTTIE : CroutonBannerCreativeType.INVALID;
        }
        CroutonBannerCreativeType croutonBannerCreativeType2 = croutonBannerCreativeType;
        if (croutonBannerCreativeType2 != CroutonBannerCreativeType.INVALID) {
            FrequencyCappingInfo frequency_capping_info = widget.getFrequency_capping_info();
            String entity_id = frequency_capping_info != null ? frequency_capping_info.getEntity_id() : null;
            if (entity_id == null) {
                entity_id = "";
            }
            String entity_type = frequency_capping_info != null ? frequency_capping_info.getEntity_type() : null;
            if (entity_type == null) {
                entity_type = "";
            }
            in.swiggy.android.cappingsdk.a aVar2 = new in.swiggy.android.cappingsdk.a(entity_id, entity_type, (frequency_capping_info == null || (frequency_capping = frequency_capping_info.getFrequency_capping()) == null) ? null : new in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping(frequency_capping.getCapping_enabled(), frequency_capping.getCapping_mode()), false);
            Cta action = widget.getAction();
            String link = action != null ? action.getLink() : null;
            String strA = aVar2.a();
            if (StringsKt.T(strA)) {
                strA = null;
            }
            String str = (strA == null && (strA = widget.getCreative_id()) == null) ? "" : strA;
            String creative_id = widget.getCreative_id();
            String str2 = creative_id == null ? "" : creative_id;
            in.swiggy.android.dls.imageloading.a aVar3 = new in.swiggy.android.dls.imageloading.a(j.b(this.f49253a, false, null, null, false, false, 511), i.b(this.b, null, null, 3));
            float aspect_ratio = widget.getAspect_ratio();
            Float fValueOf = aspect_ratio > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.valueOf(aspect_ratio) : null;
            long auto_close_time = widget.getAuto_close_time();
            Long lValueOf = auto_close_time > 0 ? Long.valueOf(auto_close_time) : null;
            hVar = new h(croutonBannerCreativeType2, str2, aVar3, fValueOf, lValueOf != null ? lValueOf.longValue() : 0L, widget.getWidget_id(), new j0(this, aVar2, function1, link, 27), new v(this, aVar2, aVar, str, widget, 8));
        }
        return new c(hVar, homeCartCroutonWidget.getWidget().getShow_pmm_on_mro_crouton());
    }

    public final void b(CartCroutonPage cartCroutonPage, c cVar, String str, Object obj) {
        cartCroutonPage.getClass();
        cVar.getClass();
        obj.getClass();
        this.f49259h = obj;
        this.f49258g = new g(cartCroutonPage, str).a();
        q0 q0Var = this.f49256e;
        q0Var.getClass();
        q0Var.l(null, cVar);
    }

    public final void c(CartCroutonPage cartCroutonPage, in.swiggy.android.mvvm.aarch.a aVar) {
        cartCroutonPage.getClass();
        String strA = new g(cartCroutonPage, (String) null).a();
        if (this.f49259h == aVar) {
            if (!Intrinsics.e(this.f49258g, strA)) {
                String str = this.f49258g;
                if (str == null) {
                    return;
                }
                if (!x.x(str, strA + ":", false)) {
                    return;
                }
            }
            this.f49259h = null;
            this.f49258g = null;
            c cVar = new c();
            q0 q0Var = this.f49256e;
            q0Var.getClass();
            q0Var.l(null, cVar);
        }
    }

    public final void d(CartCroutonPage cartCroutonPage, c cVar, String str, Object obj) {
        cartCroutonPage.getClass();
        str.getClass();
        obj.getClass();
        String strA = new g(cartCroutonPage, (String) null).a();
        if (this.f49259h == obj) {
            if (!Intrinsics.e(this.f49258g, strA)) {
                String str2 = this.f49258g;
                if (str2 == null) {
                    return;
                }
                if (!x.x(str2, strA + ":", false)) {
                    return;
                }
            }
            b(cartCroutonPage, cVar, str, obj);
        }
    }

    public final void e(CartCroutonPage cartCroutonPage, c cVar, String str, Object obj) {
        cartCroutonPage.getClass();
        cVar.getClass();
        obj.getClass();
        if (this.f49259h == obj && Intrinsics.e(this.f49258g, new g(cartCroutonPage, str).a())) {
            q0 q0Var = this.f49256e;
            q0Var.getClass();
            q0Var.l(null, cVar);
        }
    }
}
