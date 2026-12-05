package in.swiggy.android.menu.category;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.menu.header.model.CreativeType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55685a;
    public final /* synthetic */ h b;

    public /* synthetic */ e(h hVar, int i2) {
        this.f55685a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.listingkit.handlers.a aVar;
        int i2 = this.f55685a;
        boolean z = false;
        h hVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) hVar.v.b;
                if ((str != null ? str.length() : 0) > 0 && hVar.x == CreativeType.CREATIVE_TYPE_LOTTIE) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(hVar.f55689d.g(), "text_color_low_emphasis"), TextColor.TEXT_COLOR_LOW_EMPHASIS);
            case 2:
                return hVar.T3().f(com.bumptech.glide.d.Q());
            case 3:
                SeparatorStyle separatorStyle = hVar.f55697l;
                if (separatorStyle == null) {
                    separatorStyle = new SeparatorStyle("#0D02060C", 16.0f, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null), null, 8, null);
                }
                return new in.swiggy.android.widget.commons.i(separatorStyle, hVar.R3());
            case 4:
                HeaderStyling headerStylingC = hVar.f55689d.c();
                if (headerStylingC == null) {
                    headerStylingC = new HeaderStyling(new Padding(16.0f, 16.0f, 16.0f, 16.0f), null, "text_color_highest_emphasis", null, LabelFont.DlsSubHeader1Bold, null, false, null, null, null, null, null, 4074, null);
                }
                return new in.swiggy.android.widget.commons.b(headerStylingC, hVar.R3());
            case 5:
                return Float.valueOf(((in.swiggy.android.widget.commons.b) hVar.T.getF87262a()).f69516d + hVar.T3().n(in.swiggy.android.commonsui.ui.g.dimen_2dp));
            case 6:
                return Integer.valueOf(((in.swiggy.android.widget.commons.i) hVar.S.getF87262a()).f69584e.b);
            case 7:
                in.swiggy.android.repositories.interfaces.b bVar = hVar.o;
                if (bVar == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                if (StringsKt.K(((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("browsability_xp", "old_ui"), "new_ui", false) && hVar.f55689d.e() && !((in.swiggy.android.commons.utils.contextservice.b) hVar.R3()).H()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                ObservableBoolean observableBoolean = hVar.I;
                ObservableBoolean observableBoolean2 = hVar.H;
                if (observableBoolean.b) {
                    observableBoolean2.f(!observableBoolean2.b);
                    in.swiggy.android.tejas.feature.menu.header.model.c cVar = hVar.f55689d;
                    try {
                        if (hVar.n != null) {
                            hVar.M.f(observableBoolean2.b ? hVar.T3().d(in.swiggy.android.menu.h.announce_menu_category_expanded, cVar.j()) : hVar.T3().d(in.swiggy.android.menu.h.announce_menu_category_collapsed, cVar.j()));
                        }
                    } catch (Exception e2) {
                        w.l("MenuCategoryHeaderViewModel", e2);
                    }
                    ListingCardEntity listingCardEntity = hVar.f55690e;
                    if (listingCardEntity != null && (aVar = hVar.Y) != null) {
                        aVar.Q0(listingCardEntity);
                    }
                    break;
                }
                return Unit.f87273a;
        }
    }
}
