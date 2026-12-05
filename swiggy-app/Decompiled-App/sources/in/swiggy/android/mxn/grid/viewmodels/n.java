package in.swiggy.android.mxn.grid.viewmodels;

import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.ImageWidgetType;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.TextStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends k {
    public final String f2;
    public final int g2;
    public final int h2;
    public final ImageWidgetType i2;
    public final Function0 j2;
    public final v k2;
    public final ObservableBoolean l2;
    public final int m2;
    public final ObservableField n2;
    public final TextColor o2;
    public final int p2;
    public final int q2;
    public final int r2;
    public final int s2;
    public final LabelFont t2;
    public final int u2;
    public final boolean v2;
    public final ObservableInt w2;

    /* JADX WARN: Code duplicated, block: B:91:0x01d7  */
    /* JADX WARN: Illegal instructions before constructor call */
    public n(GridImageItem gridImageItem, String str, int i2, int i3, int i4, int i5, int i6, int i7, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, int i8, in.swiggy.android.analytics.interfaces.a aVar, kotlin.jvm.functions.d dVar, String str2, String str3, boolean z, String str4, String str5, BusinessLine businessLine, ImageWidgetType imageWidgetType, Map map, GridItemOrdering gridItemOrdering, IFeatureFlags iFeatureFlags, Function0 function0, ThemeInfo themeInfo, in.swiggy.android.listingkit.handlers.c cVar2, v vVar) {
        String strT;
        LabelFont fontName;
        Padding padding;
        Padding padding2;
        Padding padding3;
        Padding padding4;
        String string = UUID.randomUUID().toString();
        string.getClass();
        str.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        dVar.getClass();
        str2.getClass();
        str4.getClass();
        businessLine.getClass();
        imageWidgetType.getClass();
        iFeatureFlags.getClass();
        super(gridImageItem, str, i2, i3, i4, i5, i6, i7, cVar, kVar, i8, aVar, dVar, str2, str3, businessLine, string, z, false, str4, str5, map, gridItemOrdering, null, null, null, function0, iFeatureFlags, themeInfo, null, null, null, null, -477888512, 1);
        this.f2 = str;
        this.g2 = i6;
        this.h2 = i7;
        this.i2 = imageWidgetType;
        this.j2 = function0;
        this.k2 = vVar;
        int i9 = 0;
        this.l2 = new ObservableBoolean((imageWidgetType == ImageWidgetType.IMAGE_WITH_TEXT || imageWidgetType == ImageWidgetType.IMAGE_WITH_TEXT_AND_SELECTION) && com.google.android.play.core.appupdate.b.v0(gridImageItem.getDescription()));
        BusinessLine businessLine2 = BusinessLine.Instamart;
        this.m2 = businessLine == businessLine2 ? i4 : (int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_80dp);
        String description = gridImageItem.getDescription();
        String str6 = "";
        this.n2 = new ObservableField(description == null ? "" : description);
        TextStyle textStyle = gridImageItem.getTextStyle();
        String textColor = (textStyle == null || (textColor = textStyle.getTextColor()) == null) ? "text_color_med_emphasis" : textColor;
        this.o2 = !StringsKt.T(textColor) ? in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis") : null;
        TextStyle textStyle2 = gridImageItem.getTextStyle();
        this.p2 = com.google.android.play.core.appupdate.b.Q((textStyle2 == null || (padding4 = textStyle2.getPadding()) == null) ? 12.0f : padding4.getTop(), ((in.swiggy.android.commons.utils.contextservice.b) this.s).f31949a);
        TextStyle textStyle3 = gridImageItem.getTextStyle();
        float right = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.q2 = com.google.android.play.core.appupdate.b.Q((textStyle3 == null || (padding3 = textStyle3.getPadding()) == null) ? 0.0f : padding3.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) this.s).f31949a);
        TextStyle textStyle4 = gridImageItem.getTextStyle();
        this.r2 = com.google.android.play.core.appupdate.b.Q((textStyle4 == null || (padding2 = textStyle4.getPadding()) == null) ? 0.0f : padding2.getLeft(), ((in.swiggy.android.commons.utils.contextservice.b) this.s).f31949a);
        TextStyle textStyle5 = gridImageItem.getTextStyle();
        if (textStyle5 != null && (padding = textStyle5.getPadding()) != null) {
            right = padding.getRight();
        }
        this.s2 = com.google.android.play.core.appupdate.b.Q(right, ((in.swiggy.android.commons.utils.contextservice.b) this.s).f31949a);
        TextStyle textStyle6 = gridImageItem.getTextStyle();
        this.t2 = (textStyle6 == null || (fontName = textStyle6.getFontName()) == null) ? LabelFont.DlsBody3Medium : fontName;
        this.u2 = businessLine == businessLine2 ? 2 : 1;
        BusinessLine businessLine3 = BusinessLine.Dineout;
        this.v2 = businessLine == businessLine3;
        ImageWidgetType imageWidgetType2 = ImageWidgetType.IMAGE_WITH_TEXT_AND_SELECTION;
        if (imageWidgetType == imageWidgetType2 && (businessLine == businessLine3 || businessLine == BusinessLine.Events)) {
            String str7 = (cVar2 == null || (strT = cVar2.t()) == null) ? "" : strT;
            String link = this.f59648k.getAction().getLink();
            Uri uri = link != null ? Uri.parse(link) : null;
            if (uri != null) {
                try {
                    String str8 = uri.getPathSegments().get(uri.getPathSegments().size() - 1);
                    if (str8 != null) {
                        str6 = str8;
                    }
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("GridImageItemWithTextAndSelector", e2);
                }
            }
            if (!str7.equals(str6)) {
                i9 = 4;
            }
        } else if (imageWidgetType != imageWidgetType2 || i3 != 0) {
            if (imageWidgetType != imageWidgetType2) {
                i9 = 8;
            } else {
                i9 = 4;
            }
        }
        this.w2 = new ObservableInt(i9);
    }
}
