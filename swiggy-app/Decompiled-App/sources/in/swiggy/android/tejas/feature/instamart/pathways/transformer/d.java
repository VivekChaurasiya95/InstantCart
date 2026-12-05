package in.swiggy.android.tejas.feature.instamart.pathways.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.BackgroundElement;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayMasthead;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListViewType;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private static final String CHILD_WIDGET_DIRECTION = "top";

    @NotNull
    public static final c Companion = new c(0);

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.grid.transformers.remoterive.a riveEventActionTransformer;

    public d(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.feature.home.grid.transformers.remoterive.a aVar) {
        cVar.getClass();
        cVar2.getClass();
        this.ctaTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.riveEventActionTransformer = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x017e  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ThemeType themeType;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVarB;
        BackgroundElement backgroundElement = (BackgroundElement) obj;
        backgroundElement.getClass();
        if (backgroundElement.equals(new BackgroundElement(null, false, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null))) {
            return null;
        }
        if (Intrinsics.e(backgroundElement.getTheme(), Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_DARK.INSTANCE)) {
            themeType = ThemeType.THEME_TYPE_DARK;
        } else {
            in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.Companion.getClass();
            themeType = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.defaultTheme;
        }
        ThemeType themeType2 = themeType;
        List<String> widget_ids = backgroundElement.getWidget_ids();
        String lowerCase = backgroundElement.getChild_widget_direction().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int i2 = lowerCase.equals("top") ? 48 : 80;
        BackgroundDetails background = backgroundElement.getBackground();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta action = backgroundElement.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta = (CTA) cVar.transform(action);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analyticsTransformer;
        Analytics analytics = backgroundElement.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
        ArrayList arrayListR = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.R(backgroundElement.getRive_event_actions(), this.riveEventActionTransformer);
        if (background == null) {
            in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.Companion.getClass();
            bVarB = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.defaultBackgroundConfig$delegate.getF87262a();
        } else {
            if (background.getImage() != null) {
                String image = background.getImage();
                if (image == null) {
                    image = "";
                }
                bVarB = new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c(image);
            } else {
                BackgroundDetails background2 = backgroundElement.getBackground();
                if ((background2 != null ? background2.getColor() : null) != null) {
                    String color = background.getColor();
                    if (color == null) {
                        color = "";
                    }
                    bVarB = new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a(color);
                } else {
                    BackgroundDetails background3 = backgroundElement.getBackground();
                    if ((background3 != null ? background3.getLottie() : null) != null) {
                        String lottie = background.getLottie();
                        if (lottie == null) {
                            lottie = "";
                        }
                        bVarB = new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.d(lottie);
                    } else {
                        BackgroundDetails background4 = backgroundElement.getBackground();
                        if ((background4 != null ? background4.getRive() : null) != null) {
                            String rive = background.getRive();
                            if (rive == null) {
                                rive = "";
                            }
                            bVarB = new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e(rive, cta, analyticsData, arrayListR);
                        } else {
                            BackgroundDetails background5 = backgroundElement.getBackground();
                            if ((background5 != null ? background5.getLinear_gradient() : null) != null) {
                                LinearGradient linear_gradient = background.getLinear_gradient();
                                if (linear_gradient == null) {
                                    linear_gradient = new LinearGradient(null, null, null, null, 15, null);
                                }
                                bVarB = in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.c.b(linear_gradient);
                            } else {
                                in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.Companion.getClass();
                                bVarB = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.defaultBackgroundConfig$delegate.getF87262a();
                            }
                        }
                    }
                }
            }
            if (bVarB == null) {
                in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.Companion.getClass();
                bVarB = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.defaultBackgroundConfig$delegate.getF87262a();
            }
        }
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar = bVarB;
        CardListType cardListType = CardListType.MASTHEAD;
        float aspect_ratio = backgroundElement.getAspect_ratio();
        boolean show_bottom_rounded_corners = backgroundElement.getShow_bottom_rounded_corners();
        String account_icon = backgroundElement.getAccount_icon();
        WidgetMargin widgetMargin = new WidgetMargin(0, 0, 0, 0);
        CardListViewType cardListViewType = CardListViewType.CARD_LIST_VIEW_TYPE_THEMED_CLUSTER;
        BackgroundDetails background6 = backgroundElement.getBackground();
        String background_color = background6 != null ? background6.getBackground_color() : null;
        return new PathwayMasthead(cardListType, themeType2, aspect_ratio, show_bottom_rounded_corners, account_icon, widgetMargin, widget_ids, bVar, i2, cardListViewType, background_color == null ? "" : background_color);
    }
}
