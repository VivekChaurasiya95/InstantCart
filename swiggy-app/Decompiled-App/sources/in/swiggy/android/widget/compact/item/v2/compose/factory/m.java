package in.swiggy.android.widget.compact.item.v2.compose.factory;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.camera.camera2.internal.f2;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.h0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.operators.flowable.a0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f2 f69786a;
    public final in.swiggy.android.web.intentChooser.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f69787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.titleBar.delegate.f f69788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.imshoppinglist.databinding.f f69789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.web.intentChooser.a f69790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f69791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mxn_common.helpers.b f69792h;

    public m(f2 f2Var, in.swiggy.android.web.intentChooser.b bVar, j jVar, in.swiggy.android.dls.titleBar.delegate.f fVar, in.swiggy.android.imshoppinglist.databinding.f fVar2, in.swiggy.android.web.intentChooser.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.mxn_common.helpers.b bVar2) {
        aVar2.getClass();
        this.f69786a = f2Var;
        this.b = bVar;
        this.f69787c = jVar;
        this.f69788d = fVar;
        this.f69789e = fVar2;
        this.f69790f = aVar;
        this.f69791g = aVar2;
        this.f69792h = bVar2;
    }

    public final a a(h hVar) {
        AnalyticsData analyticsDataCopy$default;
        int lineCount;
        io.reactivex.disposables.b bVarL;
        AnalyticsData analyticsData = hVar.f69771d;
        if (analyticsData != null) {
            Map<String, String> extraData = analyticsData.getExtraData();
            analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, extraData != null ? p0.o(extraData) : null, 127, null);
        } else {
            analyticsDataCopy$default = null;
        }
        Map map = hVar.f69777j;
        Map mapO = map != null ? p0.o(map) : null;
        String str = hVar.f69769a;
        ListingMenuItem listingMenuItem = hVar.b;
        Restaurant restaurant = hVar.f69770c;
        in.swiggy.android.analytics.attribution.b bVar = hVar.f69772e;
        int i2 = hVar.f69773f;
        String str2 = hVar.f69774g;
        String str3 = hVar.f69775h;
        String str4 = hVar.f69776i;
        RequestContextMetadata requestContextMetadata = hVar.f69778k;
        String str5 = hVar.f69779l;
        String str6 = hVar.f69780m;
        boolean z = hVar.n;
        boolean z2 = hVar.o;
        boolean z3 = hVar.p;
        AppType appType = hVar.q;
        f fVar = hVar.r;
        restaurant.getClass();
        appType.getClass();
        h hVar2 = new h(str, listingMenuItem, restaurant, analyticsDataCopy$default, bVar, i2, str2, str3, str4, mapO, requestContextMetadata, str5, str6, z, z2, z3, appType, fVar);
        in.swiggy.android.analytics.interfaces.a aVar = this.f69791g;
        in.swiggy.android.mxn_common.helpers.b bVar2 = this.f69792h;
        f2 f2Var = this.f69786a;
        in.swiggy.android.web.intentChooser.b bVar3 = this.b;
        c cVar = new c(hVar2, f2Var, bVar3, this.f69787c, this.f69788d, this.f69789e, aVar, bVar2);
        final int i3 = 2;
        final int i4 = 1;
        final int i5 = 0;
        if (!cVar.f69762m && cVar.f69760k == null && cVar.f69761l == null) {
            cVar.d(false);
            cVar.c();
            String str7 = listingMenuItem.getMenuItem().mId;
            String str8 = (str7 == null || StringsKt.T(str7)) ? null : str7;
            if (str8 == null) {
                bVarL = EmptyDisposable.INSTANCE;
            } else {
                CompactItemV2ComposeViewModel$init$1 compactItemV2ComposeViewModel$init$1 = new CompactItemV2ComposeViewModel$init$1(0, cVar, c.class, "onMenuItemChanged", "onMenuItemChanged()V", 0);
                final in.swiggy.android.viewmodels.g gVar = new in.swiggy.android.viewmodels.g(13);
                a0 a0VarI = bVar3.f(restaurant).subscribeMenuItemChanged(str8).i(io.reactivex.android.schedulers.b.a());
                final k kVar = new k(0, compactItemV2ComposeViewModel$init$1);
                bVarL = a0VarI.l(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.compact.item.v2.compose.factory.l
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj) {
                        int i6 = i5;
                        Function1 function1 = kVar;
                        switch (i6) {
                            case 0:
                                ((k) function1).invoke(obj);
                                break;
                            case 1:
                                ((in.swiggy.android.viewmodels.g) function1).invoke(obj);
                                break;
                            case 2:
                                ((k) function1).invoke(obj);
                                break;
                            default:
                                ((in.swiggy.android.viewmodels.g) function1).invoke(obj);
                                break;
                        }
                    }
                }, new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.compact.item.v2.compose.factory.l
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj) {
                        int i6 = i4;
                        Function1 function1 = gVar;
                        switch (i6) {
                            case 0:
                                ((k) function1).invoke(obj);
                                break;
                            case 1:
                                ((in.swiggy.android.viewmodels.g) function1).invoke(obj);
                                break;
                            case 2:
                                ((k) function1).invoke(obj);
                                break;
                            default:
                                ((in.swiggy.android.viewmodels.g) function1).invoke(obj);
                                break;
                        }
                    }
                });
            }
            cVar.f69760k = bVarL;
            b bVar4 = new b(cVar);
            final in.swiggy.android.viewmodels.g gVar2 = new in.swiggy.android.viewmodels.g(14);
            a0 a0VarI2 = bVar3.f(restaurant).subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a());
            final k kVar2 = new k(1, bVar4);
            final int i6 = 3;
            cVar.f69761l = (LambdaSubscriber) a0VarI2.l(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.compact.item.v2.compose.factory.l
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i7 = i3;
                    Function1 function1 = kVar2;
                    switch (i7) {
                        case 0:
                            ((k) function1).invoke(obj);
                            break;
                        case 1:
                            ((in.swiggy.android.viewmodels.g) function1).invoke(obj);
                            break;
                        case 2:
                            ((k) function1).invoke(obj);
                            break;
                        default:
                            ((in.swiggy.android.viewmodels.g) function1).invoke(obj);
                            break;
                    }
                }
            }, new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.compact.item.v2.compose.factory.l
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i7 = i6;
                    Function1 function1 = gVar2;
                    switch (i7) {
                        case 0:
                            ((k) function1).invoke(obj);
                            break;
                        case 1:
                            ((in.swiggy.android.viewmodels.g) function1).invoke(obj);
                            break;
                        case 2:
                            ((k) function1).invoke(obj);
                            break;
                        default:
                            ((in.swiggy.android.viewmodels.g) function1).invoke(obj);
                            break;
                    }
                }
            });
        }
        h0 h0Var = new h0(cVar.f69759j, new DefaultCompactItemV2ChildSlotFactory$create$1(1, cVar, c.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new in.swiggy.android.track.v4.service.a0(18), new DefaultCompactItemV2ChildSlotFactory$create$3(0, cVar, c.class, "release", "release()V", 0));
        DefaultCompactItemV2ChildSlotFactory$create$4 defaultCompactItemV2ChildSlotFactory$create$4 = new DefaultCompactItemV2ChildSlotFactory$create$4(0, cVar, c.class, "directContext", "directContext()Ljava/lang/String;", 0);
        MenuItem menuItem = listingMenuItem.getMenuItem();
        boolean zC0 = in.swiggy.android.dish.dishviewmodels.h0.c0(listingMenuItem.getMenuItem(), restaurant);
        in.swiggy.android.web.intentChooser.a aVar2 = this.f69790f;
        in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) aVar2.b;
        menuItem.getClass();
        String str9 = menuItem.mName;
        int i7 = 148;
        if (str9 != null && !StringsKt.T(str9)) {
            int iN = kVar3.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_148dp) - kVar3.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp);
            String str10 = menuItem.mName;
            float fS = kVar3.s(in.swiggy.android.commonsui.ui.g.dimen_14dp);
            Typeface typefaceA = ((in.swiggy.android.commonsui.view.fonts.d) aVar2.f68555c).a(Font.DLSGilroyMedium);
            float fK = kVar3.k(TextStyleV2.BODY2_NEUTRAL_MEDIUM);
            typefaceA.getClass();
            if (iN <= 0) {
                lineCount = 1;
            } else {
                TextPaint textPaint = new TextPaint();
                textPaint.setAntiAlias(true);
                textPaint.setTextSize(fS);
                textPaint.setTypeface(typefaceA);
                textPaint.setLetterSpacing(fK);
                lineCount = new StaticLayout(str10, textPaint, iN, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
            }
            i7 = 148 + (lineCount < 2 ? 25 : 43);
        }
        String str11 = menuItem.rating;
        if (str11 != null && str11.length() != 0) {
            i4 = 0;
        }
        if (i4 == 0) {
            i7 += 24;
        }
        int i8 = i7 + 20;
        if (zC0) {
            i8 = i7 + 47;
        }
        return new a(h0Var, defaultCompactItemV2ChildSlotFactory$create$4, i8);
    }
}
