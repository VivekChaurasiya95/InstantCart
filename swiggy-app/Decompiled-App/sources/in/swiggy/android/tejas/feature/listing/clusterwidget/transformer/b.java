package in.swiggy.android.tejas.feature.listing.clusterwidget.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.BackgroundElement;
import com.swiggy.gandalf.widgets.v2.BackgroundLayoutWidget;
import com.swiggy.gandalf.widgets.v2.BottomBar;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private static final String CHILD_WIDGET_DIRECTION = "top";

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c bottomBarThemeConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.grid.transformers.remoterive.a riveEventActionTransformer;

    public b(in.swiggy.android.tejas.commons.transformers.c cVar, d dVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.tejas.feature.home.grid.transformers.remoterive.a aVar) {
        j4.u(cVar, cVar2, cVar3);
        this.frequencyCappingTransformer = cVar;
        this.bottomBarThemeConfigTransformer = dVar;
        this.ctaTransformer = cVar2;
        this.analyticsTransformer = cVar3;
        this.riveEventActionTransformer = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x013a  */
    /* JADX WARN: Code duplicated, block: B:50:0x013f  */
    /* JADX WARN: Code duplicated, block: B:53:0x014e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0153  */
    /* JADX WARN: Code duplicated, block: B:58:0x0169  */
    /* JADX WARN: Code duplicated, block: B:60:0x016e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0191  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e8 A[SYNTHETIC] */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Padding padding;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVarB;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b eVar;
        String lowerCase;
        int i2;
        ThemeType themeType;
        ThemeType themeType2;
        FrequencyCapping frequency_capping;
        BackgroundDetails background;
        String background_color;
        String str;
        BottomBar.ThemeConfig theme_config;
        BackgroundLayoutWidget backgroundLayoutWidget = (BackgroundLayoutWidget) obj;
        backgroundLayoutWidget.getClass();
        ArrayList arrayList = new ArrayList();
        for (BackgroundElement backgroundElement : backgroundLayoutWidget.getItems()) {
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
            BackgroundDetails background2 = backgroundElement.getBackground();
            if (background2 == null) {
                background2 = new BackgroundDetails(null, null, null, null, null, null, null, false, null, null, null, null, 4095, null);
            }
            if (background2.getImage() != null) {
                String image = background2.getImage();
                if (image == null) {
                    image = "";
                }
                bVarB = new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c(image);
            } else if (background2.getColor() != null) {
                String color = background2.getColor();
                if (color == null) {
                    color = "";
                }
                bVarB = new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a(color);
            } else if (background2.getLottie() != null) {
                String lottie = background2.getLottie();
                if (lottie == null) {
                    lottie = "";
                }
                bVarB = new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.d(lottie);
            } else {
                if (background2.getRive() != null) {
                    String rive = background2.getRive();
                    if (rive == null) {
                        rive = "";
                    }
                    eVar = new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e(rive, cta, analyticsData, arrayListR);
                } else if (background2.getLinear_gradient() != null) {
                    LinearGradient linear_gradient = background2.getLinear_gradient();
                    if (linear_gradient == null) {
                        linear_gradient = new LinearGradient(null, null, null, null, 15, null);
                    }
                    bVarB = c.b(linear_gradient);
                } else {
                    in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.Companion.getClass();
                    bVarB = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.defaultBackgroundConfig$delegate.getF87262a();
                }
                List<String> widget_ids = backgroundElement.getWidget_ids();
                lowerCase = backgroundElement.getChild_widget_direction().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (lowerCase.equals("top")) {
                    i2 = 48;
                } else {
                    i2 = 80;
                }
                int i3 = i2;
                if (Intrinsics.e(backgroundElement.getTheme(), Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_DARK.INSTANCE)) {
                    themeType = ThemeType.THEME_TYPE_DARK;
                } else {
                    in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.Companion.getClass();
                    themeType = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.defaultTheme;
                }
                ThemeType themeType3 = themeType;
                if (Intrinsics.e(backgroundElement.getTheme(), Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_LIGHT.INSTANCE)) {
                    themeType2 = ThemeType.THEME_TYPE_DARK;
                } else {
                    themeType2 = ThemeType.THEME_TYPE_LIGHT;
                }
                ThemeType themeType4 = themeType2;
                String id = backgroundElement.getId();
                String account_icon = backgroundElement.getAccount_icon();
                boolean show_bottom_rounded_corners = backgroundElement.getShow_bottom_rounded_corners();
                float aspect_ratio = backgroundElement.getAspect_ratio();
                String entity_id = backgroundElement.getEntity_id();
                String entity_type = backgroundElement.getEntity_type();
                in.swiggy.android.tejas.commons.transformers.c cVar3 = this.frequencyCappingTransformer;
                frequency_capping = backgroundElement.getFrequency_capping();
                if (frequency_capping == null) {
                    frequency_capping = new FrequencyCapping(false, null, null, 7, null);
                }
                in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCapping = (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar3.transform(frequency_capping);
                background = backgroundElement.getBackground();
                if (background != null) {
                    background_color = background.getBackground_color();
                } else {
                    background_color = null;
                }
                if (background_color == null) {
                    str = "";
                } else {
                    str = background_color;
                }
                in.swiggy.android.tejas.commons.transformers.c cVar4 = this.bottomBarThemeConfigTransformer;
                theme_config = backgroundElement.getTheme_config();
                if (theme_config == null) {
                    theme_config = new BottomBar.ThemeConfig(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
                }
                arrayList.add(new in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b(id, eVar, account_icon, show_bottom_rounded_corners, aspect_ratio, widget_ids, i3, themeType3, str, entity_id, entity_type, frequencyCapping, themeType4, (BottomBarItemThemeConfig) cVar4.transform(theme_config)));
            }
            eVar = bVarB;
            List<String> widget_ids2 = backgroundElement.getWidget_ids();
            lowerCase = backgroundElement.getChild_widget_direction().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (lowerCase.equals("top")) {
                i2 = 48;
            } else {
                i2 = 80;
            }
            int i4 = i2;
            if (Intrinsics.e(backgroundElement.getTheme(), Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_DARK.INSTANCE)) {
                themeType = ThemeType.THEME_TYPE_DARK;
            } else {
                in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.Companion.getClass();
                themeType = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.defaultTheme;
            }
            ThemeType themeType5 = themeType;
            if (Intrinsics.e(backgroundElement.getTheme(), Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_LIGHT.INSTANCE)) {
                themeType2 = ThemeType.THEME_TYPE_DARK;
            } else {
                themeType2 = ThemeType.THEME_TYPE_LIGHT;
            }
            ThemeType themeType6 = themeType2;
            String id2 = backgroundElement.getId();
            String account_icon2 = backgroundElement.getAccount_icon();
            boolean show_bottom_rounded_corners2 = backgroundElement.getShow_bottom_rounded_corners();
            float aspect_ratio2 = backgroundElement.getAspect_ratio();
            String entity_id2 = backgroundElement.getEntity_id();
            String entity_type2 = backgroundElement.getEntity_type();
            in.swiggy.android.tejas.commons.transformers.c cVar5 = this.frequencyCappingTransformer;
            frequency_capping = backgroundElement.getFrequency_capping();
            if (frequency_capping == null) {
                frequency_capping = new FrequencyCapping(false, null, null, 7, null);
            }
            in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCapping2 = (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar5.transform(frequency_capping);
            background = backgroundElement.getBackground();
            if (background != null) {
                background_color = background.getBackground_color();
            } else {
                background_color = null;
            }
            if (background_color == null) {
                str = "";
            } else {
                str = background_color;
            }
            in.swiggy.android.tejas.commons.transformers.c cVar6 = this.bottomBarThemeConfigTransformer;
            theme_config = backgroundElement.getTheme_config();
            if (theme_config == null) {
                theme_config = new BottomBar.ThemeConfig(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
            }
            arrayList.add(new in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b(id2, eVar, account_icon2, show_bottom_rounded_corners2, aspect_ratio2, widget_ids2, i4, themeType5, str, entity_id2, entity_type2, frequencyCapping2, themeType6, (BottomBarItemThemeConfig) cVar6.transform(theme_config)));
        }
        Layout layout = backgroundLayoutWidget.getLayout();
        if (layout == null || (padding = layout.getWidget_padding()) == null) {
            padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        return new in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a(new in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.c(arrayList, new WidgetMargin((int) padding.getTop(), (int) padding.getRight(), (int) padding.getBottom(), (int) padding.getLeft()), backgroundLayoutWidget.getShow_shimmer_as_loader()));
    }
}
