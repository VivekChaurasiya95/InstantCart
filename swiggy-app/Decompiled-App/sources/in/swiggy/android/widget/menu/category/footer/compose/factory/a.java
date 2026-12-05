package in.swiggy.android.widget.menu.category.footer.compose.factory;

import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.menu.category.footer.compose.kit.c;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74888a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74889c;

    public a(b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, String str) {
        aVar.getClass();
        b2Var.getClass();
        str.getClass();
        this.f74888a = aVar;
        this.b = b2Var;
        this.f74889c = str;
    }

    public final h0 a(FooterEntity footerEntity, SeparatorStyle separatorStyle, String str, h hVar) {
        SearchLabel data;
        CTA cta;
        String text;
        Padding padding;
        Padding padding2;
        Padding padding3;
        Padding padding4;
        str.getClass();
        LabelEntity label = footerEntity.getLabel();
        if (label != null && (cta = (data = label.getData()).getCta()) != null && (text = cta.getText()) != null) {
            String str2 = !StringsKt.T(text) ? text : null;
            if (str2 != null) {
                String str3 = "menu_category_footer_" + str + "_" + hVar.f69877a;
                float left = data.getMargin().getLeft();
                float top = data.getMargin().getTop();
                float right = data.getMargin().getRight();
                float bottom = data.getMargin().getBottom();
                float height = separatorStyle != null ? separatorStyle.getHeight() : 16.0f;
                float bottom2 = b.DEFAULT_ASPECT_RATIO;
                float left2 = (separatorStyle == null || (padding4 = separatorStyle.getPadding()) == null) ? 0.0f : padding4.getLeft();
                float top2 = (separatorStyle == null || (padding3 = separatorStyle.getPadding()) == null) ? 0.0f : padding3.getTop();
                float right2 = (separatorStyle == null || (padding2 = separatorStyle.getPadding()) == null) ? 0.0f : padding2.getRight();
                if (separatorStyle != null && (padding = separatorStyle.getPadding()) != null) {
                    bottom2 = padding.getBottom();
                }
                in.swiggy.android.widget.menu.category.footer.compose.a aVar = new in.swiggy.android.widget.menu.category.footer.compose.a(new c(str3, str2, left, top, right, bottom, height, left2, top2, right2, bottom2), new g1(label, this, cta, hVar, 13));
                return new h0(aVar.b, new MenuCategoryFooterSlotFactory$toItemSlot$1(1, aVar, in.swiggy.android.widget.menu.category.footer.compose.a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65532);
            }
        }
        return null;
    }
}
