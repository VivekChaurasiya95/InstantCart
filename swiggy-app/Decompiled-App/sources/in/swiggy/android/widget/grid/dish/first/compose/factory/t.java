package in.swiggy.android.widget.grid.dish.first.compose.factory;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.core.view.d2;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.presentation.food.v2.DishCollectionType;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.i2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.compose.kit.w0;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements in.swiggy.android.widget.compose.kit.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f72027a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ICartServiceProvider f72028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f72029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f72030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f72031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f72032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f72033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f72034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dish.impl.a f72035j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b2 f72036k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.floatingwidget.view.a f72037l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f72038m;
    public final in.swiggy.android.mvvm.services.k n;
    public final in.swiggy.android.commonsui.view.fonts.d o;
    public final in.swiggy.android.widget.dynamic.widget.compose.factory.c p;
    public final Optional q;

    public t(in.swiggy.android.analytics.interfaces.a aVar, String str, ICartServiceProvider iCartServiceProvider, IFeatureFlags iFeatureFlags, in.swiggy.android.accounts.fragmentservices.impl.e eVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.dish.impl.a aVar3, b2 b2Var, in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar4, in.swiggy.android.commons.utils.a aVar5, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.widget.dynamic.widget.compose.factory.c cVar2, Optional optional) {
        aVar.getClass();
        str.getClass();
        iCartServiceProvider.getClass();
        iFeatureFlags.getClass();
        iVar.getClass();
        jVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        b2Var.getClass();
        bVar.getClass();
        aVar5.getClass();
        kVar.getClass();
        dVar.getClass();
        optional.getClass();
        this.f72027a = aVar;
        this.b = str;
        this.f72028c = iCartServiceProvider;
        this.f72029d = iFeatureFlags;
        this.f72030e = eVar;
        this.f72031f = iVar;
        this.f72032g = jVar;
        this.f72033h = cVar;
        this.f72034i = aVar2;
        this.f72035j = aVar3;
        this.f72036k = b2Var;
        this.f72037l = aVar4;
        this.f72038m = aVar5;
        this.n = kVar;
        this.o = dVar;
        this.p = cVar2;
        this.q = optional;
    }

    public static float g(in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        float f2;
        float f3;
        float f4;
        if (aVar2 instanceof i2) {
            f2 = ((i2) aVar2).b;
        } else {
            if ((aVar instanceof f2) && (aVar2 instanceof f2)) {
                f3 = ((f2) aVar2).b;
                f4 = ((f2) aVar).b;
            } else if ((aVar instanceof k2) && (aVar2 instanceof k2)) {
                f3 = ((k2) aVar2).b;
                f4 = ((k2) aVar).b;
            } else {
                f2 = 1.1596385f;
            }
            f2 = f3 / f4;
        }
        Float fValueOf = Float.valueOf(f2);
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Math.abs(f2) > Float.MAX_VALUE) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return fValueOf.floatValue();
        }
        return 1.1596385f;
    }

    @Override // in.swiggy.android.widget.compose.kit.p
    public final Set a() {
        return x0.b(kotlin.jvm.internal.q.a(GridDishFirstSection.class));
    }

    /* JADX WARN: Code duplicated, block: B:158:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:161:0x0302  */
    /* JADX WARN: Code duplicated, block: B:162:0x0304  */
    /* JADX WARN: Code duplicated, block: B:165:0x0309  */
    /* JADX WARN: Code duplicated, block: B:166:0x0310  */
    /* JADX WARN: Code duplicated, block: B:169:0x031e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0322  */
    /* JADX WARN: Code duplicated, block: B:172:0x0325  */
    /* JADX WARN: Code duplicated, block: B:175:0x0330  */
    /* JADX WARN: Code duplicated, block: B:177:0x0333  */
    /* JADX WARN: Code duplicated, block: B:179:0x033a  */
    /* JADX WARN: Code duplicated, block: B:181:0x033f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0345  */
    /* JADX WARN: Code duplicated, block: B:186:0x036b  */
    /* JADX WARN: Code duplicated, block: B:189:0x0373  */
    /* JADX WARN: Code duplicated, block: B:190:0x0375  */
    /* JADX WARN: Code duplicated, block: B:192:0x0395  */
    /* JADX WARN: Code duplicated, block: B:194:0x039a  */
    /* JADX WARN: Code duplicated, block: B:196:0x039f  */
    /* JADX WARN: Code duplicated, block: B:199:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:204:0x03df  */
    /* JADX WARN: Code duplicated, block: B:205:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:208:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:212:0x040e  */
    /* JADX WARN: Code duplicated, block: B:216:0x042d  */
    /* JADX WARN: Code duplicated, block: B:218:0x0435  */
    /* JADX WARN: Code duplicated, block: B:220:0x0449  */
    /* JADX WARN: Code duplicated, block: B:223:0x045d  */
    /* JADX WARN: Code duplicated, block: B:224:0x0464  */
    /* JADX WARN: Code duplicated, block: B:227:0x048a  */
    /* JADX WARN: Code duplicated, block: B:228:0x048d  */
    /* JADX WARN: Code duplicated, block: B:231:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:232:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:238:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:241:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:243:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:244:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:247:0x0515  */
    /* JADX WARN: Code duplicated, block: B:249:0x0555  */
    /* JADX WARN: Code duplicated, block: B:252:0x0559  */
    /* JADX WARN: Code duplicated, block: B:253:0x055d  */
    /* JADX WARN: Code duplicated, block: B:255:0x0562  */
    /* JADX WARN: Code duplicated, block: B:256:0x0565  */
    /* JADX WARN: Code duplicated, block: B:259:0x0572  */
    /* JADX WARN: Code duplicated, block: B:262:0x0603  */
    /* JADX WARN: Code duplicated, block: B:265:0x061f  */
    /* JADX WARN: Code duplicated, block: B:266:0x0623  */
    /* JADX WARN: Code duplicated, block: B:269:0x062a  */
    /* JADX WARN: Code duplicated, block: B:272:0x0633  */
    /* JADX WARN: Code duplicated, block: B:273:0x0636  */
    /* JADX WARN: Code duplicated, block: B:293:0x0685  */
    /* JADX WARN: Code duplicated, block: B:296:0x068c  */
    /* JADX WARN: Code duplicated, block: B:297:0x0691  */
    /* JADX WARN: Code duplicated, block: B:307:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:308:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:310:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:314:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:316:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:317:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:324:0x0721  */
    /* JADX WARN: Code duplicated, block: B:327:0x0774  */
    /* JADX WARN: Code duplicated, block: B:329:0x0785  */
    /* JADX WARN: Code duplicated, block: B:332:0x0790  */
    /* JADX WARN: Code duplicated, block: B:336:0x079e  */
    /* JADX WARN: Code duplicated, block: B:338:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:342:0x07be  */
    /* JADX WARN: Code duplicated, block: B:344:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:347:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:361:0x081b  */
    /* JADX WARN: Code duplicated, block: B:370:0x0847  */
    /* JADX WARN: Code duplicated, block: B:372:0x084b  */
    /* JADX WARN: Code duplicated, block: B:374:0x0861  */
    /* JADX WARN: Code duplicated, block: B:375:0x0863  */
    /* JADX WARN: Code duplicated, block: B:377:0x0866  */
    /* JADX WARN: Code duplicated, block: B:379:0x087c  */
    /* JADX WARN: Code duplicated, block: B:380:0x087e  */
    /* JADX WARN: Code duplicated, block: B:383:0x0885  */
    /* JADX WARN: Code duplicated, block: B:385:0x08a2  */
    /* JADX WARN: Code duplicated, block: B:387:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:389:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:390:0x08af  */
    /* JADX WARN: Code duplicated, block: B:392:0x08b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:393:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:394:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:395:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:397:0x08be  */
    /* JADX WARN: Code duplicated, block: B:399:0x08c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:400:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:406:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:411:0x0928  */
    /* JADX WARN: Code duplicated, block: B:413:0x092c  */
    /* JADX WARN: Code duplicated, block: B:414:0x092f  */
    /* JADX WARN: Code duplicated, block: B:417:0x094e  */
    /* JADX WARN: Code duplicated, block: B:419:0x0958  */
    /* JADX WARN: Code duplicated, block: B:420:0x095b  */
    /* JADX WARN: Code duplicated, block: B:423:0x0982  */
    /* JADX WARN: Code duplicated, block: B:425:0x098e  */
    /* JADX WARN: Code duplicated, block: B:427:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:428:0x09be  */
    /* JADX WARN: Code duplicated, block: B:431:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:433:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:434:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:436:0x0a6e  */
    /* JADX WARN: Code duplicated, block: B:446:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:449:0x0ad7  */
    /* JADX WARN: Code duplicated, block: B:451:0x0b10  */
    /* JADX WARN: Code duplicated, block: B:453:0x0b16  */
    /* JADX WARN: Code duplicated, block: B:458:0x0b5b  */
    /* JADX WARN: Code duplicated, block: B:461:0x0b65  */
    /* JADX WARN: Code duplicated, block: B:469:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:472:0x0b9f  */
    /* JADX WARN: Code duplicated, block: B:474:0x0bb1  */
    /* JADX WARN: Code duplicated, block: B:479:0x0bc5  */
    /* JADX WARN: Code duplicated, block: B:482:0x0bd0  */
    /* JADX WARN: Code duplicated, block: B:483:0x0bd3  */
    /* JADX WARN: Code duplicated, block: B:486:0x0bdb  */
    /* JADX WARN: Code duplicated, block: B:487:0x0bde  */
    /* JADX WARN: Code duplicated, block: B:492:0x0be9  */
    /* JADX WARN: Code duplicated, block: B:495:0x0bf3  */
    /* JADX WARN: Code duplicated, block: B:496:0x0bf6  */
    /* JADX WARN: Code duplicated, block: B:499:0x0c00  */
    /* JADX WARN: Code duplicated, block: B:500:0x0c03  */
    /* JADX WARN: Code duplicated, block: B:506:0x0c39  */
    /* JADX WARN: Code duplicated, block: B:509:0x0c3e  */
    /* JADX WARN: Code duplicated, block: B:511:0x0c42  */
    /* JADX WARN: Code duplicated, block: B:514:0x0c80  */
    /* JADX WARN: Code duplicated, block: B:516:0x0c84  */
    /* JADX WARN: Code duplicated, block: B:518:0x0c9b  */
    /* JADX WARN: Code duplicated, block: B:519:0x0c9f  */
    /* JADX WARN: Code duplicated, block: B:521:0x0ca2  */
    /* JADX WARN: Code duplicated, block: B:522:0x0cab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:523:0x0cad  */
    /* JADX WARN: Code duplicated, block: B:524:0x0cb0  */
    /* JADX WARN: Code duplicated, block: B:527:0x0cf3  */
    /* JADX WARN: Code duplicated, block: B:528:0x0cf6  */
    /* JADX WARN: Code duplicated, block: B:530:0x0d21 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:531:0x0d23  */
    /* JADX WARN: Code duplicated, block: B:533:0x0d44  */
    /* JADX WARN: Code duplicated, block: B:534:0x0d48  */
    /* JADX WARN: Code duplicated, block: B:536:0x0d4b  */
    /* JADX WARN: Code duplicated, block: B:537:0x0d54 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:538:0x0d56  */
    /* JADX WARN: Code duplicated, block: B:539:0x0d59  */
    /* JADX WARN: Code duplicated, block: B:541:0x0d5d  */
    /* JADX WARN: Code duplicated, block: B:542:0x0d60  */
    /* JADX WARN: Code duplicated, block: B:548:0x0d94  */
    /* JADX WARN: Code duplicated, block: B:551:0x0d99  */
    /* JADX WARN: Code duplicated, block: B:552:0x0d9b  */
    /* JADX WARN: Code duplicated, block: B:554:0x0dea  */
    /* JADX WARN: Code duplicated, block: B:556:0x0ded  */
    /* JADX WARN: Code duplicated, block: B:558:0x0e04  */
    /* JADX WARN: Code duplicated, block: B:559:0x0e08  */
    /* JADX WARN: Code duplicated, block: B:578:0x03d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x03ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x0e50 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:584:0x0e5b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:585:0x08e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x0b90 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x0b58 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x0b79 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:? A[LOOP:4: B:459:0x0b5f->B:595:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x07b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x0409 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x03ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x012d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v155 */
    /* JADX WARN: Type inference failed for: r0v156, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v166 */
    /* JADX WARN: Type inference failed for: r0v167 */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v132 */
    @Override // in.swiggy.android.widget.compose.kit.p
    public final List b(GridWidgetItem gridWidgetItem, GridLayout gridLayout, in.swiggy.android.widget.compose.kit.m mVar) throws JSONException {
        boolean z;
        in.swiggy.android.commons.utils.contextservice.c cVar;
        int i2;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar;
        GridDishFirstSection gridDishFirstSection;
        ?? arrayList;
        Iterator it;
        float f2;
        float f3;
        Typeface typeface;
        int lineCount;
        ?? r0;
        WidgetType widgetType;
        boolean z2;
        boolean showMetaInfo;
        int i3;
        int iN;
        in.swiggy.android.commons.utils.contextservice.b bVar;
        float fN;
        i2 i2Var;
        float fFloatValue;
        float f4;
        androidx.recyclerview.widget.s sVar;
        Integer num;
        ArrayList arrayList2;
        int i4;
        int i5;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar2;
        String str;
        ICartService cartService;
        Integer gridPosition;
        int iIntValue;
        t0 t0Var;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar3;
        GridEntity gridEntity;
        boolean z3;
        GridDishFirstSection gridDishFirstSection2;
        w0 w0Var;
        in.swiggy.android.widget.dish.compose.kit.u uVar;
        String str2;
        String str3;
        int i6;
        int columns;
        androidx.recyclerview.widget.s sVar2;
        int i7;
        boolean z4;
        Map map;
        String menuCategoryIdentifier;
        MenuItem menuItem;
        Restaurant restaurant;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar4;
        String str4;
        GridDishFirstSection gridDishFirstSection3;
        LinkedHashMap linkedHashMapS;
        String str5;
        String str6;
        MenuItemOfferCategory menuItemOfferCategory;
        String strName;
        PriceComparisonComms priceComparisonComms;
        List data;
        String strB0;
        String str7;
        String str8;
        String strB1;
        WidgetType widgetType2;
        String str9;
        AnalyticsData analyticsData;
        StringBuilder sb;
        String str10;
        List<ListingMenuItem> comboItems;
        String str11;
        JSONObject jSONObjectJ0;
        PriceComparisonCommsItem priceComparisonCommsItem;
        JSONObject jSONObjectJ1;
        String str12;
        AnalyticsData analyticsData2;
        boolean z5;
        boolean z6;
        boolean zE;
        AnalyticsData analyticsData3;
        boolean z7;
        Map mapC;
        Map map2;
        e0 e0Var;
        g1 g1Var;
        boolean z8;
        boolean z9;
        boolean z10;
        IFeatureFlags iFeatureFlags;
        AnalyticsData analyticsData4;
        a aVar5;
        boolean z11;
        Function0 function0;
        in.swiggy.android.mxn.feature.floatingwidget.view.a aVar6;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar;
        boolean z12;
        in.swiggy.android.repositories.interfaces.a aVar7;
        in.swiggy.android.commonsui.utils.dls.i iVar;
        in.swiggy.android.dish.impl.a aVar8;
        Optional optional;
        boolean z13;
        float f5;
        float f6;
        int i8;
        float f7;
        Object rVar;
        e2 e2Var;
        Float fValueOf;
        boolean z14;
        WidgetTheme widgetTheme;
        ThemeType themeType;
        boolean z15;
        ThemeInfo defaultMode;
        e2 e2Var2;
        Float fValueOf2;
        boolean z16;
        Object a0Var;
        boolean shouldShowRating;
        boolean shouldShowRestaurantName;
        List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items;
        Iterator it2;
        boolean z17;
        List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items2;
        boolean z18;
        Iterator it3;
        PriceComparisonComms priceComparisonComms2;
        boolean z19;
        ArrayList data2;
        boolean z20;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        WidgetTheme widgetTheme2;
        ThemeType themeType2;
        boolean z21;
        ThemeInfo defaultMode2;
        in.swiggy.android.widget.griddishfirst.view.di.a e2Var3;
        IFeatureFlags iFeatureFlags2;
        float f13;
        boolean z22;
        ThemeCategories themeCategories;
        BusinessLine businessLine;
        in.swiggy.android.dls.theme.ThemeType themeType3;
        in.swiggy.android.dls.theme.ThemeType themeType4;
        in.swiggy.android.dls.theme.ThemeType themeType5;
        AnalyticsData analytics;
        String str13;
        LinkedHashMap linkedHashMap;
        int i9;
        String str14;
        String str15;
        GridHeaderData header;
        ArrayList arrayList3;
        Iterator it4;
        Integer numValueOf;
        Integer numValueOf2;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar9;
        Integer numF;
        androidx.recyclerview.widget.s sVar3;
        int iN2;
        int iN3;
        boolean z23;
        int i10;
        float f14;
        Float fValueOf3;
        in.swiggy.android.widget.griddishfirst.view.di.a e2Var4;
        String str16;
        Dimension height;
        Dimension width;
        GridLayout gridLayout2 = gridLayout;
        in.swiggy.android.widget.compose.kit.h hVar = mVar.f69926a;
        gridWidgetItem.getClass();
        gridLayout2.getClass();
        Float fValueOf4 = Float.valueOf(385.0f);
        GridDishFirstSection gridDishFirstSection4 = gridWidgetItem instanceof GridDishFirstSection ? (GridDishFirstSection) gridWidgetItem : null;
        if (gridDishFirstSection4 != null) {
            WidgetType widgetType3 = gridDishFirstSection4.getWidgetType();
            widgetType3.getClass();
            boolean z24 = widgetType3 == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING || widgetType3 == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD;
            boolean z25 = gridDishFirstSection4.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2;
            boolean z26 = gridDishFirstSection4.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2;
            FavouriteItemStyle itemStyle = gridDishFirstSection4.getItemStyle();
            in.swiggy.android.widget.griddishfirst.view.di.a aVarN0 = (itemStyle == null || (width = itemStyle.getWidth()) == null) ? null : in.swiggy.android.orderdetails.utils.b.n0(width);
            in.swiggy.android.widget.griddishfirst.view.di.a e2Var5 = aVarN0 == null ? (z24 || z25 || z26) ? new e2(332.0f) : new f2(0.7f) : aVarN0;
            FavouriteItemStyle itemStyle2 = gridDishFirstSection4.getItemStyle();
            in.swiggy.android.widget.griddishfirst.view.di.a aVarN1 = (itemStyle2 == null || (height = itemStyle2.getHeight()) == null) ? null : in.swiggy.android.orderdetails.utils.b.n0(height);
            w0 w0Var2 = mVar.f69930f;
            GridEntity gridEntity2 = mVar.b;
            String str17 = hVar.f69878c;
            if (StringsKt.T(str17)) {
                str17 = null;
            }
            if (str17 == null) {
                str17 = this.b;
            }
            String str18 = str17;
            WidgetType widgetType4 = gridDishFirstSection4.getWidgetType();
            widgetType4.getClass();
            switch (u.f72039a[widgetType4.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    boolean z27 = gridDishFirstSection4.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED;
                    WidgetType widgetType5 = gridDishFirstSection4.getWidgetType();
                    widgetType5.getClass();
                    boolean z28 = widgetType5 == WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT || widgetType5 == WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_V2 || z27;
                    if (z28) {
                        List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items3 = gridDishFirstSection4.getItems();
                        items3.getClass();
                        if ((items3 instanceof Collection) && items3.isEmpty()) {
                            z = false;
                        } else {
                            Iterator it5 = items3.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    in.swiggy.android.tejas.commons.feature.dishfirst.a aVar10 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) it5.next();
                                    String str19 = aVar10.getMenuItem().getMenuItem().rating;
                                    if (str19 != null && str19.length() != 0 && (str16 = aVar10.getMenuItem().getMenuItem().ratingCountV2) != null && str16.length() != 0) {
                                        z = true;
                                    }
                                } else {
                                    z = false;
                                }
                            }
                        }
                    } else {
                        z = false;
                    }
                    boolean z29 = gridDishFirstSection4.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT;
                    boolean z30 = gridDishFirstSection4.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE;
                    if (aVarN0 == null) {
                        aVarN0 = new e2(232.0f);
                    }
                    in.swiggy.android.widget.griddishfirst.view.di.a aVar11 = aVarN0;
                    in.swiggy.android.widget.griddishfirst.view.di.a e2Var6 = aVarN1 == null ? new e2((gridDishFirstSection4.getShowMetaInfo() ? 25.0f : 0.0f) + 260.0f) : aVarN1;
                    WidgetType widgetType6 = gridDishFirstSection4.getWidgetType();
                    WidgetType widgetType7 = WidgetType.WIDGET_TYPE_DISH_FIRST;
                    boolean z31 = widgetType6 == widgetType7 || gridDishFirstSection4.getWidgetType() == WidgetType.WIDGET_TYPE_DIGITAL_MENU;
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f72033h;
                    if (z31) {
                        Integer numF2 = f(e2Var5, gridLayout2);
                        if (numF2 != null) {
                            i2 = 2;
                            cVar = cVar2;
                            e2Var4 = new e2(((in.swiggy.android.commons.utils.contextservice.b) cVar).N(numF2.intValue() + 2));
                        } else {
                            cVar = cVar2;
                            i2 = 2;
                            e2Var4 = e2Var5;
                        }
                        aVar = e2Var4;
                    } else {
                        cVar = cVar2;
                        i2 = 2;
                        aVar = e2Var5;
                    }
                    WidgetType widgetType8 = gridDishFirstSection4.getWidgetType();
                    in.swiggy.android.mvvm.services.k kVar = this.n;
                    IFeatureFlags iFeatureFlags3 = this.f72029d;
                    if ((widgetType8 == widgetType7 || gridDishFirstSection4.getWidgetType() == WidgetType.WIDGET_TYPE_DIGITAL_MENU) && !gridDishFirstSection4.getItems().isEmpty()) {
                        Integer numF3 = f(e2Var5, gridLayout2);
                        if (numF3 != null) {
                            int iIntValue2 = numF3.intValue() - kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
                            float fS = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                            Typeface typefaceA = this.o.a(Font.DLSGilroyBold);
                            float fK = kVar.k(TextStyleV2.BODY2_NEUTRAL_BOLD);
                            boolean zO = com.facebook.appevents.j.O(iFeatureFlags3.getValue("use_text_line_count_v2_for_dish_first"), false);
                            List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items4 = gridDishFirstSection4.getItems();
                            arrayList = new ArrayList(kotlin.collections.b0.q(items4, 10));
                            Iterator it6 = items4.iterator();
                            while (it6.hasNext()) {
                                String str20 = ((in.swiggy.android.tejas.commons.feature.dishfirst.a) it6.next()).getMenuItem().getMenuItem().mName;
                                if (zO) {
                                    lineCount = androidx.camera.core.impl.utils.executor.i.D(str20, fS, iIntValue2, typefaceA, fK, ((in.swiggy.android.commons.utils.contextservice.b) cVar).t());
                                    it = it6;
                                    f2 = fS;
                                    f3 = fK;
                                    typeface = typefaceA;
                                } else {
                                    it = it6;
                                    f2 = fS;
                                    f3 = fK;
                                    typefaceA.getClass();
                                    if (iIntValue2 <= 0) {
                                        typeface = typefaceA;
                                        lineCount = 1;
                                    } else {
                                        TextPaint textPaint = new TextPaint();
                                        textPaint.setAntiAlias(true);
                                        textPaint.setTextSize(f2);
                                        typeface = typefaceA;
                                        textPaint.setTypeface(typeface);
                                        textPaint.setLetterSpacing(f3);
                                        lineCount = new StaticLayout(str20, textPaint, iIntValue2, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
                                    }
                                }
                                arrayList.add(Integer.valueOf(lineCount));
                                fK = f3;
                                typefaceA = typeface;
                                it6 = it;
                                gridDishFirstSection4 = gridDishFirstSection4;
                                fS = f2;
                            }
                        } else {
                            iFeatureFlags3 = iFeatureFlags3;
                            w0Var2 = w0Var2;
                            gridDishFirstSection = gridDishFirstSection4;
                            r0 = EmptyList.f87280a;
                        }
                        widgetType = gridDishFirstSection.getWidgetType();
                        widgetType.getClass();
                        r0.getClass();
                        if (widgetType == WidgetType.WIDGET_TYPE_DISH_FIRST || ((Collection) r0).isEmpty()) {
                            z2 = false;
                        } else {
                            Iterable iterable = (Iterable) r0;
                            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                Iterator it7 = iterable.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        if (((Number) it7.next()).intValue() != 1) {
                                            z2 = false;
                                        }
                                    }
                                }
                            }
                            z2 = true;
                        }
                        showMetaInfo = gridDishFirstSection.getShowMetaInfo();
                        int iN4 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_17dp);
                        if (z2) {
                            i3 = 1;
                        } else {
                            i3 = i2;
                        }
                        int i11 = iN4 * i3;
                        if (showMetaInfo) {
                            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                        } else {
                            iN = 0;
                        }
                        int i12 = i11 + iN;
                        bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                        fN = bVar.N(i12);
                        if (aVarN1 instanceof i2) {
                            i2Var = (i2) aVarN1;
                        } else {
                            i2Var = null;
                        }
                        if (i2Var != null) {
                            f14 = i2Var.b;
                            fValueOf3 = Float.valueOf(f14);
                            if (f14 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                fValueOf3 = null;
                            }
                            if (fValueOf3 != null) {
                                fFloatValue = fValueOf3.floatValue();
                            } else {
                                fFloatValue = 1.0f;
                            }
                        } else {
                            fFloatValue = 1.0f;
                        }
                        f4 = fFloatValue;
                        if (z31) {
                            numF = f(e2Var5, gridLayout2);
                            if (numF != null) {
                                int iIntValue3 = (int) (numF.intValue() * f4);
                                iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_17dp);
                                iN3 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                                z23 = z2;
                                Context context = bVar.f31949a;
                                int iQ = com.google.android.play.core.appupdate.b.Q(137.0f, context) + iIntValue3;
                                if (!z23) {
                                    iN2 = 0;
                                }
                                int i13 = iQ - iN2;
                                if (gridDishFirstSection.getShowMetaInfo()) {
                                    i10 = 0;
                                } else {
                                    i10 = iN3;
                                }
                                int i14 = i13 - i10;
                                int iQ2 = com.google.android.play.core.appupdate.b.Q(14.0f, context);
                                int iQ3 = com.google.android.play.core.appupdate.b.Q(16.0f, context);
                                boolean showMetaInfo2 = gridDishFirstSection.getShowMetaInfo();
                                sVar3 = new androidx.recyclerview.widget.s();
                                sVar3.f11545a = i14;
                                sVar3.b = iQ2;
                                sVar3.f11546c = iQ3;
                                sVar3.f11547d = iN3;
                                sVar3.f11548e = showMetaInfo2;
                            } else {
                                sVar3 = null;
                            }
                            sVar = sVar3;
                        } else {
                            bVar = bVar;
                            sVar = null;
                        }
                        if (sVar != null) {
                            List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items5 = gridDishFirstSection.getItems();
                            arrayList3 = new ArrayList();
                            for (Object obj : items5) {
                                aVar9 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj;
                                if (!in.swiggy.android.dish.dishviewmodels.h0.c0(aVar9.getMenuItem().getMenuItem(), aVar9.getMenuItem().getRestaurant())) {
                                    arrayList3.add(obj);
                                }
                            }
                            it4 = arrayList3.iterator();
                            if (it4.hasNext()) {
                                numValueOf = Integer.valueOf(d((in.swiggy.android.tejas.commons.feature.dishfirst.a) it4.next(), sVar));
                                while (it4.hasNext()) {
                                    numValueOf2 = Integer.valueOf(d((in.swiggy.android.tejas.commons.feature.dishfirst.a) it4.next(), sVar));
                                    if (numValueOf.compareTo(numValueOf2) < 0) {
                                        numValueOf = numValueOf2;
                                    }
                                }
                            } else {
                                numValueOf = null;
                            }
                            num = numValueOf;
                        } else {
                            num = null;
                        }
                        List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items6 = gridDishFirstSection.getItems();
                        arrayList2 = new ArrayList(kotlin.collections.b0.q(items6, 10));
                        i4 = 0;
                        for (Object obj2 : items6) {
                            i5 = i4 + 1;
                            if (i4 >= 0) {
                                kotlin.collections.a0.p();
                                throw null;
                            }
                            aVar2 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj2;
                            str = aVar2.getMenuItem().getRestaurant().mId;
                            if (str == null) {
                                str = "";
                            }
                            cartService = this.f72028c.getCartService(new CartServiceProviderContext(str, null, i2, null));
                            gridPosition = aVar2.getGridPosition();
                            if (gridPosition != null) {
                                iIntValue = gridPosition.intValue();
                            } else {
                                iIntValue = i4;
                            }
                            aVar3 = aVarN1;
                            gridEntity = gridEntity2;
                            z3 = z27;
                            gridDishFirstSection2 = gridDishFirstSection;
                            w0Var = w0Var2;
                            int i15 = i4;
                            t0Var = new t0(mVar, aVar2, gridDishFirstSection2, i15, gridLayout2);
                            str2 = aVar2.getMenuItem().getMenuItem().mId;
                            if (str2 == null) {
                                str3 = "";
                            } else {
                                str3 = str2;
                            }
                            String id = gridEntity.getData().getId();
                            String menuCategoryIdentifier2 = gridDishFirstSection2.getMenuCategoryIdentifier();
                            i6 = hVar.f69877a;
                            columns = gridLayout.getColumns();
                            sVar2 = sVar;
                            if (columns < 1) {
                                i7 = 1;
                            } else {
                                i7 = columns;
                            }
                            if (!Intrinsics.e(gridDishFirstSection2.getDishCollectionType(), DishCollectionType.DISH_COLLECTION_TYPE_REORDER.INSTANCE) || Intrinsics.e(gridDishFirstSection2.getDishCollectionType(), DishCollectionType.DISH_COLLECTION_TYPE_TOPPICKS.INSTANCE)) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            uVar = new in.swiggy.android.widget.dish.compose.kit.u(str3, id, menuCategoryIdentifier2, i6, i15, i7, z4, aVar2.getMenuItem().getMenuItem().mName);
                            map = mVar.f69927c;
                            menuCategoryIdentifier = gridDishFirstSection2.getMenuCategoryIdentifier();
                            if (menuCategoryIdentifier == null) {
                                header = gridEntity.getData().getHeader();
                                if (header != null) {
                                    menuCategoryIdentifier = header.getTitle();
                                } else {
                                    menuCategoryIdentifier = null;
                                }
                            }
                            ListingMenuItem menuItem2 = aVar2.getMenuItem();
                            menuItem = menuItem2.getMenuItem();
                            restaurant = menuItem2.getRestaurant();
                            ArrayList arrayList4 = arrayList2;
                            aVar4 = e2Var5;
                            str4 = menuCategoryIdentifier;
                            if (w0Var != null) {
                                str13 = w0Var.b;
                                WidgetType widgetType9 = gridDishFirstSection2.getWidgetType();
                                gridDishFirstSection3 = gridDishFirstSection2;
                                String collectionId = gridDishFirstSection3.getCollectionId();
                                str18.getClass();
                                widgetType9.getClass();
                                map.getClass();
                                collectionId.getClass();
                                Restaurant restaurant2 = aVar2.getMenuItem().getRestaurant();
                                MenuItem menuItem3 = aVar2.getMenuItem().getMenuItem();
                                linkedHashMap = new LinkedHashMap(map);
                                i9 = u.f72039a[widgetType9.ordinal()];
                                if (i9 != 1) {
                                    linkedHashMap.put("item_card_type", "small");
                                } else if (i9 == 2) {
                                    linkedHashMap.put("item_card_type", "large");
                                }
                                if (str13 == null) {
                                    str14 = "";
                                } else {
                                    str14 = str13;
                                }
                                linkedHashMap.put("tabId", str14);
                                linkedHashMap.put("collid", collectionId);
                                str15 = w0Var.f69981c;
                                if (str15 == null) {
                                    str15 = "";
                                }
                                linkedHashMap.put("tabName", str15);
                                coil3.svg.internal.a.g(restaurant2, linkedHashMap);
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                Map mapG = p0.g(new Pair("property_type", defpackage.w.m(w0Var.f69980a, "-->", str13)), new Pair("collection_id", collectionId), new Pair("journey_type", "DISH_FIRST"));
                                kotlinx.serialization.json.r rVar3 = in.swiggy.android.commons.utils.t.f32023a;
                                com.google.android.gms.common.api.internal.e0 e0Var2 = rVar3.b;
                                kotlin.reflect.m mVar2 = KTypeProjection.f87500c;
                                kotlin.jvm.internal.a0 a0VarC = kotlin.jvm.internal.q.c(String.class);
                                mVar2.getClass();
                                analyticsData = new AnalyticsData(str18, CollectionsKt.b0(kotlin.collections.a0.j(restaurant2.mId, menuItem3.mId), "~", null, null, null, 62), rVar3.d(okio.b0.f(e0Var2, kotlin.jvm.internal.q.e(Map.class, kotlin.reflect.m.a(a0VarC), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(String.class)))), mapG), "impression-stacked-widgets-item", "click-stacked-widgets-item", Integer.valueOf(iIntValue), "stacked_widgets", linkedHashMap);
                            } else {
                                gridDishFirstSection3 = gridDishFirstSection2;
                                linkedHashMapS = p0.s(map);
                                switch (s.f72026a[gridDishFirstSection3.getWidgetType().ordinal()]) {
                                    case 1:
                                    case 2:
                                        linkedHashMapS.put("item_card_type", "large");
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                        linkedHashMapS.put("item_card_type", "small");
                                        break;
                                }
                                str5 = restaurant.mId;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                linkedHashMapS.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str5);
                                if (str4 == null) {
                                    str6 = "";
                                } else {
                                    str6 = str4;
                                }
                                linkedHashMapS.put("section", str6);
                                if (gridDishFirstSection3.getWidgetType() != WidgetType.WIDGET_TYPE_DISH_FIRST || gridDishFirstSection3.getWidgetType() == WidgetType.WIDGET_TYPE_DIGITAL_MENU || gridDishFirstSection3.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT || gridDishFirstSection3.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_V2 || gridDishFirstSection3.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED) {
                                    coil3.svg.internal.a.g(restaurant, linkedHashMapS);
                                } else {
                                    WidgetType widgetType10 = gridDishFirstSection3.getWidgetType();
                                    widgetType10.getClass();
                                    if (widgetType10 == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING || widgetType10 == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD || gridDishFirstSection3.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2 || gridDishFirstSection3.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2) {
                                        coil3.svg.internal.a.g(restaurant, linkedHashMapS);
                                    }
                                }
                                menuItemOfferCategory = menuItem.offerCategory;
                                if (menuItemOfferCategory != null) {
                                    strName = menuItemOfferCategory.name();
                                } else {
                                    strName = null;
                                }
                                if (strName != null && !StringsKt.T(strName) && !"INVALID".equalsIgnoreCase(strName)) {
                                    String lowerCase = strName.toLowerCase(Locale.ROOT);
                                    lowerCase.getClass();
                                    linkedHashMapS.put(PaymentConstants.OFFER_APPLIED, lowerCase);
                                    linkedHashMapS.put("shown_price", String.valueOf(menuItem.mFinalPrice));
                                    linkedHashMapS.put("actual_price", String.valueOf(menuItem.mPrice));
                                }
                                priceComparisonComms = menuItem.priceComparisonComms;
                                if (priceComparisonComms != null) {
                                    data = priceComparisonComms.getData();
                                } else {
                                    data = null;
                                }
                                if (data == null) {
                                    data = EmptyList.f87280a;
                                }
                                if (!data.isEmpty()) {
                                    jSONObjectJ0 = in.swiggy.android.foodcartcommons.services.c.j0((PriceComparisonCommsItem) CollectionsKt.U(data));
                                    priceComparisonCommsItem = (PriceComparisonCommsItem) CollectionsKt.W(1, data);
                                    if (priceComparisonCommsItem != null) {
                                        jSONObjectJ1 = in.swiggy.android.foodcartcommons.services.c.j0(priceComparisonCommsItem);
                                    } else {
                                        jSONObjectJ1 = jSONObjectJ0;
                                    }
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("default_state", jSONObjectJ0);
                                    jSONObject.put("flipped_state", jSONObjectJ1);
                                    String string = JSONObjectInstrumentation.toString(jSONObject);
                                    string.getClass();
                                    linkedHashMapS.put("flip_text", string);
                                }
                                if (gridDishFirstSection3.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE || aVar2.getComboItems() == null) {
                                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar12 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                    LinkedHashMap linkedHashMapF = p0.f(new Pair("t", gridDishFirstSection3.getTheme()), new Pair("collid", gridDishFirstSection3.getCollectionId()), new Pair("Favorite", String.valueOf(restaurant.isFavourite)));
                                    aVar12.getClass();
                                    strB0 = CollectionsKt.b0(linkedHashMapF.entrySet(), "~", null, null, new in.swiggy.android.swiggylynx.plugin.cart.h(20), 30);
                                } else {
                                    strB0 = "";
                                }
                                if (aVar2.getComboItems() != null) {
                                    sb = new StringBuilder();
                                    str10 = aVar2.getMenuItem().getRestaurant().mId;
                                    if (str10 == null) {
                                        str10 = "";
                                    }
                                    sb.append(str10);
                                    comboItems = aVar2.getComboItems();
                                    if (comboItems == null) {
                                        comboItems = EmptyList.f87280a;
                                    }
                                    for (ListingMenuItem listingMenuItem : comboItems) {
                                        sb.append("~");
                                        str11 = listingMenuItem.getMenuItem().mId;
                                        if (str11 == null) {
                                            str11 = "";
                                        }
                                        sb.append(str11);
                                    }
                                    strB1 = sb.toString();
                                } else {
                                    str7 = aVar2.getMenuItem().getRestaurant().mId;
                                    if (str7 == null) {
                                        str7 = "";
                                    }
                                    str8 = aVar2.getMenuItem().getMenuItem().mId;
                                    if (str8 == null) {
                                        str8 = "";
                                    }
                                    strB1 = CollectionsKt.b0(kotlin.collections.a0.j(str7, str8), "~", null, null, null, 62);
                                }
                                String str21 = strB1;
                                widgetType2 = gridDishFirstSection3.getWidgetType();
                                widgetType2.getClass();
                                if (widgetType2 != WidgetType.WIDGET_TYPE_DISH_FIRST_TOING || widgetType2 == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD || gridDishFirstSection3.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2 || gridDishFirstSection3.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2) {
                                    str9 = "favorites_carousel";
                                } else {
                                    str9 = "dish_first";
                                }
                                analyticsData = new AnalyticsData(str18, str21, strB0, "impression-favorite-dish-item", "click-favorite-dish-item", Integer.valueOf(iIntValue), str9, linkedHashMapS);
                            }
                            str12 = str18;
                            if (z30 || !Intrinsics.e(str12, "DO-QR-Menu-Page") || (analytics = gridEntity.getData().getAnalytics()) == null) {
                                analyticsData2 = analyticsData;
                            } else {
                                analyticsData2 = analytics;
                            }
                            if (z31) {
                                z5 = false;
                            } else if (in.swiggy.android.dish.dishviewmodels.h0.c0(aVar2.getMenuItem().getMenuItem(), aVar2.getMenuItem().getRestaurant())) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z29 != 0) {
                                z6 = false;
                            } else if (in.swiggy.android.dish.dishviewmodels.h0.c0(aVar2.getMenuItem().getMenuItem(), aVar2.getMenuItem().getRestaurant())) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            zE = e(aVar2);
                            if (zE) {
                                List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list = aVar2.getMenuItem().getMenuItem().widgetBadges;
                                list.getClass();
                                z22 = hVar.f69879d;
                                themeCategories = mVar.f69929e;
                                businessLine = hVar.f69886k;
                                themeCategories.getClass();
                                businessLine.getClass();
                                if (themeCategories == ThemeCategories.THEME_GOURMET) {
                                    themeType5 = in.swiggy.android.dls.theme.ThemeType.GOURMET_DARK;
                                } else if (themeCategories == ThemeCategories.THEME_DINEOUT_DARK) {
                                    themeType5 = in.swiggy.android.dls.theme.ThemeType.DINEOUT_DARK;
                                } else {
                                    if (businessLine == BusinessLine.Dineout) {
                                        z7 = true;
                                        if (z22) {
                                            themeType3 = in.swiggy.android.dls.theme.ThemeType.DARK;
                                        } else {
                                            if (!z22) {
                                                androidx.work.impl.model.p.j();
                                                return null;
                                            }
                                            themeType3 = in.swiggy.android.dls.theme.ThemeType.LIGHT;
                                        }
                                        themeType4 = themeType3;
                                    } else if (z22) {
                                        themeType5 = in.swiggy.android.dls.theme.ThemeType.DINEOUT_DARK;
                                    } else {
                                        themeType5 = in.swiggy.android.dls.theme.ThemeType.DINEOUT_LIGHT;
                                    }
                                    AnalyticsData analyticsData5 = analyticsData2;
                                    analyticsData3 = analyticsData5;
                                    mapC = new d(list, themeType4, this.p, this.f72027a, analyticsData5).a();
                                }
                                themeType4 = themeType5;
                                z7 = true;
                                AnalyticsData analyticsData6 = analyticsData2;
                                analyticsData3 = analyticsData6;
                                mapC = new d(list, themeType4, this.p, this.f72027a, analyticsData6).a();
                            } else {
                                analyticsData3 = analyticsData2;
                                z7 = true;
                                mapC = p0.c();
                            }
                            map2 = mapC;
                            e0Var = new e0(analyticsData3, 2);
                            z8 = z5;
                            z9 = z6;
                            z10 = z7;
                            in.swiggy.android.commons.utils.contextservice.b bVar2 = bVar;
                            iFeatureFlags = iFeatureFlags3;
                            g1Var = new g1(aVar2, analyticsData3, cartService, this, 12);
                            analyticsData4 = analyticsData3;
                            int i16 = hVar.f69877a;
                            if (w0Var == null || z28) {
                                z11 = false;
                            } else {
                                z11 = z10;
                            }
                            if (z28 != 0) {
                                function0 = e0Var;
                            } else {
                                function0 = g1Var;
                            }
                            aVar5 = new a(aVar2, analyticsData4, i16, iIntValue, this.f72027a, cartService, z11, function0, g1Var, mVar.f69927c);
                            aVar6 = this.f72037l;
                            eVar = this.f72030e;
                            if (z28 != 0) {
                                Integer numValueOf3 = Integer.valueOf(i6);
                                if (z3) {
                                    f13 = 120.0f;
                                } else {
                                    f13 = 94.0f;
                                }
                                i8 = 2;
                                rVar = new p(aVar2, numValueOf3, new e2(f13), analyticsData4, this.f72027a, eVar, aVar5, z, aVar6, hVar.p, uVar, t0Var);
                                z13 = z;
                                f6 = f4;
                            } else {
                                z12 = z;
                                aVar7 = this.f72034i;
                                iVar = this.f72031f;
                                if (z29 != 0) {
                                    Integer numValueOf4 = Integer.valueOf(i6);
                                    in.swiggy.android.dls.imageloading.a aVar13 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f72032g, false, null, null, false, false, 511), iVar.a(BucketKey$BucketKeyValue.AGGRESSIVE, Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder)));
                                    Function1 function1 = hVar.p;
                                    if (z9) {
                                        iFeatureFlags2 = iFeatureFlags;
                                    } else {
                                        iFeatureFlags2 = null;
                                    }
                                    z13 = z12;
                                    rVar = new w(aVar2, numValueOf4, aVar11, e2Var6, aVar13, analyticsData4, this.f72027a, eVar, aVar5, aVar6, function1, uVar, t0Var, iFeatureFlags2, ((in.swiggy.android.repositories.saveablecontexts.f) aVar7).Q().booleanValue());
                                    f6 = f4;
                                } else {
                                    aVar8 = this.f72035j;
                                    optional = this.q;
                                    if (z8) {
                                        Object objOrElse = optional.orElse(Boolean.FALSE);
                                        objOrElse.getClass();
                                        boolean zBooleanValue = ((Boolean) objOrElse).booleanValue();
                                        z13 = z12;
                                        in.swiggy.android.dls.imageloading.a aVar14 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f72032g, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2));
                                        gridDishFirstSection3.getShowMetaInfo();
                                        f6 = f4;
                                        rVar = new j0(aVar2, zBooleanValue, aVar, analyticsData4, this.f72027a, eVar, aVar14, this.f72029d, aVar5, ((in.swiggy.android.repositories.saveablecontexts.f) aVar7).Q().booleanValue(), map2, hVar.f69877a, hVar.p, uVar, this.f72036k, aVar8, fN, t0Var);
                                    } else {
                                        z13 = z12;
                                        if (z31) {
                                            Object objOrElse2 = optional.orElse(Boolean.FALSE);
                                            objOrElse2.getClass();
                                            boolean zBooleanValue2 = ((Boolean) objOrElse2).booleanValue();
                                            if (sVar2 != null || num == null) {
                                                e2Var3 = l2.b;
                                            } else {
                                                e2Var3 = new e2(bVar2.N(e(aVar2) ? num.intValue() : d(aVar2, sVar2)));
                                            }
                                            in.swiggy.android.widget.griddishfirst.view.di.a aVar15 = e2Var3;
                                            in.swiggy.android.dls.imageloading.a aVar16 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f72032g, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2));
                                            boolean showMetaInfo3 = gridDishFirstSection3.getShowMetaInfo();
                                            Function1 function2 = hVar.p;
                                            float f15 = fN;
                                            String strC = c();
                                            if (Intrinsics.e(str12, "menu")) {
                                                com.payu.otpparser.d.d0(iFeatureFlags);
                                            }
                                            float f16 = f4;
                                            in.swiggy.android.widget.griddishfirst.view.di.a aVar17 = aVar;
                                            h hVar2 = new h(aVar2, Integer.valueOf(i6), zBooleanValue2, aVar17, aVar15, analyticsData4, this.f72027a, f16, aVar16, aVar5, eVar, showMetaInfo3, function2, uVar, aVar8, this.f72036k, strC, f15, t0Var, map2, zE);
                                            aVar = aVar17;
                                            fN = f15;
                                            rVar = hVar2;
                                            f6 = f16;
                                        } else {
                                            f5 = f4;
                                            if (z25) {
                                                int i17 = hVar.f69877a;
                                                Object objOrElse3 = optional.orElse(Boolean.FALSE);
                                                objOrElse3.getClass();
                                                boolean zBooleanValue3 = ((Boolean) objOrElse3).booleanValue();
                                                float fG = g(aVar4, aVar3);
                                                shouldShowRating = gridDishFirstSection3.getDishFirstMetaInfo().getShouldShowRating();
                                                shouldShowRestaurantName = gridDishFirstSection3.getDishFirstMetaInfo().getShouldShowRestaurantName();
                                                boolean shouldShowSla = gridDishFirstSection3.getDishFirstMetaInfo().getShouldShowSla();
                                                items = gridDishFirstSection3.getItems();
                                                f6 = f5;
                                                if ((items instanceof Collection) || !items.isEmpty()) {
                                                    it2 = items.iterator();
                                                    while (true) {
                                                        if (!it2.hasNext()) {
                                                            z17 = false;
                                                        } else if (((in.swiggy.android.tejas.commons.feature.dishfirst.a) it2.next()).getMenuItem().getMenuItem().u()) {
                                                            z17 = z10;
                                                        }
                                                    }
                                                } else {
                                                    z17 = false;
                                                }
                                                items2 = gridDishFirstSection3.getItems();
                                                z18 = z17;
                                                if ((items2 instanceof Collection) || !items2.isEmpty()) {
                                                    it3 = items2.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            priceComparisonComms2 = ((in.swiggy.android.tejas.commons.feature.dishfirst.a) it3.next()).getMenuItem().getMenuItem().priceComparisonComms;
                                                            if (priceComparisonComms2 != null || (data2 = priceComparisonComms2.getData()) == null) {
                                                                z19 = z10;
                                                            } else {
                                                                z19 = z10;
                                                                if ((!data2.isEmpty()) == z19) {
                                                                    z20 = z19;
                                                                }
                                                            }
                                                            z10 = z19;
                                                            it3 = it3;
                                                        } else {
                                                            z20 = false;
                                                        }
                                                    }
                                                } else {
                                                    z20 = false;
                                                }
                                                if (shouldShowRating) {
                                                    f8 = 22.0f;
                                                } else {
                                                    f8 = 0.0f;
                                                }
                                                float f17 = f8 + 39.0f;
                                                if (shouldShowRestaurantName) {
                                                    f9 = 21.0f;
                                                } else {
                                                    f9 = 0.0f;
                                                }
                                                float f18 = f17 + f9;
                                                if (shouldShowRating && shouldShowSla) {
                                                    f10 = 20.0f;
                                                } else {
                                                    f10 = 0.0f;
                                                }
                                                float f19 = f18 + f10 + 8.0f;
                                                if (z18) {
                                                    f11 = 25.0f;
                                                } else {
                                                    f11 = 18.0f;
                                                }
                                                float f20 = f19 + f11 + 4.0f;
                                                if (z20) {
                                                    f12 = 24.0f;
                                                } else {
                                                    f12 = 0.0f;
                                                }
                                                float f21 = f20 + f12;
                                                in.swiggy.android.dls.imageloading.a aVar18 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f72032g, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2));
                                                widgetTheme2 = gridLayout.getWidgetTheme();
                                                if (widgetTheme2 != null || (defaultMode2 = widgetTheme2.getDefaultMode()) == null) {
                                                    themeType2 = null;
                                                } else {
                                                    themeType2 = defaultMode2.getThemeType();
                                                }
                                                if (themeType2 == ThemeType.THEME_TYPE_DARK) {
                                                    z21 = true;
                                                } else {
                                                    z21 = false;
                                                }
                                                a0Var = new h0(aVar2, Integer.valueOf(i17), zBooleanValue3, aVar4, fG, f21, aVar18, analyticsData4, this.f72027a, eVar, aVar5, this.f72029d, z21, gridDishFirstSection3.getTheme(), gridDishFirstSection3.getCollectionId(), hVar.p, this.f72036k, aVar8, uVar, c(), t0Var);
                                            } else {
                                                f6 = f5;
                                                if (z26) {
                                                    Object objOrElse4 = optional.orElse(Boolean.FALSE);
                                                    objOrElse4.getClass();
                                                    boolean zBooleanValue4 = ((Boolean) objOrElse4).booleanValue();
                                                    float fG2 = g(aVar4, aVar3);
                                                    if (aVar3 instanceof e2) {
                                                        e2Var2 = (e2) aVar3;
                                                    } else {
                                                        e2Var2 = null;
                                                    }
                                                    if (e2Var2 != null) {
                                                        fValueOf2 = Float.valueOf(e2Var2.b);
                                                    } else if (aVar3 == null) {
                                                        fValueOf2 = fValueOf4;
                                                    } else {
                                                        fValueOf2 = null;
                                                    }
                                                    in.swiggy.android.dls.imageloading.a aVar19 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f72032g, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2));
                                                    int i18 = in.swiggy.android.apputils.f0.a(iFeatureFlags).f30322a;
                                                    Function1 function3 = hVar.p;
                                                    String theme = gridDishFirstSection3.getTheme();
                                                    String collectionId2 = gridDishFirstSection3.getCollectionId();
                                                    String strC2 = c();
                                                    if (((in.swiggy.android.dependencyconfig.d) this.f72038m).a() == AppType.Toing) {
                                                        z16 = true;
                                                    } else {
                                                        z16 = false;
                                                    }
                                                    a0Var = new a0(aVar2, zBooleanValue4, aVar4, fG2, fValueOf2, aVar19, i18, analyticsData4, this.f72027a, aVar5, eVar, this.f72036k, aVar8, function3, uVar, theme, collectionId2, strC2, z16, hVar.f69877a, mVar.f69927c, t0Var);
                                                } else if (z24) {
                                                    Integer numValueOf5 = Integer.valueOf(hVar.f69877a);
                                                    Object objOrElse5 = optional.orElse(Boolean.FALSE);
                                                    objOrElse5.getClass();
                                                    boolean zBooleanValue5 = ((Boolean) objOrElse5).booleanValue();
                                                    WidgetType widgetType11 = gridDishFirstSection3.getWidgetType();
                                                    float fG3 = g(aVar4, aVar3);
                                                    if (aVar3 instanceof e2) {
                                                        e2Var = (e2) aVar3;
                                                    } else {
                                                        e2Var = null;
                                                    }
                                                    if (e2Var != null) {
                                                        fValueOf = Float.valueOf(e2Var.b);
                                                    } else if (aVar3 == null) {
                                                        fValueOf = fValueOf4;
                                                    } else {
                                                        fValueOf = null;
                                                    }
                                                    if (aVar3 == null) {
                                                        z14 = true;
                                                    } else {
                                                        z14 = false;
                                                    }
                                                    i8 = 2;
                                                    in.swiggy.android.dls.imageloading.a aVar20 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f72032g, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2));
                                                    widgetTheme = gridLayout.getWidgetTheme();
                                                    if (widgetTheme != null || (defaultMode = widgetTheme.getDefaultMode()) == null) {
                                                        themeType = null;
                                                    } else {
                                                        themeType = defaultMode.getThemeType();
                                                    }
                                                    if (themeType == ThemeType.THEME_TYPE_DARK) {
                                                        z15 = true;
                                                    } else {
                                                        z15 = false;
                                                    }
                                                    rVar = new d0(aVar2, numValueOf5, zBooleanValue5, widgetType11, aVar4, fG3, fValueOf, z14, aVar20, z15, gridDishFirstSection3.getDishFirstMetaInfo().getShouldShowRating(), gridDishFirstSection3.getDishFirstMetaInfo().getShouldShowRestaurantName(), gridDishFirstSection3.getDishFirstMetaInfo().getShouldShowSla(), analyticsData4, this.f72027a, aVar5, eVar, cartService, this.f72036k, aVar8, hVar.p, uVar, gridDishFirstSection3.getTheme(), gridDishFirstSection3.getCollectionId(), c());
                                                } else {
                                                    i8 = 2;
                                                    if (z30) {
                                                        d2.g(gridDishFirstSection3.getWidgetType(), "Unsupported dish-first Compose widget type: ");
                                                        return null;
                                                    }
                                                    Integer numValueOf6 = Integer.valueOf(hVar.f69877a);
                                                    e2 e2Var7 = new e2(332.0f);
                                                    if (aVar2.getHideRestaurantDetails()) {
                                                        f7 = 335.0f;
                                                    } else {
                                                        f7 = 385.0f;
                                                    }
                                                    rVar = new r(aVar2, numValueOf6, e2Var7, new e2(f7), aVar5, analyticsData4, this.f72027a, eVar, aVar6, hVar.p, uVar, t0Var);
                                                }
                                                arrayList4.add(rVar);
                                                e2Var5 = aVar4;
                                                str18 = str12;
                                                sVar = sVar2;
                                                arrayList2 = arrayList4;
                                                i2 = i8;
                                                aVarN1 = aVar3;
                                                bVar = bVar2;
                                                w0Var2 = w0Var;
                                                z = z13;
                                                f4 = f6;
                                                i4 = i5;
                                                z27 = z3;
                                                gridEntity2 = gridEntity;
                                                gridDishFirstSection = gridDishFirstSection3;
                                                fValueOf4 = fValueOf4;
                                                z28 = z28;
                                                z29 = z29;
                                                iFeatureFlags3 = iFeatureFlags;
                                                gridLayout2 = gridLayout;
                                            }
                                            rVar = a0Var;
                                        }
                                    }
                                }
                                i8 = 2;
                                arrayList4.add(rVar);
                                e2Var5 = aVar4;
                                str18 = str12;
                                sVar = sVar2;
                                arrayList2 = arrayList4;
                                i2 = i8;
                                aVarN1 = aVar3;
                                bVar = bVar2;
                                w0Var2 = w0Var;
                                z = z13;
                                f4 = f6;
                                i4 = i5;
                                z27 = z3;
                                gridEntity2 = gridEntity;
                                gridDishFirstSection = gridDishFirstSection3;
                                fValueOf4 = fValueOf4;
                                z28 = z28;
                                z29 = z29;
                                iFeatureFlags3 = iFeatureFlags;
                                gridLayout2 = gridLayout;
                            }
                            arrayList4.add(rVar);
                            e2Var5 = aVar4;
                            str18 = str12;
                            sVar = sVar2;
                            arrayList2 = arrayList4;
                            i2 = i8;
                            aVarN1 = aVar3;
                            bVar = bVar2;
                            w0Var2 = w0Var;
                            z = z13;
                            f4 = f6;
                            i4 = i5;
                            z27 = z3;
                            gridEntity2 = gridEntity;
                            gridDishFirstSection = gridDishFirstSection3;
                            fValueOf4 = fValueOf4;
                            z28 = z28;
                            z29 = z29;
                            iFeatureFlags3 = iFeatureFlags;
                            gridLayout2 = gridLayout;
                        }
                        return arrayList2;
                    }
                    arrayList = EmptyList.f87280a;
                    gridDishFirstSection = gridDishFirstSection4;
                    r0 = arrayList;
                    widgetType = gridDishFirstSection.getWidgetType();
                    widgetType.getClass();
                    r0.getClass();
                    if (widgetType == WidgetType.WIDGET_TYPE_DISH_FIRST) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    showMetaInfo = gridDishFirstSection.getShowMetaInfo();
                    int iN5 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_17dp);
                    if (z2) {
                        i3 = 1;
                    } else {
                        i3 = i2;
                    }
                    int i19 = iN5 * i3;
                    if (showMetaInfo) {
                        iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                    } else {
                        iN = 0;
                    }
                    int i110 = i19 + iN;
                    bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                    fN = bVar.N(i110);
                    if (aVarN1 instanceof i2) {
                        i2Var = (i2) aVarN1;
                    } else {
                        i2Var = null;
                    }
                    if (i2Var != null) {
                        f14 = i2Var.b;
                        fValueOf3 = Float.valueOf(f14);
                        if (f14 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            fValueOf3 = null;
                        }
                        if (fValueOf3 != null) {
                            fFloatValue = fValueOf3.floatValue();
                        } else {
                            fFloatValue = 1.0f;
                        }
                    } else {
                        fFloatValue = 1.0f;
                    }
                    f4 = fFloatValue;
                    if (z31) {
                        numF = f(e2Var5, gridLayout2);
                        if (numF != null) {
                            int iIntValue4 = (int) (numF.intValue() * f4);
                            iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_17dp);
                            iN3 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                            z23 = z2;
                            Context context2 = bVar.f31949a;
                            int iQ4 = com.google.android.play.core.appupdate.b.Q(137.0f, context2) + iIntValue4;
                            if (!z23) {
                                iN2 = 0;
                            }
                            int i111 = iQ4 - iN2;
                            if (gridDishFirstSection.getShowMetaInfo()) {
                                i10 = 0;
                            } else {
                                i10 = iN3;
                            }
                            int i112 = i111 - i10;
                            int iQ5 = com.google.android.play.core.appupdate.b.Q(14.0f, context2);
                            int iQ6 = com.google.android.play.core.appupdate.b.Q(16.0f, context2);
                            boolean showMetaInfo4 = gridDishFirstSection.getShowMetaInfo();
                            sVar3 = new androidx.recyclerview.widget.s();
                            sVar3.f11545a = i112;
                            sVar3.b = iQ5;
                            sVar3.f11546c = iQ6;
                            sVar3.f11547d = iN3;
                            sVar3.f11548e = showMetaInfo4;
                        } else {
                            sVar3 = null;
                        }
                        sVar = sVar3;
                    } else {
                        bVar = bVar;
                        sVar = null;
                    }
                    if (sVar != null) {
                        List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items7 = gridDishFirstSection.getItems();
                        arrayList3 = new ArrayList();
                        while (r1.hasNext()) {
                            aVar9 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj;
                            if (!in.swiggy.android.dish.dishviewmodels.h0.c0(aVar9.getMenuItem().getMenuItem(), aVar9.getMenuItem().getRestaurant())) {
                                arrayList3.add(obj);
                            }
                        }
                        it4 = arrayList3.iterator();
                        if (it4.hasNext()) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(d((in.swiggy.android.tejas.commons.feature.dishfirst.a) it4.next(), sVar));
                            while (it4.hasNext()) {
                                numValueOf2 = Integer.valueOf(d((in.swiggy.android.tejas.commons.feature.dishfirst.a) it4.next(), sVar));
                                if (numValueOf.compareTo(numValueOf2) < 0) {
                                    numValueOf = numValueOf2;
                                }
                            }
                        }
                        num = numValueOf;
                    } else {
                        num = null;
                    }
                    List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items8 = gridDishFirstSection.getItems();
                    arrayList2 = new ArrayList(kotlin.collections.b0.q(items8, 10));
                    i4 = 0;
                    while (r90.hasNext()) {
                        i5 = i4 + 1;
                        if (i4 >= 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        aVar2 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj2;
                        str = aVar2.getMenuItem().getRestaurant().mId;
                        if (str == null) {
                            str = "";
                        }
                        cartService = this.f72028c.getCartService(new CartServiceProviderContext(str, null, i2, null));
                        gridPosition = aVar2.getGridPosition();
                        if (gridPosition != null) {
                            iIntValue = gridPosition.intValue();
                        } else {
                            iIntValue = i4;
                        }
                        aVar3 = aVarN1;
                        gridEntity = gridEntity2;
                        z3 = z27;
                        gridDishFirstSection2 = gridDishFirstSection;
                        w0Var = w0Var2;
                        int i113 = i4;
                        t0Var = new t0(mVar, aVar2, gridDishFirstSection2, i113, gridLayout2);
                        str2 = aVar2.getMenuItem().getMenuItem().mId;
                        if (str2 == null) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                        String id2 = gridEntity.getData().getId();
                        String menuCategoryIdentifier3 = gridDishFirstSection2.getMenuCategoryIdentifier();
                        i6 = hVar.f69877a;
                        columns = gridLayout.getColumns();
                        sVar2 = sVar;
                        if (columns < 1) {
                            i7 = 1;
                        } else {
                            i7 = columns;
                        }
                        if (Intrinsics.e(gridDishFirstSection2.getDishCollectionType(), DishCollectionType.DISH_COLLECTION_TYPE_REORDER.INSTANCE)) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        uVar = new in.swiggy.android.widget.dish.compose.kit.u(str3, id2, menuCategoryIdentifier3, i6, i113, i7, z4, aVar2.getMenuItem().getMenuItem().mName);
                        map = mVar.f69927c;
                        menuCategoryIdentifier = gridDishFirstSection2.getMenuCategoryIdentifier();
                        if (menuCategoryIdentifier == null) {
                            header = gridEntity.getData().getHeader();
                            if (header != null) {
                                menuCategoryIdentifier = header.getTitle();
                            } else {
                                menuCategoryIdentifier = null;
                            }
                        }
                        ListingMenuItem menuItem4 = aVar2.getMenuItem();
                        menuItem = menuItem4.getMenuItem();
                        restaurant = menuItem4.getRestaurant();
                        ArrayList arrayList5 = arrayList2;
                        aVar4 = e2Var5;
                        str4 = menuCategoryIdentifier;
                        if (w0Var != null) {
                            str13 = w0Var.b;
                            WidgetType widgetType12 = gridDishFirstSection2.getWidgetType();
                            gridDishFirstSection3 = gridDishFirstSection2;
                            String collectionId3 = gridDishFirstSection3.getCollectionId();
                            str18.getClass();
                            widgetType12.getClass();
                            map.getClass();
                            collectionId3.getClass();
                            Restaurant restaurant3 = aVar2.getMenuItem().getRestaurant();
                            MenuItem menuItem5 = aVar2.getMenuItem().getMenuItem();
                            linkedHashMap = new LinkedHashMap(map);
                            i9 = u.f72039a[widgetType12.ordinal()];
                            if (i9 != 1) {
                                linkedHashMap.put("item_card_type", "small");
                            } else if (i9 == 2) {
                                linkedHashMap.put("item_card_type", "large");
                            }
                            if (str13 == null) {
                                str14 = "";
                            } else {
                                str14 = str13;
                            }
                            linkedHashMap.put("tabId", str14);
                            linkedHashMap.put("collid", collectionId3);
                            str15 = w0Var.f69981c;
                            if (str15 == null) {
                                str15 = "";
                            }
                            linkedHashMap.put("tabName", str15);
                            coil3.svg.internal.a.g(restaurant3, linkedHashMap);
                            kotlinx.serialization.json.r rVar4 = in.swiggy.android.commons.utils.t.f32023a;
                            Map mapG2 = p0.g(new Pair("property_type", defpackage.w.m(w0Var.f69980a, "-->", str13)), new Pair("collection_id", collectionId3), new Pair("journey_type", "DISH_FIRST"));
                            kotlinx.serialization.json.r rVar5 = in.swiggy.android.commons.utils.t.f32023a;
                            com.google.android.gms.common.api.internal.e0 e0Var3 = rVar5.b;
                            kotlin.reflect.m mVar3 = KTypeProjection.f87500c;
                            kotlin.jvm.internal.a0 a0VarC2 = kotlin.jvm.internal.q.c(String.class);
                            mVar3.getClass();
                            analyticsData = new AnalyticsData(str18, CollectionsKt.b0(kotlin.collections.a0.j(restaurant3.mId, menuItem5.mId), "~", null, null, null, 62), rVar5.d(okio.b0.f(e0Var3, kotlin.jvm.internal.q.e(Map.class, kotlin.reflect.m.a(a0VarC2), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(String.class)))), mapG2), "impression-stacked-widgets-item", "click-stacked-widgets-item", Integer.valueOf(iIntValue), "stacked_widgets", linkedHashMap);
                        } else {
                            gridDishFirstSection3 = gridDishFirstSection2;
                            linkedHashMapS = p0.s(map);
                            switch (s.f72026a[gridDishFirstSection3.getWidgetType().ordinal()]) {
                                case 1:
                                case 2:
                                    linkedHashMapS.put("item_card_type", "large");
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                    linkedHashMapS.put("item_card_type", "small");
                                    break;
                            }
                            str5 = restaurant.mId;
                            if (str5 == null) {
                                str5 = "";
                            }
                            linkedHashMapS.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str5);
                            if (str4 == null) {
                                str6 = "";
                            } else {
                                str6 = str4;
                            }
                            linkedHashMapS.put("section", str6);
                            if (gridDishFirstSection3.getWidgetType() != WidgetType.WIDGET_TYPE_DISH_FIRST) {
                                coil3.svg.internal.a.g(restaurant, linkedHashMapS);
                            } else {
                                coil3.svg.internal.a.g(restaurant, linkedHashMapS);
                            }
                            menuItemOfferCategory = menuItem.offerCategory;
                            if (menuItemOfferCategory != null) {
                                strName = menuItemOfferCategory.name();
                            } else {
                                strName = null;
                            }
                            if (strName != null) {
                                String lowerCase2 = strName.toLowerCase(Locale.ROOT);
                                lowerCase2.getClass();
                                linkedHashMapS.put(PaymentConstants.OFFER_APPLIED, lowerCase2);
                                linkedHashMapS.put("shown_price", String.valueOf(menuItem.mFinalPrice));
                                linkedHashMapS.put("actual_price", String.valueOf(menuItem.mPrice));
                            }
                            priceComparisonComms = menuItem.priceComparisonComms;
                            if (priceComparisonComms != null) {
                                data = priceComparisonComms.getData();
                            } else {
                                data = null;
                            }
                            if (data == null) {
                                data = EmptyList.f87280a;
                            }
                            if (!data.isEmpty()) {
                                jSONObjectJ0 = in.swiggy.android.foodcartcommons.services.c.j0((PriceComparisonCommsItem) CollectionsKt.U(data));
                                priceComparisonCommsItem = (PriceComparisonCommsItem) CollectionsKt.W(1, data);
                                if (priceComparisonCommsItem != null) {
                                    jSONObjectJ1 = in.swiggy.android.foodcartcommons.services.c.j0(priceComparisonCommsItem);
                                } else {
                                    jSONObjectJ1 = jSONObjectJ0;
                                }
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("default_state", jSONObjectJ0);
                                jSONObject2.put("flipped_state", jSONObjectJ1);
                                String string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                string2.getClass();
                                linkedHashMapS.put("flip_text", string2);
                            }
                            if (gridDishFirstSection3.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE) {
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar110 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                LinkedHashMap linkedHashMapF2 = p0.f(new Pair("t", gridDishFirstSection3.getTheme()), new Pair("collid", gridDishFirstSection3.getCollectionId()), new Pair("Favorite", String.valueOf(restaurant.isFavourite)));
                                aVar110.getClass();
                                strB0 = CollectionsKt.b0(linkedHashMapF2.entrySet(), "~", null, null, new in.swiggy.android.swiggylynx.plugin.cart.h(20), 30);
                            } else {
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar111 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                LinkedHashMap linkedHashMapF3 = p0.f(new Pair("t", gridDishFirstSection3.getTheme()), new Pair("collid", gridDishFirstSection3.getCollectionId()), new Pair("Favorite", String.valueOf(restaurant.isFavourite)));
                                aVar111.getClass();
                                strB0 = CollectionsKt.b0(linkedHashMapF3.entrySet(), "~", null, null, new in.swiggy.android.swiggylynx.plugin.cart.h(20), 30);
                            }
                            if (aVar2.getComboItems() != null) {
                                sb = new StringBuilder();
                                str10 = aVar2.getMenuItem().getRestaurant().mId;
                                if (str10 == null) {
                                    str10 = "";
                                }
                                sb.append(str10);
                                comboItems = aVar2.getComboItems();
                                if (comboItems == null) {
                                    comboItems = EmptyList.f87280a;
                                }
                                while (r2.hasNext()) {
                                    sb.append("~");
                                    str11 = listingMenuItem.getMenuItem().mId;
                                    if (str11 == null) {
                                        str11 = "";
                                    }
                                    sb.append(str11);
                                }
                                strB1 = sb.toString();
                            } else {
                                str7 = aVar2.getMenuItem().getRestaurant().mId;
                                if (str7 == null) {
                                    str7 = "";
                                }
                                str8 = aVar2.getMenuItem().getMenuItem().mId;
                                if (str8 == null) {
                                    str8 = "";
                                }
                                strB1 = CollectionsKt.b0(kotlin.collections.a0.j(str7, str8), "~", null, null, null, 62);
                            }
                            String str22 = strB1;
                            widgetType2 = gridDishFirstSection3.getWidgetType();
                            widgetType2.getClass();
                            if (widgetType2 != WidgetType.WIDGET_TYPE_DISH_FIRST_TOING) {
                                str9 = "favorites_carousel";
                            } else {
                                str9 = "favorites_carousel";
                            }
                            analyticsData = new AnalyticsData(str18, str22, strB0, "impression-favorite-dish-item", "click-favorite-dish-item", Integer.valueOf(iIntValue), str9, linkedHashMapS);
                        }
                        str12 = str18;
                        if (z30) {
                            analyticsData2 = analyticsData;
                        } else {
                            analyticsData2 = analyticsData;
                        }
                        if (z31) {
                            z5 = false;
                        } else if (in.swiggy.android.dish.dishviewmodels.h0.c0(aVar2.getMenuItem().getMenuItem(), aVar2.getMenuItem().getRestaurant())) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z29 != 0) {
                            z6 = false;
                        } else if (in.swiggy.android.dish.dishviewmodels.h0.c0(aVar2.getMenuItem().getMenuItem(), aVar2.getMenuItem().getRestaurant())) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        zE = e(aVar2);
                        if (zE) {
                            List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list2 = aVar2.getMenuItem().getMenuItem().widgetBadges;
                            list2.getClass();
                            z22 = hVar.f69879d;
                            themeCategories = mVar.f69929e;
                            businessLine = hVar.f69886k;
                            themeCategories.getClass();
                            businessLine.getClass();
                            if (themeCategories == ThemeCategories.THEME_GOURMET) {
                                themeType5 = in.swiggy.android.dls.theme.ThemeType.GOURMET_DARK;
                            } else if (themeCategories == ThemeCategories.THEME_DINEOUT_DARK) {
                                themeType5 = in.swiggy.android.dls.theme.ThemeType.DINEOUT_DARK;
                            } else {
                                if (businessLine == BusinessLine.Dineout) {
                                    z7 = true;
                                    if (z22) {
                                        themeType3 = in.swiggy.android.dls.theme.ThemeType.DARK;
                                    } else {
                                        if (!z22) {
                                            androidx.work.impl.model.p.j();
                                            return null;
                                        }
                                        themeType3 = in.swiggy.android.dls.theme.ThemeType.LIGHT;
                                    }
                                    themeType4 = themeType3;
                                } else if (z22) {
                                    themeType5 = in.swiggy.android.dls.theme.ThemeType.DINEOUT_DARK;
                                } else {
                                    themeType5 = in.swiggy.android.dls.theme.ThemeType.DINEOUT_LIGHT;
                                }
                                AnalyticsData analyticsData7 = analyticsData2;
                                analyticsData3 = analyticsData7;
                                mapC = new d(list2, themeType4, this.p, this.f72027a, analyticsData7).a();
                            }
                            themeType4 = themeType5;
                            z7 = true;
                            AnalyticsData analyticsData8 = analyticsData2;
                            analyticsData3 = analyticsData8;
                            mapC = new d(list2, themeType4, this.p, this.f72027a, analyticsData8).a();
                        } else {
                            analyticsData3 = analyticsData2;
                            z7 = true;
                            mapC = p0.c();
                        }
                        map2 = mapC;
                        e0Var = new e0(analyticsData3, 2);
                        z8 = z5;
                        z9 = z6;
                        z10 = z7;
                        in.swiggy.android.commons.utils.contextservice.b bVar3 = bVar;
                        iFeatureFlags = iFeatureFlags3;
                        g1Var = new g1(aVar2, analyticsData3, cartService, this, 12);
                        analyticsData4 = analyticsData3;
                        int i114 = hVar.f69877a;
                        if (w0Var == null) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        if (z28 != 0) {
                            function0 = e0Var;
                        } else {
                            function0 = g1Var;
                        }
                        aVar5 = new a(aVar2, analyticsData4, i114, iIntValue, this.f72027a, cartService, z11, function0, g1Var, mVar.f69927c);
                        aVar6 = this.f72037l;
                        eVar = this.f72030e;
                        if (z28 != 0) {
                            Integer numValueOf7 = Integer.valueOf(i6);
                            if (z3) {
                                f13 = 120.0f;
                            } else {
                                f13 = 94.0f;
                            }
                            i8 = 2;
                            rVar = new p(aVar2, numValueOf7, new e2(f13), analyticsData4, this.f72027a, eVar, aVar5, z, aVar6, hVar.p, uVar, t0Var);
                            z13 = z;
                            f6 = f4;
                        } else {
                            z12 = z;
                            aVar7 = this.f72034i;
                            iVar = this.f72031f;
                            if (z29 != 0) {
                                Integer numValueOf8 = Integer.valueOf(i6);
                                in.swiggy.android.dls.imageloading.a aVar112 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f72032g, false, null, null, false, false, 511), iVar.a(BucketKey$BucketKeyValue.AGGRESSIVE, Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder)));
                                Function1 function4 = hVar.p;
                                if (z9) {
                                    iFeatureFlags2 = iFeatureFlags;
                                } else {
                                    iFeatureFlags2 = null;
                                }
                                z13 = z12;
                                rVar = new w(aVar2, numValueOf8, aVar11, e2Var6, aVar112, analyticsData4, this.f72027a, eVar, aVar5, aVar6, function4, uVar, t0Var, iFeatureFlags2, ((in.swiggy.android.repositories.saveablecontexts.f) aVar7).Q().booleanValue());
                                f6 = f4;
                            } else {
                                aVar8 = this.f72035j;
                                optional = this.q;
                                if (z8) {
                                    Object objOrElse6 = optional.orElse(Boolean.FALSE);
                                    objOrElse6.getClass();
                                    boolean zBooleanValue6 = ((Boolean) objOrElse6).booleanValue();
                                    z13 = z12;
                                    in.swiggy.android.dls.imageloading.a aVar113 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f72032g, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2));
                                    gridDishFirstSection3.getShowMetaInfo();
                                    f6 = f4;
                                    rVar = new j0(aVar2, zBooleanValue6, aVar, analyticsData4, this.f72027a, eVar, aVar113, this.f72029d, aVar5, ((in.swiggy.android.repositories.saveablecontexts.f) aVar7).Q().booleanValue(), map2, hVar.f69877a, hVar.p, uVar, this.f72036k, aVar8, fN, t0Var);
                                } else {
                                    z13 = z12;
                                    if (z31) {
                                        Object objOrElse7 = optional.orElse(Boolean.FALSE);
                                        objOrElse7.getClass();
                                        boolean zBooleanValue7 = ((Boolean) objOrElse7).booleanValue();
                                        if (sVar2 != null) {
                                            e2Var3 = l2.b;
                                        } else {
                                            e2Var3 = l2.b;
                                        }
                                        in.swiggy.android.widget.griddishfirst.view.di.a aVar114 = e2Var3;
                                        in.swiggy.android.dls.imageloading.a aVar115 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f72032g, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2));
                                        boolean showMetaInfo5 = gridDishFirstSection3.getShowMetaInfo();
                                        Function1 function5 = hVar.p;
                                        float f110 = fN;
                                        String strC3 = c();
                                        if (Intrinsics.e(str12, "menu")) {
                                            com.payu.otpparser.d.d0(iFeatureFlags);
                                        }
                                        float f111 = f4;
                                        in.swiggy.android.widget.griddishfirst.view.di.a aVar116 = aVar;
                                        h hVar3 = new h(aVar2, Integer.valueOf(i6), zBooleanValue7, aVar116, aVar114, analyticsData4, this.f72027a, f111, aVar115, aVar5, eVar, showMetaInfo5, function5, uVar, aVar8, this.f72036k, strC3, f110, t0Var, map2, zE);
                                        aVar = aVar116;
                                        fN = f110;
                                        rVar = hVar3;
                                        f6 = f111;
                                    } else {
                                        f5 = f4;
                                        if (z25) {
                                            int i115 = hVar.f69877a;
                                            Object objOrElse8 = optional.orElse(Boolean.FALSE);
                                            objOrElse8.getClass();
                                            boolean zBooleanValue8 = ((Boolean) objOrElse8).booleanValue();
                                            float fG4 = g(aVar4, aVar3);
                                            shouldShowRating = gridDishFirstSection3.getDishFirstMetaInfo().getShouldShowRating();
                                            shouldShowRestaurantName = gridDishFirstSection3.getDishFirstMetaInfo().getShouldShowRestaurantName();
                                            boolean shouldShowSla2 = gridDishFirstSection3.getDishFirstMetaInfo().getShouldShowSla();
                                            items = gridDishFirstSection3.getItems();
                                            f6 = f5;
                                            if (items instanceof Collection) {
                                                it2 = items.iterator();
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        z17 = false;
                                                    } else if (((in.swiggy.android.tejas.commons.feature.dishfirst.a) it2.next()).getMenuItem().getMenuItem().u()) {
                                                        z17 = z10;
                                                    }
                                                }
                                            } else {
                                                it2 = items.iterator();
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        z17 = false;
                                                    } else if (((in.swiggy.android.tejas.commons.feature.dishfirst.a) it2.next()).getMenuItem().getMenuItem().u()) {
                                                        z17 = z10;
                                                    }
                                                }
                                            }
                                            items2 = gridDishFirstSection3.getItems();
                                            z18 = z17;
                                            if (items2 instanceof Collection) {
                                                it3 = items2.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        priceComparisonComms2 = ((in.swiggy.android.tejas.commons.feature.dishfirst.a) it3.next()).getMenuItem().getMenuItem().priceComparisonComms;
                                                        if (priceComparisonComms2 != null) {
                                                            z19 = z10;
                                                        } else {
                                                            z19 = z10;
                                                        }
                                                        z10 = z19;
                                                        it3 = it3;
                                                    } else {
                                                        z20 = false;
                                                    }
                                                }
                                            } else {
                                                it3 = items2.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        priceComparisonComms2 = ((in.swiggy.android.tejas.commons.feature.dishfirst.a) it3.next()).getMenuItem().getMenuItem().priceComparisonComms;
                                                        if (priceComparisonComms2 != null) {
                                                            z19 = z10;
                                                        } else {
                                                            z19 = z10;
                                                        }
                                                        z10 = z19;
                                                        it3 = it3;
                                                    } else {
                                                        z20 = false;
                                                    }
                                                }
                                            }
                                            if (shouldShowRating) {
                                                f8 = 22.0f;
                                            } else {
                                                f8 = 0.0f;
                                            }
                                            float f112 = f8 + 39.0f;
                                            if (shouldShowRestaurantName) {
                                                f9 = 21.0f;
                                            } else {
                                                f9 = 0.0f;
                                            }
                                            float f113 = f112 + f9;
                                            if (shouldShowRating) {
                                                f10 = 0.0f;
                                            } else {
                                                f10 = 0.0f;
                                            }
                                            float f114 = f113 + f10 + 8.0f;
                                            if (z18) {
                                                f11 = 25.0f;
                                            } else {
                                                f11 = 18.0f;
                                            }
                                            float f22 = f114 + f11 + 4.0f;
                                            if (z20) {
                                                f12 = 24.0f;
                                            } else {
                                                f12 = 0.0f;
                                            }
                                            float f23 = f22 + f12;
                                            in.swiggy.android.dls.imageloading.a aVar117 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f72032g, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2));
                                            widgetTheme2 = gridLayout.getWidgetTheme();
                                            if (widgetTheme2 != null) {
                                                themeType2 = null;
                                            } else {
                                                themeType2 = null;
                                            }
                                            if (themeType2 == ThemeType.THEME_TYPE_DARK) {
                                                z21 = true;
                                            } else {
                                                z21 = false;
                                            }
                                            a0Var = new h0(aVar2, Integer.valueOf(i115), zBooleanValue8, aVar4, fG4, f23, aVar117, analyticsData4, this.f72027a, eVar, aVar5, this.f72029d, z21, gridDishFirstSection3.getTheme(), gridDishFirstSection3.getCollectionId(), hVar.p, this.f72036k, aVar8, uVar, c(), t0Var);
                                        } else {
                                            f6 = f5;
                                            if (z26) {
                                                Object objOrElse9 = optional.orElse(Boolean.FALSE);
                                                objOrElse9.getClass();
                                                boolean zBooleanValue9 = ((Boolean) objOrElse9).booleanValue();
                                                float fG5 = g(aVar4, aVar3);
                                                if (aVar3 instanceof e2) {
                                                    e2Var2 = (e2) aVar3;
                                                } else {
                                                    e2Var2 = null;
                                                }
                                                if (e2Var2 != null) {
                                                    fValueOf2 = Float.valueOf(e2Var2.b);
                                                } else if (aVar3 == null) {
                                                    fValueOf2 = fValueOf4;
                                                } else {
                                                    fValueOf2 = null;
                                                }
                                                in.swiggy.android.dls.imageloading.a aVar118 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f72032g, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2));
                                                int i116 = in.swiggy.android.apputils.f0.a(iFeatureFlags).f30322a;
                                                Function1 function6 = hVar.p;
                                                String theme2 = gridDishFirstSection3.getTheme();
                                                String collectionId4 = gridDishFirstSection3.getCollectionId();
                                                String strC4 = c();
                                                if (((in.swiggy.android.dependencyconfig.d) this.f72038m).a() == AppType.Toing) {
                                                    z16 = true;
                                                } else {
                                                    z16 = false;
                                                }
                                                a0Var = new a0(aVar2, zBooleanValue9, aVar4, fG5, fValueOf2, aVar118, i116, analyticsData4, this.f72027a, aVar5, eVar, this.f72036k, aVar8, function6, uVar, theme2, collectionId4, strC4, z16, hVar.f69877a, mVar.f69927c, t0Var);
                                            } else if (z24) {
                                                Integer numValueOf9 = Integer.valueOf(hVar.f69877a);
                                                Object objOrElse10 = optional.orElse(Boolean.FALSE);
                                                objOrElse10.getClass();
                                                boolean zBooleanValue10 = ((Boolean) objOrElse10).booleanValue();
                                                WidgetType widgetType13 = gridDishFirstSection3.getWidgetType();
                                                float fG6 = g(aVar4, aVar3);
                                                if (aVar3 instanceof e2) {
                                                    e2Var = (e2) aVar3;
                                                } else {
                                                    e2Var = null;
                                                }
                                                if (e2Var != null) {
                                                    fValueOf = Float.valueOf(e2Var.b);
                                                } else if (aVar3 == null) {
                                                    fValueOf = fValueOf4;
                                                } else {
                                                    fValueOf = null;
                                                }
                                                if (aVar3 == null) {
                                                    z14 = true;
                                                } else {
                                                    z14 = false;
                                                }
                                                i8 = 2;
                                                in.swiggy.android.dls.imageloading.a aVar21 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f72032g, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2));
                                                widgetTheme = gridLayout.getWidgetTheme();
                                                if (widgetTheme != null) {
                                                    themeType = null;
                                                } else {
                                                    themeType = null;
                                                }
                                                if (themeType == ThemeType.THEME_TYPE_DARK) {
                                                    z15 = true;
                                                } else {
                                                    z15 = false;
                                                }
                                                rVar = new d0(aVar2, numValueOf9, zBooleanValue10, widgetType13, aVar4, fG6, fValueOf, z14, aVar21, z15, gridDishFirstSection3.getDishFirstMetaInfo().getShouldShowRating(), gridDishFirstSection3.getDishFirstMetaInfo().getShouldShowRestaurantName(), gridDishFirstSection3.getDishFirstMetaInfo().getShouldShowSla(), analyticsData4, this.f72027a, aVar5, eVar, cartService, this.f72036k, aVar8, hVar.p, uVar, gridDishFirstSection3.getTheme(), gridDishFirstSection3.getCollectionId(), c());
                                            } else {
                                                i8 = 2;
                                                if (z30) {
                                                    d2.g(gridDishFirstSection3.getWidgetType(), "Unsupported dish-first Compose widget type: ");
                                                    return null;
                                                }
                                                Integer numValueOf10 = Integer.valueOf(hVar.f69877a);
                                                e2 e2Var8 = new e2(332.0f);
                                                if (aVar2.getHideRestaurantDetails()) {
                                                    f7 = 335.0f;
                                                } else {
                                                    f7 = 385.0f;
                                                }
                                                rVar = new r(aVar2, numValueOf10, e2Var8, new e2(f7), aVar5, analyticsData4, this.f72027a, eVar, aVar6, hVar.p, uVar, t0Var);
                                            }
                                            arrayList5.add(rVar);
                                            e2Var5 = aVar4;
                                            str18 = str12;
                                            sVar = sVar2;
                                            arrayList2 = arrayList5;
                                            i2 = i8;
                                            aVarN1 = aVar3;
                                            bVar = bVar3;
                                            w0Var2 = w0Var;
                                            z = z13;
                                            f4 = f6;
                                            i4 = i5;
                                            z27 = z3;
                                            gridEntity2 = gridEntity;
                                            gridDishFirstSection = gridDishFirstSection3;
                                            fValueOf4 = fValueOf4;
                                            z28 = z28;
                                            z29 = z29;
                                            iFeatureFlags3 = iFeatureFlags;
                                            gridLayout2 = gridLayout;
                                        }
                                        rVar = a0Var;
                                    }
                                }
                            }
                            i8 = 2;
                            arrayList5.add(rVar);
                            e2Var5 = aVar4;
                            str18 = str12;
                            sVar = sVar2;
                            arrayList2 = arrayList5;
                            i2 = i8;
                            aVarN1 = aVar3;
                            bVar = bVar3;
                            w0Var2 = w0Var;
                            z = z13;
                            f4 = f6;
                            i4 = i5;
                            z27 = z3;
                            gridEntity2 = gridEntity;
                            gridDishFirstSection = gridDishFirstSection3;
                            fValueOf4 = fValueOf4;
                            z28 = z28;
                            z29 = z29;
                            iFeatureFlags3 = iFeatureFlags;
                            gridLayout2 = gridLayout;
                        }
                        arrayList5.add(rVar);
                        e2Var5 = aVar4;
                        str18 = str12;
                        sVar = sVar2;
                        arrayList2 = arrayList5;
                        i2 = i8;
                        aVarN1 = aVar3;
                        bVar = bVar3;
                        w0Var2 = w0Var;
                        z = z13;
                        f4 = f6;
                        i4 = i5;
                        z27 = z3;
                        gridEntity2 = gridEntity;
                        gridDishFirstSection = gridDishFirstSection3;
                        fValueOf4 = fValueOf4;
                        z28 = z28;
                        z29 = z29;
                        iFeatureFlags3 = iFeatureFlags;
                        gridLayout2 = gridLayout;
                    }
                    return arrayList2;
            }
        }
        return null;
    }

    public final String c() {
        return (com.facebook.appevents.j.O(this.f72029d.getValue("menu_customization_veg_filter"), false) && in.swiggy.android.dish.dishviewmodels.s.b) ? MenuItem.VEG : MenuItem.NON_VEG;
    }

    public final int d(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, androidx.recyclerview.widget.s sVar) {
        int i2;
        boolean hideRestaurantDetails = aVar.getHideRestaurantDetails();
        int i3 = sVar.b;
        if (hideRestaurantDetails) {
            i3 = -i3;
        }
        int i4 = 0;
        if (e(aVar)) {
            int i5 = sVar.f11546c;
            int i6 = sVar.f11547d;
            boolean z = sVar.f11548e;
            List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list = aVar.getMenuItem().getMenuItem().widgetBadges;
            list.getClass();
            List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list2 = list;
            boolean z2 = list2 instanceof Collection;
            int i7 = 1;
            if (!z2 || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i2 = 0;
                        break;
                    }
                    if (((in.swiggy.android.tejas.commons.oldapi.models.menu.d) it.next()).b() == BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE) {
                        i2 = 1;
                        break;
                    }
                }
            } else {
                i2 = 0;
                break;
            }
            if (!z2 || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                do {
                    if (!it2.hasNext()) {
                        i7 = 0;
                        break;
                    }
                } while (((in.swiggy.android.tejas.commons.oldapi.models.menu.d) it2.next()).b() != BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION);
            } else {
                i7 = 0;
                break;
            }
            int i8 = i2 + i7;
            if (i7 != 0 && z) {
                i4 = i6;
            }
            i4 = (i8 * i5) - i4;
        }
        return sVar.f11545a + i3 + i4;
    }

    public final boolean e(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar) {
        return com.facebook.appevents.j.O(this.f72029d.getValue("consumer_android_badges_framework_enabled"), true) && aVar.getMenuItem().getMenuItem().enableWidgetBadges;
    }

    public final Integer f(in.swiggy.android.widget.griddishfirst.view.di.a aVar, GridLayout gridLayout) {
        boolean z = aVar instanceof e2;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f72033h;
        if (z) {
            return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(((e2) aVar).b, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
        }
        if (aVar instanceof k2) {
            return Integer.valueOf((int) (((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() * ((k2) aVar).b));
        }
        if (!(aVar instanceof f2)) {
            return null;
        }
        float f2 = ((f2) aVar).b;
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Math.abs(f2) > Float.MAX_VALUE) {
            return null;
        }
        int i2 = (int) (1.0f / f2);
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        int iD = (bVar.b.d() - com.google.android.play.core.appupdate.b.Q(gridLayout.getWidgetPadding().getLeft(), bVar.f31949a)) - com.google.android.play.core.appupdate.b.Q(gridLayout.getContainerStyle().getContainerPadding().getLeft(), bVar.f31949a);
        int iQ = com.google.android.play.core.appupdate.b.Q(gridLayout.getItemSpacing(), bVar.f31949a);
        if (i2 < gridLayout.getColumns()) {
            iD -= iQ * i2;
        } else if (i2 == gridLayout.getColumns()) {
            iD -= com.google.android.play.core.appupdate.b.Q(gridLayout.getContainerStyle().getContainerPadding().getRight(), bVar.f31949a) + (com.google.android.play.core.appupdate.b.Q(gridLayout.getWidgetPadding().getRight(), bVar.f31949a) + ((i2 - 1) * iQ));
        }
        return Integer.valueOf((int) (iD * f2));
    }
}
