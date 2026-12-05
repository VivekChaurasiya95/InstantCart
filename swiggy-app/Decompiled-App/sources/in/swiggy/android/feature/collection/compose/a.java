package in.swiggy.android.feature.collection.compose;

import com.facebook.appevents.j;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.discovery.usecases.x0;
import in.swiggy.android.dls.cardcontainer.n;
import in.swiggy.android.feature.dbbpopup.view.PopupFrame;
import in.swiggy.android.feature.fingerprint.apiintegrity.h;
import in.swiggy.android.feature.fingerprint.apiintegrity.i;
import in.swiggy.android.feature.fingerprint.apiintegrity.k;
import in.swiggy.android.feature.fingerprint.apiintegrity.l;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.feature.landing.viewmodel.p;
import in.swiggy.android.feature.print.viewmodels.b0;
import in.swiggy.android.feature.print.viewmodels.r;
import in.swiggy.android.feature.print.viewmodels.v;
import in.swiggy.android.t;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48013a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f48013a) {
            case 0:
                return Unit.f87273a;
            case 1:
                return Unit.f87273a;
            case 2:
                return Unit.f87273a;
            case 3:
                return Unit.f87273a;
            case 4:
                return ThemeCategories.THEME_GOURMET;
            case 5:
                return Long.valueOf(j.U(-1L, "0"));
            case 6:
                int i2 = PopupFrame.f48384f;
                return new in.swiggy.android.feature.dbbpopup.view.a();
            case 7:
                return Unit.f87273a;
            case 8:
                return Unit.f87273a;
            case 9:
                return p0.e(new Pair(in.swiggy.android.feature.diagnostics.filestorage.items.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.item_file)), new Pair(in.swiggy.android.feature.diagnostics.filestorage.items.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.item_folder)));
            case 10:
                return Unit.f87273a;
            case 11:
                h hVar = i.Companion;
                return new kotlinx.serialization.internal.e(j.x(z1.f88597a), 0);
            case 12:
                k kVar = l.Companion;
                return new kotlinx.serialization.internal.e(j.x(z1.f88597a), 0);
            case 13:
                int i3 = LandingCollectionListingActivity.F;
                return new p();
            case 14:
                return Unit.f87273a;
            case 15:
                return new x0();
            case 16:
                return new in.swiggy.android.clusterwidget.usecase.a();
            case 17:
                return Unit.f87273a;
            case 18:
                return p0.e(new Pair(in.swiggy.android.feature.listing.viewmodel.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.home_restaurant_loading_shimmer_item)), new Pair(in.swiggy.android.feature.listing.viewmodel.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.home_banner_loading_shimmer_item)));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return ThemeCategories.THEME_DEFAULT;
            case 20:
                return new in.swiggy.android.menucommons.generator.b();
            case 21:
                if (in.swiggy.android.feature.menuv2.viewmodel.shimmer.b.class.isAnonymousClass()) {
                    String name = in.swiggy.android.feature.menuv2.viewmodel.shimmer.b.class.getName();
                    return name.length() <= 23 ? name : name.substring(name.length() - 23, name.length());
                }
                String simpleName = in.swiggy.android.feature.menuv2.viewmodel.shimmer.b.class.getSimpleName();
                return simpleName.length() <= 23 ? simpleName : simpleName.substring(0, 23);
            case 22:
                return p0.e(new Pair(b0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.print.t.layout_selector_item)));
            case 23:
                return p0.e(new Pair(r.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.print.t.layout_print_configuration_controllers)), new Pair(v.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.print.t.layout_print_configuration_doc_preview_container)), new Pair(in.swiggy.android.viewmodelfactoryutils.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.viewmodelfactoryutils.j.home_error_instamart_layout)));
            case 24:
                return p0.e(new Pair(in.swiggy.android.feature.print.viewmodels.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.print.t.layout_doc_print_preview_item)));
            case 25:
                return p0.e(new Pair(in.swiggy.android.feature.print.viewmodels.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.print.t.print_configuration_option)));
            case 26:
                return p0.e(new Pair(in.swiggy.android.print.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.print.t.item_document_upload_status)));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Unit.f87273a;
            case 28:
                return kotlinx.coroutines.flow.i.a(new in.swiggy.android.feature.print.model.l(false, null, 0L, 63));
            default:
                return new in.swiggy.android.dls.cardcontainer.a(n.b, in.swiggy.android.dls.cardcontainer.f.f44050k, in.swiggy.android.dls.cardcontainer.i.f44055a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
        }
    }

    public /* synthetic */ a(int i2) {
        this.f48013a = i2;
    }
}
