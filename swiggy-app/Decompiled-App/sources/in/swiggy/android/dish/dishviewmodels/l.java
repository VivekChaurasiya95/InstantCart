package in.swiggy.android.dish.dishviewmodels;

import androidx.lifecycle.ViewModel;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f43604a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f43605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MenuSpecialItemCategoryTags f43606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f43607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f43608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f43609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f43610h;

    public l(MenuItem menuItem, boolean z) {
        List<MenuSpecialItemCategoryTags> list;
        this.f43604a = menuItem;
        this.b = z;
        final int i2 = 0;
        this.f43605c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v7, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ?? arrayList;
                List<MenuSpecialItemCategoryTags> list2;
                TextStyleV2 textStyleV2L0;
                DlsFontV2 dlsFontV2B0;
                String textColor;
                int i3 = i2;
                boolean z2 = false;
                l lVar = this.b;
                switch (i3) {
                    case 0:
                        MenuItem menuItem2 = lVar.f43604a;
                        return Boolean.valueOf(menuItem2 != null ? Intrinsics.e(menuItem2.isGuiltFree, Boolean.TRUE) : false);
                    case 1:
                        if (!((Boolean) lVar.f43605c.getF87262a()).booleanValue()) {
                            MenuItem menuItem3 = lVar.f43604a;
                            if (menuItem3 != null ? Intrinsics.e(menuItem3.isKidCategory, Boolean.TRUE) : false) {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 2:
                        MenuItem menuItem4 = lVar.f43604a;
                        if (menuItem4 == null || (list2 = menuItem4.newSpecialCategoryTags) == null) {
                            arrayList = EmptyList.f87280a;
                        } else {
                            List<MenuSpecialItemCategoryTags> list3 = list2;
                            arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
                            for (MenuSpecialItemCategoryTags menuSpecialItemCategoryTags : list3) {
                                String text = menuSpecialItemCategoryTags.getText();
                                TextColor textColorC = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags.getTextColor(), "color_highlight");
                                LabelFont font = menuSpecialItemCategoryTags.getFont();
                                if (font == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                                    textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                                }
                                arrayList.add(new in.swiggy.dls.componentkit.menuitem.dishtagitem.e(textColorC, textStyleV2L0, text));
                            }
                        }
                        return new in.swiggy.dls.componentkit.menuitem.dishtagitem.d(arrayList);
                    case 3:
                        return Integer.valueOf(((Boolean) lVar.f43607e.getF87262a()).booleanValue() ? in.swiggy.android.composer.c.ic_kids_favourite : in.swiggy.android.composer.c.ic_guiltfree);
                    default:
                        MenuSpecialItemCategoryTags menuSpecialItemCategoryTags2 = lVar.f43606d;
                        if (Intrinsics.e((menuSpecialItemCategoryTags2 == null || (textColor = menuSpecialItemCategoryTags2.getTextColor()) == null) ? null : Boolean.valueOf(kotlin.text.x.x(textColor, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)), Boolean.TRUE)) {
                            return TextColor.COLOR_HIGHLIGHT;
                        }
                        return in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags2 != null ? menuSpecialItemCategoryTags2.getTextColor() : null, "color_highlight");
                }
            }
        });
        this.f43606d = (menuItem == null || (list = menuItem.newSpecialCategoryTags) == null) ? null : (MenuSpecialItemCategoryTags) CollectionsKt.firstOrNull(list);
        final int i3 = 1;
        this.f43607e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v7, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ?? arrayList;
                List<MenuSpecialItemCategoryTags> list2;
                TextStyleV2 textStyleV2L0;
                DlsFontV2 dlsFontV2B0;
                String textColor;
                int i4 = i3;
                boolean z2 = false;
                l lVar = this.b;
                switch (i4) {
                    case 0:
                        MenuItem menuItem2 = lVar.f43604a;
                        return Boolean.valueOf(menuItem2 != null ? Intrinsics.e(menuItem2.isGuiltFree, Boolean.TRUE) : false);
                    case 1:
                        if (!((Boolean) lVar.f43605c.getF87262a()).booleanValue()) {
                            MenuItem menuItem3 = lVar.f43604a;
                            if (menuItem3 != null ? Intrinsics.e(menuItem3.isKidCategory, Boolean.TRUE) : false) {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 2:
                        MenuItem menuItem4 = lVar.f43604a;
                        if (menuItem4 == null || (list2 = menuItem4.newSpecialCategoryTags) == null) {
                            arrayList = EmptyList.f87280a;
                        } else {
                            List<MenuSpecialItemCategoryTags> list3 = list2;
                            arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
                            for (MenuSpecialItemCategoryTags menuSpecialItemCategoryTags : list3) {
                                String text = menuSpecialItemCategoryTags.getText();
                                TextColor textColorC = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags.getTextColor(), "color_highlight");
                                LabelFont font = menuSpecialItemCategoryTags.getFont();
                                if (font == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                                    textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                                }
                                arrayList.add(new in.swiggy.dls.componentkit.menuitem.dishtagitem.e(textColorC, textStyleV2L0, text));
                            }
                        }
                        return new in.swiggy.dls.componentkit.menuitem.dishtagitem.d(arrayList);
                    case 3:
                        return Integer.valueOf(((Boolean) lVar.f43607e.getF87262a()).booleanValue() ? in.swiggy.android.composer.c.ic_kids_favourite : in.swiggy.android.composer.c.ic_guiltfree);
                    default:
                        MenuSpecialItemCategoryTags menuSpecialItemCategoryTags2 = lVar.f43606d;
                        if (Intrinsics.e((menuSpecialItemCategoryTags2 == null || (textColor = menuSpecialItemCategoryTags2.getTextColor()) == null) ? null : Boolean.valueOf(kotlin.text.x.x(textColor, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)), Boolean.TRUE)) {
                            return TextColor.COLOR_HIGHLIGHT;
                        }
                        return in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags2 != null ? menuSpecialItemCategoryTags2.getTextColor() : null, "color_highlight");
                }
            }
        });
        final int i4 = 2;
        this.f43608f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v7, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ?? arrayList;
                List<MenuSpecialItemCategoryTags> list2;
                TextStyleV2 textStyleV2L0;
                DlsFontV2 dlsFontV2B0;
                String textColor;
                int i5 = i4;
                boolean z2 = false;
                l lVar = this.b;
                switch (i5) {
                    case 0:
                        MenuItem menuItem2 = lVar.f43604a;
                        return Boolean.valueOf(menuItem2 != null ? Intrinsics.e(menuItem2.isGuiltFree, Boolean.TRUE) : false);
                    case 1:
                        if (!((Boolean) lVar.f43605c.getF87262a()).booleanValue()) {
                            MenuItem menuItem3 = lVar.f43604a;
                            if (menuItem3 != null ? Intrinsics.e(menuItem3.isKidCategory, Boolean.TRUE) : false) {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 2:
                        MenuItem menuItem4 = lVar.f43604a;
                        if (menuItem4 == null || (list2 = menuItem4.newSpecialCategoryTags) == null) {
                            arrayList = EmptyList.f87280a;
                        } else {
                            List<MenuSpecialItemCategoryTags> list3 = list2;
                            arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
                            for (MenuSpecialItemCategoryTags menuSpecialItemCategoryTags : list3) {
                                String text = menuSpecialItemCategoryTags.getText();
                                TextColor textColorC = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags.getTextColor(), "color_highlight");
                                LabelFont font = menuSpecialItemCategoryTags.getFont();
                                if (font == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                                    textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                                }
                                arrayList.add(new in.swiggy.dls.componentkit.menuitem.dishtagitem.e(textColorC, textStyleV2L0, text));
                            }
                        }
                        return new in.swiggy.dls.componentkit.menuitem.dishtagitem.d(arrayList);
                    case 3:
                        return Integer.valueOf(((Boolean) lVar.f43607e.getF87262a()).booleanValue() ? in.swiggy.android.composer.c.ic_kids_favourite : in.swiggy.android.composer.c.ic_guiltfree);
                    default:
                        MenuSpecialItemCategoryTags menuSpecialItemCategoryTags2 = lVar.f43606d;
                        if (Intrinsics.e((menuSpecialItemCategoryTags2 == null || (textColor = menuSpecialItemCategoryTags2.getTextColor()) == null) ? null : Boolean.valueOf(kotlin.text.x.x(textColor, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)), Boolean.TRUE)) {
                            return TextColor.COLOR_HIGHLIGHT;
                        }
                        return in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags2 != null ? menuSpecialItemCategoryTags2.getTextColor() : null, "color_highlight");
                }
            }
        });
        final int i5 = 3;
        this.f43609g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v7, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ?? arrayList;
                List<MenuSpecialItemCategoryTags> list2;
                TextStyleV2 textStyleV2L0;
                DlsFontV2 dlsFontV2B0;
                String textColor;
                int i6 = i5;
                boolean z2 = false;
                l lVar = this.b;
                switch (i6) {
                    case 0:
                        MenuItem menuItem2 = lVar.f43604a;
                        return Boolean.valueOf(menuItem2 != null ? Intrinsics.e(menuItem2.isGuiltFree, Boolean.TRUE) : false);
                    case 1:
                        if (!((Boolean) lVar.f43605c.getF87262a()).booleanValue()) {
                            MenuItem menuItem3 = lVar.f43604a;
                            if (menuItem3 != null ? Intrinsics.e(menuItem3.isKidCategory, Boolean.TRUE) : false) {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 2:
                        MenuItem menuItem4 = lVar.f43604a;
                        if (menuItem4 == null || (list2 = menuItem4.newSpecialCategoryTags) == null) {
                            arrayList = EmptyList.f87280a;
                        } else {
                            List<MenuSpecialItemCategoryTags> list3 = list2;
                            arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
                            for (MenuSpecialItemCategoryTags menuSpecialItemCategoryTags : list3) {
                                String text = menuSpecialItemCategoryTags.getText();
                                TextColor textColorC = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags.getTextColor(), "color_highlight");
                                LabelFont font = menuSpecialItemCategoryTags.getFont();
                                if (font == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                                    textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                                }
                                arrayList.add(new in.swiggy.dls.componentkit.menuitem.dishtagitem.e(textColorC, textStyleV2L0, text));
                            }
                        }
                        return new in.swiggy.dls.componentkit.menuitem.dishtagitem.d(arrayList);
                    case 3:
                        return Integer.valueOf(((Boolean) lVar.f43607e.getF87262a()).booleanValue() ? in.swiggy.android.composer.c.ic_kids_favourite : in.swiggy.android.composer.c.ic_guiltfree);
                    default:
                        MenuSpecialItemCategoryTags menuSpecialItemCategoryTags2 = lVar.f43606d;
                        if (Intrinsics.e((menuSpecialItemCategoryTags2 == null || (textColor = menuSpecialItemCategoryTags2.getTextColor()) == null) ? null : Boolean.valueOf(kotlin.text.x.x(textColor, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)), Boolean.TRUE)) {
                            return TextColor.COLOR_HIGHLIGHT;
                        }
                        return in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags2 != null ? menuSpecialItemCategoryTags2.getTextColor() : null, "color_highlight");
                }
            }
        });
        final int i6 = 4;
        this.f43610h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.dishviewmodels.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v7, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ?? arrayList;
                List<MenuSpecialItemCategoryTags> list2;
                TextStyleV2 textStyleV2L0;
                DlsFontV2 dlsFontV2B0;
                String textColor;
                int i7 = i6;
                boolean z2 = false;
                l lVar = this.b;
                switch (i7) {
                    case 0:
                        MenuItem menuItem2 = lVar.f43604a;
                        return Boolean.valueOf(menuItem2 != null ? Intrinsics.e(menuItem2.isGuiltFree, Boolean.TRUE) : false);
                    case 1:
                        if (!((Boolean) lVar.f43605c.getF87262a()).booleanValue()) {
                            MenuItem menuItem3 = lVar.f43604a;
                            if (menuItem3 != null ? Intrinsics.e(menuItem3.isKidCategory, Boolean.TRUE) : false) {
                                z2 = true;
                            }
                        }
                        return Boolean.valueOf(z2);
                    case 2:
                        MenuItem menuItem4 = lVar.f43604a;
                        if (menuItem4 == null || (list2 = menuItem4.newSpecialCategoryTags) == null) {
                            arrayList = EmptyList.f87280a;
                        } else {
                            List<MenuSpecialItemCategoryTags> list3 = list2;
                            arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
                            for (MenuSpecialItemCategoryTags menuSpecialItemCategoryTags : list3) {
                                String text = menuSpecialItemCategoryTags.getText();
                                TextColor textColorC = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags.getTextColor(), "color_highlight");
                                LabelFont font = menuSpecialItemCategoryTags.getFont();
                                if (font == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                                    textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                                }
                                arrayList.add(new in.swiggy.dls.componentkit.menuitem.dishtagitem.e(textColorC, textStyleV2L0, text));
                            }
                        }
                        return new in.swiggy.dls.componentkit.menuitem.dishtagitem.d(arrayList);
                    case 3:
                        return Integer.valueOf(((Boolean) lVar.f43607e.getF87262a()).booleanValue() ? in.swiggy.android.composer.c.ic_kids_favourite : in.swiggy.android.composer.c.ic_guiltfree);
                    default:
                        MenuSpecialItemCategoryTags menuSpecialItemCategoryTags2 = lVar.f43606d;
                        if (Intrinsics.e((menuSpecialItemCategoryTags2 == null || (textColor = menuSpecialItemCategoryTags2.getTextColor()) == null) ? null : Boolean.valueOf(kotlin.text.x.x(textColor, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)), Boolean.TRUE)) {
                            return TextColor.COLOR_HIGHLIGHT;
                        }
                        return in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags2 != null ? menuSpecialItemCategoryTags2.getTextColor() : null, "color_highlight");
                }
            }
        });
    }
}
