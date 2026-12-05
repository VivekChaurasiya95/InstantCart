package in.swiggy.android.widget.menu.header.compose.factory;

import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.Html;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.work.impl.model.p;
import com.facebook.appevents.j;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.payu.threedsui.constants.UIConstant;
import com.swiggy.gandalf.widgets.v2.GradientDirection;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.help.HelpCardWidget;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.CommsStyling;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.CustomIcon;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.MenuHeaderLottie;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuHeaderPopUp;
import in.swiggy.android.tejas.commons.feature.menu.reviews.model.ReadReviewsCta;
import in.swiggy.android.tejas.commons.feature.menu.reviews.model.ReviewSummary;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.TextDecoration;
import in.swiggy.android.tejas.commons.listing.grid.model.TextStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.FastestOutletViewType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Badges;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ExpectationNotifier;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestAttributes;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantAvailability;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBackgroundOverlay;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarker;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TrainOrderDetailsData;
import in.swiggy.android.tejas.feature.menu.header.model.ViewType;
import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;
import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.d1;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderBackgroundKind;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderBadgeStyle;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderChinTokenType;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderFasterOutletVariant;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderGradientDirection;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderLoyaltyVariant;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderPresentation;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderRestaurantTitleStyle;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderSlaStyle;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderSocialMarkerIcon;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderTextDecoration;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderToolbarContentTone;
import in.swiggy.android.widget.menu.header.compose.kit.b1;
import in.swiggy.android.widget.menu.header.compose.kit.c0;
import in.swiggy.android.widget.menu.header.compose.kit.c1;
import in.swiggy.android.widget.menu.header.compose.kit.d0;
import in.swiggy.android.widget.menu.header.compose.kit.e1;
import in.swiggy.android.widget.menu.header.compose.kit.f0;
import in.swiggy.android.widget.menu.header.compose.kit.f1;
import in.swiggy.android.widget.menu.header.compose.kit.g0;
import in.swiggy.android.widget.menu.header.compose.kit.g1;
import in.swiggy.android.widget.menu.header.compose.kit.h0;
import in.swiggy.android.widget.menu.header.compose.kit.i0;
import in.swiggy.android.widget.menu.header.compose.kit.i1;
import in.swiggy.android.widget.menu.header.compose.kit.j0;
import in.swiggy.android.widget.menu.header.compose.kit.j1;
import in.swiggy.android.widget.menu.header.compose.kit.k0;
import in.swiggy.android.widget.menu.header.compose.kit.k1;
import in.swiggy.android.widget.menu.header.compose.kit.l0;
import in.swiggy.android.widget.menu.header.compose.kit.l1;
import in.swiggy.android.widget.menu.header.compose.kit.m1;
import in.swiggy.android.widget.menu.header.compose.kit.n;
import in.swiggy.android.widget.menu.header.compose.kit.n0;
import in.swiggy.android.widget.menu.header.compose.kit.n1;
import in.swiggy.android.widget.menu.header.compose.kit.o0;
import in.swiggy.android.widget.menu.header.compose.kit.r;
import in.swiggy.android.widget.menu.header.compose.kit.s;
import in.swiggy.android.widget.menu.header.compose.kit.s0;
import in.swiggy.android.widget.menu.header.compose.kit.t;
import in.swiggy.android.widget.menu.header.compose.kit.t0;
import in.swiggy.android.widget.menu.header.compose.kit.u0;
import in.swiggy.android.widget.menu.header.compose.kit.v0;
import in.swiggy.android.widget.menu.header.compose.kit.w0;
import in.swiggy.android.widget.menu.header.compose.kit.x0;
import in.swiggy.android.widget.menu.header.compose.kit.y;
import in.swiggy.android.widget.menu.header.compose.kit.y0;
import in.swiggy.android.widget.menu.header.compose.kit.z;
import in.swiggy.grouporder.data.config.m0;
import in.swiggy.grouporder.data.config.u;
import in.swiggy.grouporder.m;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends o {
    public static final List K = a0.j(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), Float.valueOf(0.65f), Float.valueOf(0.84f), Float.valueOf(1.0f));
    public boolean A;
    public boolean B;
    public boolean C;
    public Long D;
    public final long E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final q0 I;
    public final e0 J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.header.model.f f75420a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f75421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.h f75422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b2 f75424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f75425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f75426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f75427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f75428j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.grouporder.a f75429k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.widget.restaurant.commons.services.i f75430l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f75431m;
    public final SharedPreferences n;
    public final k o;
    public final in.swiggy.android.cappingsdk.b p;
    public final h1 q;
    public final in.swiggy.android.widget.dynamic.widget.compose.factory.c r;
    public final in.swiggy.koordinates.compass.core.b s;
    public final in.swiggy.android.swiggylocation.base.a t;
    public final Restaurant u;
    public final String v;
    public final List w;
    public final long x;
    public final ArrayList y;
    public final LinkedHashSet z;

    /* JADX WARN: Code duplicated, block: B:108:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:10:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:182:0x0364  */
    /* JADX WARN: Code duplicated, block: B:223:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:240:0x0428  */
    /* JADX WARN: Code duplicated, block: B:241:0x042d  */
    /* JADX WARN: Code duplicated, block: B:247:0x0450  */
    /* JADX WARN: Code duplicated, block: B:254:0x045e  */
    /* JADX WARN: Code duplicated, block: B:261:0x046f  */
    /* JADX WARN: Code duplicated, block: B:263:0x0492  */
    /* JADX WARN: Code duplicated, block: B:299:0x050c  */
    /* JADX WARN: Code duplicated, block: B:301:0x0510  */
    /* JADX WARN: Code duplicated, block: B:305:0x0523  */
    /* JADX WARN: Code duplicated, block: B:310:0x0537  */
    /* JADX WARN: Code duplicated, block: B:311:0x053c  */
    /* JADX WARN: Code duplicated, block: B:313:0x053f  */
    /* JADX WARN: Code duplicated, block: B:314:0x0542 A[PHI: r1
  0x0542: PHI (r1v39 java.lang.String) = (r1v38 java.lang.String), (r1v188 java.lang.String) binds: [B:316:0x0547, B:312:0x053d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:315:0x0545  */
    /* JADX WARN: Code duplicated, block: B:320:0x0564  */
    /* JADX WARN: Code duplicated, block: B:344:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:346:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:369:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:371:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:372:0x0602 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:373:0x0604  */
    /* JADX WARN: Code duplicated, block: B:374:0x0607  */
    /* JADX WARN: Code duplicated, block: B:376:0x060b  */
    /* JADX WARN: Code duplicated, block: B:379:0x0615  */
    /* JADX WARN: Code duplicated, block: B:381:0x0618  */
    /* JADX WARN: Code duplicated, block: B:382:0x061b  */
    /* JADX WARN: Code duplicated, block: B:384:0x061f  */
    /* JADX WARN: Code duplicated, block: B:386:0x0647  */
    /* JADX WARN: Code duplicated, block: B:387:0x0649 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:433:0x0705  */
    /* JADX WARN: Code duplicated, block: B:434:0x0707  */
    /* JADX WARN: Code duplicated, block: B:435:0x0709  */
    /* JADX WARN: Code duplicated, block: B:438:0x0712  */
    /* JADX WARN: Code duplicated, block: B:440:0x0715  */
    /* JADX WARN: Code duplicated, block: B:443:0x0749  */
    /* JADX WARN: Code duplicated, block: B:444:0x074b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:455:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:456:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:459:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:460:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:463:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:464:0x07da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:465:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:466:0x07df  */
    /* JADX WARN: Code duplicated, block: B:469:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:470:0x07ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:471:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:472:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:475:0x0802  */
    /* JADX WARN: Code duplicated, block: B:479:0x082b  */
    /* JADX WARN: Code duplicated, block: B:481:0x082e  */
    /* JADX WARN: Code duplicated, block: B:484:0x083a  */
    /* JADX WARN: Code duplicated, block: B:487:0x084a  */
    /* JADX WARN: Code duplicated, block: B:489:0x0853  */
    /* JADX WARN: Code duplicated, block: B:491:0x0861  */
    /* JADX WARN: Code duplicated, block: B:494:0x0872  */
    /* JADX WARN: Code duplicated, block: B:495:0x0875  */
    /* JADX WARN: Code duplicated, block: B:498:0x087b  */
    /* JADX WARN: Code duplicated, block: B:499:0x087e  */
    /* JADX WARN: Code duplicated, block: B:502:0x0884  */
    /* JADX WARN: Code duplicated, block: B:503:0x0887  */
    /* JADX WARN: Code duplicated, block: B:506:0x088f  */
    /* JADX WARN: Code duplicated, block: B:507:0x0892  */
    /* JADX WARN: Code duplicated, block: B:509:0x0896  */
    /* JADX WARN: Code duplicated, block: B:512:0x089f  */
    /* JADX WARN: Code duplicated, block: B:514:0x08a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:520:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:523:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:524:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:527:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:528:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:530:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:532:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:535:0x08d4  */
    /* JADX WARN: Code duplicated, block: B:536:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:538:0x08df  */
    /* JADX WARN: Code duplicated, block: B:539:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:541:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:545:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:548:0x08f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:550:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:552:0x0901  */
    /* JADX WARN: Code duplicated, block: B:554:0x090b  */
    /* JADX WARN: Code duplicated, block: B:557:0x0917 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:558:0x0919  */
    /* JADX WARN: Code duplicated, block: B:560:0x0923  */
    /* JADX WARN: Code duplicated, block: B:563:0x092a  */
    /* JADX WARN: Code duplicated, block: B:565:0x092d  */
    /* JADX WARN: Code duplicated, block: B:567:0x0933  */
    /* JADX WARN: Code duplicated, block: B:570:0x0940 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:573:0x0947  */
    /* JADX WARN: Code duplicated, block: B:576:0x0953 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:579:0x095a  */
    /* JADX WARN: Code duplicated, block: B:582:0x0962  */
    /* JADX WARN: Code duplicated, block: B:586:0x0975  */
    /* JADX WARN: Code duplicated, block: B:588:0x0985  */
    /* JADX WARN: Code duplicated, block: B:589:0x0988  */
    /* JADX WARN: Code duplicated, block: B:592:0x0990  */
    /* JADX WARN: Code duplicated, block: B:593:0x0994  */
    /* JADX WARN: Code duplicated, block: B:598:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:601:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:603:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:607:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:608:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:610:0x09c7  */
    /* JADX WARN: Code duplicated, block: B:614:0x09da  */
    /* JADX WARN: Code duplicated, block: B:616:0x09e6  */
    /* JADX WARN: Code duplicated, block: B:619:0x09ed  */
    /* JADX WARN: Code duplicated, block: B:621:0x09f0  */
    /* JADX WARN: Code duplicated, block: B:622:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:625:0x0a08  */
    /* JADX WARN: Code duplicated, block: B:629:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:633:0x0a2b  */
    /* JADX WARN: Code duplicated, block: B:637:0x0a47  */
    /* JADX WARN: Code duplicated, block: B:639:0x0a4f  */
    /* JADX WARN: Code duplicated, block: B:641:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:643:0x0a6f  */
    /* JADX WARN: Code duplicated, block: B:655:0x0aca  */
    /* JADX WARN: Code duplicated, block: B:661:0x0af3  */
    /* JADX WARN: Code duplicated, block: B:663:0x0afb  */
    /* JADX WARN: Code duplicated, block: B:693:0x0b57  */
    /* JADX WARN: Code duplicated, block: B:694:0x0b5a  */
    /* JADX WARN: Code duplicated, block: B:697:0x0b6e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:700:0x0b74  */
    /* JADX WARN: Code duplicated, block: B:703:0x0b7a  */
    /* JADX WARN: Code duplicated, block: B:704:0x0b7c  */
    /* JADX WARN: Code duplicated, block: B:707:0x0b87  */
    /* JADX WARN: Code duplicated, block: B:709:0x0b8a  */
    /* JADX WARN: Code duplicated, block: B:711:0x0b96  */
    /* JADX WARN: Code duplicated, block: B:714:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:717:0x0ba6  */
    /* JADX WARN: Code duplicated, block: B:719:0x0bc0  */
    /* JADX WARN: Code duplicated, block: B:722:0x0bc6  */
    /* JADX WARN: Code duplicated, block: B:723:0x0bc8  */
    /* JADX WARN: Code duplicated, block: B:736:0x0bef  */
    /* JADX WARN: Code duplicated, block: B:738:0x0bf2  */
    /* JADX WARN: Code duplicated, block: B:740:0x0bfa  */
    /* JADX WARN: Code duplicated, block: B:743:0x0c02  */
    /* JADX WARN: Code duplicated, block: B:746:0x0c16  */
    /* JADX WARN: Code duplicated, block: B:748:0x0c27  */
    /* JADX WARN: Code duplicated, block: B:750:0x0c32  */
    /* JADX WARN: Code duplicated, block: B:753:0x0c38  */
    /* JADX WARN: Code duplicated, block: B:757:0x0c41  */
    /* JADX WARN: Code duplicated, block: B:759:0x0c44  */
    /* JADX WARN: Code duplicated, block: B:760:0x0c47  */
    /* JADX WARN: Code duplicated, block: B:763:0x0c51  */
    /* JADX WARN: Code duplicated, block: B:764:0x0c54  */
    /* JADX WARN: Code duplicated, block: B:767:0x0c62  */
    /* JADX WARN: Code duplicated, block: B:770:0x0c6a  */
    /* JADX WARN: Code duplicated, block: B:773:0x0c73  */
    /* JADX WARN: Code duplicated, block: B:774:0x0c76  */
    /* JADX WARN: Code duplicated, block: B:776:0x0c79  */
    /* JADX WARN: Code duplicated, block: B:777:0x0c7c  */
    /* JADX WARN: Code duplicated, block: B:780:0x0c87  */
    /* JADX WARN: Code duplicated, block: B:781:0x0c8a  */
    /* JADX WARN: Code duplicated, block: B:784:0x0c9a  */
    /* JADX WARN: Code duplicated, block: B:785:0x0c9d  */
    /* JADX WARN: Code duplicated, block: B:787:0x0ca0  */
    /* JADX WARN: Code duplicated, block: B:792:0x0caa  */
    /* JADX WARN: Code duplicated, block: B:795:0x0ccb  */
    /* JADX WARN: Code duplicated, block: B:796:0x0cce  */
    /* JADX WARN: Code duplicated, block: B:799:0x0cd6  */
    /* JADX WARN: Code duplicated, block: B:802:0x0cde  */
    /* JADX WARN: Code duplicated, block: B:805:0x0ce5  */
    /* JADX WARN: Code duplicated, block: B:806:0x0ce8  */
    /* JADX WARN: Code duplicated, block: B:808:0x0cec  */
    /* JADX WARN: Code duplicated, block: B:810:0x0cf1  */
    /* JADX WARN: Code duplicated, block: B:812:0x0cf6  */
    /* JADX WARN: Code duplicated, block: B:813:0x0cfa  */
    /* JADX WARN: Code duplicated, block: B:822:0x052b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:824:0x051d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:828:0x09b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:831:0x0a0b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:833:0x0ae8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:835:0x0acc A[SYNTHETIC] */
    public f(in.swiggy.android.tejas.feature.menu.header.model.f fVar, boolean z, boolean z2, in.swiggy.android.widget.compose.kit.h hVar, in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.commons.utils.a aVar3, m mVar, in.swiggy.grouporder.a aVar4, in.swiggy.android.widget.restaurant.commons.services.i iVar, io.reactivex.internal.disposables.a aVar5, SharedPreferences sharedPreferences, k kVar, in.swiggy.android.cappingsdk.b bVar2, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar3, h1 h1Var, in.swiggy.android.widget.dynamic.widget.compose.factory.c cVar, in.swiggy.koordinates.compass.core.b bVar4, in.swiggy.android.swiggylocation.base.a aVar6) {
        String strF;
        l1 l1Var;
        in.swiggy.android.widget.menu.header.compose.kit.h1 h1Var2;
        String string;
        String str;
        String assetId;
        String str2;
        Restaurant restaurant;
        boolean z3;
        in.swiggy.android.tejas.feature.menu.header.model.a aVarB;
        boolean zT;
        RestaurantBackgroundOverlay restaurantBackgroundOverlay;
        String str3;
        LinearGradientWithOrientation linearGradient;
        in.swiggy.android.tejas.commons.gradient.b bVarA;
        OrderabilityCommunication orderabilityCommunication;
        boolean z4;
        MenuHeaderBackgroundKind menuHeaderBackgroundKind;
        in.swiggy.android.widget.menu.header.compose.kit.c cVar2;
        in.swiggy.android.widget.menu.header.compose.kit.c cVar3;
        boolean z5;
        int i2;
        MenuHeaderGradientDirection menuHeaderGradientDirection;
        RestaurantSla restaurantSla;
        IconType iconType;
        boolean z6;
        c0 c0Var;
        MenuHeaderSlaStyle menuHeaderSlaStyle;
        String str4;
        String str5;
        boolean z7;
        OrderabilityCommunication orderabilityCommunication2;
        c0 c0Var2;
        boolean z8;
        String str6;
        String str7;
        String str8;
        String str9;
        String strB;
        String str10;
        boolean z9;
        boolean z10;
        String strL;
        String str11;
        String str12;
        String str13;
        MenuHeaderPresentation menuHeaderPresentation;
        String[] strArr;
        String strF2;
        String str14;
        boolean z11;
        e1 e1Var;
        i0 h0Var;
        u uVarE;
        String str15;
        m0 m0Var;
        Boolean bool;
        Boolean bool2;
        boolean z12;
        boolean z13;
        boolean z14;
        ArrayList arrayList;
        Iterator it;
        Badges badges;
        List imageBadges;
        ArrayList arrayList2;
        Iterator it2;
        List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list;
        boolean z15;
        ArrayList arrayList3;
        Iterator it3;
        int i3;
        List<ExpectationNotifier> list2;
        d0 d0Var;
        d0 d0Var2;
        in.swiggy.android.widget.menu.header.compose.kit.e0 e0Var;
        HelpCardWidget helpCardWidget;
        j0 j0Var;
        ReviewSummary reviewSummary;
        j1 j1Var;
        String str16;
        String str17;
        String str18;
        String str19;
        boolean z16;
        RestaurantSla restaurantSla2;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        boolean z17;
        k1 k1VarZ;
        k1 k1Var;
        boolean z18;
        i1 i1VarY;
        i1 i1Var;
        MenuHeaderRestaurantTitleStyle menuHeaderRestaurantTitleStyle;
        int i4;
        ReadReviewsCta readReviewsCta;
        String link;
        String reviewSummaryTitle;
        String reviewSummaryText;
        ExpectationNotifier expectationNotifier;
        Object next;
        int i5;
        in.swiggy.android.tejas.feature.menu.offer.model.c cVar4;
        String strE;
        Iterator it4;
        in.swiggy.android.tejas.feature.menu.offer.model.c cVar5;
        String strO;
        String strK;
        String strValueOf;
        ImageBadge imageBadge;
        String imageId;
        in.swiggy.android.widget.menu.header.compose.kit.e eVar;
        Set set;
        String type;
        String str25;
        String iconImg;
        in.swiggy.android.widget.menu.header.compose.kit.e eVar2;
        int i6;
        int i7;
        ArrayList arrayList4;
        MediaItem.ImageMediaItem imageMediaItem;
        String color;
        boolean z19;
        String str26;
        boolean z20;
        Set setU;
        FasterOutletBanner fasterOutletBanner;
        FastestOutletViewType fastestOutletViewType;
        boolean z21;
        String str27;
        boolean z22;
        String str28;
        boolean z23;
        MenuHeaderComposeViewModel$OfferTimerMode menuHeaderComposeViewModel$OfferTimerMode;
        aVar.getClass();
        b2Var.getClass();
        bVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        mVar.getClass();
        aVar4.getClass();
        iVar.getClass();
        aVar5.getClass();
        sharedPreferences.getClass();
        kVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        h1Var.getClass();
        bVar4.getClass();
        aVar6.getClass();
        this.f75420a = fVar;
        this.b = z;
        this.f75421c = z2;
        this.f75422d = hVar;
        this.f75423e = aVar;
        this.f75424f = b2Var;
        this.f75425g = bVar;
        this.f75426h = aVar2;
        this.f75427i = aVar3;
        this.f75428j = mVar;
        this.f75429k = aVar4;
        this.f75430l = iVar;
        this.f75431m = aVar5;
        this.n = sharedPreferences;
        this.o = kVar;
        this.p = bVar2;
        this.q = h1Var;
        this.r = cVar;
        this.s = bVar4;
        this.t = aVar6;
        Restaurant data = fVar.a().e().getData();
        this.u = data;
        String str29 = data.mId;
        if (str29 == null) {
            strF = null;
        } else {
            str29 = data.q() ? str29 : null;
            if (str29 != null) {
                strF = ((in.swiggy.android.discovery.datamanager.c) bVar3).f(str29);
            } else {
                strF = null;
            }
        }
        this.v = strF == null ? "" : strF;
        in.swiggy.android.tejas.feature.menu.offer.model.a aVarD = fVar.a().d();
        List info = aVarD != null ? aVarD.getInfo() : null;
        info = info == null ? EmptyList.f87280a : info;
        this.w = info;
        this.x = j.U(3600L, sharedPreferences.getString("start_expiry_time_slot", "3600"));
        List list3 = info;
        ArrayList arrayList5 = new ArrayList(b0.q(list3, 10));
        Iterator it5 = list3.iterator();
        while (true) {
            boolean z24 = false;
            if (!it5.hasNext()) {
                break;
            }
            in.swiggy.android.tejas.feature.menu.offer.model.b bVarA2 = ((in.swiggy.android.tejas.feature.menu.offer.model.c) it5.next()).a();
            String strQ = bVarA2.q();
            strQ = StringsKt.T(strQ) ? null : strQ;
            if (strQ == null) {
                strQ = bVarA2.o();
                strQ = strQ == null ? "" : strQ;
                strQ = StringsKt.T(strQ) ? null : strQ;
                if (strQ == null) {
                    strQ = "";
                }
            }
            if (!StringsKt.T(bVarA2.b()) && bVarA2.d() <= 0) {
                z24 = true;
            }
            if (bVarA2.r() && bVarA2.d() > 0) {
                menuHeaderComposeViewModel$OfferTimerMode = MenuHeaderComposeViewModel$OfferTimerMode.New;
            } else if (bVarA2.r()) {
                menuHeaderComposeViewModel$OfferTimerMode = MenuHeaderComposeViewModel$OfferTimerMode.None;
            } else {
                long j2 = this.x;
                long jD = bVarA2.d();
                menuHeaderComposeViewModel$OfferTimerMode = (1 > jD || jD > j2) ? MenuHeaderComposeViewModel$OfferTimerMode.None : MenuHeaderComposeViewModel$OfferTimerMode.Legacy;
            }
            d dVar = new d(bVarA2, strQ, z24, menuHeaderComposeViewModel$OfferTimerMode, bVarA2.d());
            f1 f1VarV = v(dVar);
            q0 q0Var = (q0) dVar.f75413f;
            q0Var.getClass();
            q0Var.l(null, f1VarV);
            arrayList5.add(dVar);
        }
        this.y = arrayList5;
        this.z = new LinkedHashSet();
        this.C = this.u.isFavourite;
        this.E = SystemClock.elapsedRealtime();
        this.F = LazyKt.lazy(new b(this, 3));
        this.G = LazyKt.lazy(new b(this, 4));
        this.H = LazyKt.lazy(new b(this, 0));
        boolean z25 = this.f75421c;
        in.swiggy.android.commons.utils.a aVar7 = this.f75427i;
        in.swiggy.android.repositories.interfaces.a aVar8 = this.f75426h;
        in.swiggy.android.widget.compose.kit.h hVar2 = this.f75422d;
        Map map = hVar2.f69880e;
        m mVar2 = this.f75428j;
        boolean z26 = this.b;
        Restaurant restaurant2 = this.u;
        in.swiggy.grouporder.a aVar9 = this.f75429k;
        boolean z27 = aVar9.b.b;
        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = this.f75420a;
        ViewType viewTypeF = fVar2.a().f();
        ViewType viewType = ViewType.VIEW_TYPE_TOING;
        boolean z28 = viewTypeF == viewType;
        String strB2 = ((in.swiggy.android.repositories.saveablecontexts.h) this.f75425g).b("menu_header_ntr_rtr", "v3");
        boolean z29 = (z26 && strB2.equals("v3")) ? false : true;
        boolean z30 = (restaurant2.menuType == MenuType.HOMESTYLE_FOOD || restaurant2.p()) ? false : true;
        boolean zP = restaurant2.p();
        boolean z31 = !zP;
        Boolean bool3 = restaurant2.hideGroupOrder;
        Boolean bool4 = Boolean.TRUE;
        boolean z32 = !Intrinsics.e(bool3, bool4) && mVar2.k() && ((in.swiggy.android.repositories.saveablecontexts.f) aVar8).T() && !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar7).a());
        boolean z33 = !Intrinsics.e(restaurant2.hideAdditionalOptions, bool4) && mVar2.k() && ((in.swiggy.android.repositories.saveablecontexts.f) aVar8).T() && z29 && (z30 || !zP);
        boolean z34 = z33 && !Intrinsics.e(restaurant2.hideGroupOrder, bool4);
        TrainOrderDetailsData trainOrderDetailsData = restaurant2.trainOrderDetails;
        if (trainOrderDetailsData == null) {
            l1Var = null;
        } else {
            trainOrderDetailsData = StringsKt.T(trainOrderDetailsData.getTitle()) ? null : trainOrderDetailsData;
            if (trainOrderDetailsData != null) {
                TrainOrderDetailsData trainOrderDetailsData2 = trainOrderDetailsData;
                l1Var = new l1(trainOrderDetailsData2.getIconId(), trainOrderDetailsData2.getTitle(), trainOrderDetailsData2.getSubtitle());
            } else {
                l1Var = null;
            }
        }
        l1 l1Var2 = (z26 && z25) ? l1Var : null;
        OrderabilityCommunication orderabilityCommunication3 = restaurant2.orderabilityCommunication;
        if (orderabilityCommunication3 == null) {
            h1Var2 = null;
        } else {
            TextMessage message = orderabilityCommunication3.getMessage();
            String text = message != null ? message.getText() : null;
            if (StringsKt.T(text == null ? "" : text)) {
                TextMessage title = orderabilityCommunication3.getTitle();
                String text2 = title != null ? title.getText() : null;
                if (StringsKt.T(text2 == null ? "" : text2)) {
                    TextMessage subTitle = orderabilityCommunication3.getSubTitle();
                    String text3 = subTitle != null ? subTitle.getText() : null;
                    if (StringsKt.T(text3 == null ? "" : text3)) {
                        orderabilityCommunication3 = null;
                    }
                }
            }
            if (orderabilityCommunication3 != null) {
                TextMessage title2 = orderabilityCommunication3.getTitle();
                String text4 = title2 != null ? title2.getText() : null;
                text4 = text4 == null ? "" : text4;
                TextMessage subTitle2 = orderabilityCommunication3.getSubTitle();
                String text5 = subTitle2 != null ? subTitle2.getText() : null;
                text5 = text5 == null ? "" : text5;
                CustomIcon bgInfo = orderabilityCommunication3.getBgInfo();
                String startColor = bgInfo != null ? bgInfo.getStartColor() : null;
                startColor = startColor == null ? "" : startColor;
                CustomIcon bgInfo2 = orderabilityCommunication3.getBgInfo();
                String endColor = bgInfo2 != null ? bgInfo2.getEndColor() : null;
                endColor = endColor == null ? "" : endColor;
                TextMessage message2 = orderabilityCommunication3.getMessage();
                String text6 = message2 != null ? message2.getText() : null;
                text6 = text6 == null ? "" : text6;
                TextMessage message3 = orderabilityCommunication3.getMessage();
                if (message3 != null && (color = message3.getColor()) != null) {
                    color = StringsKt.T(color) ? null : color;
                    color = color == null ? "negative" : color;
                }
                CustomIcon bgInfo3 = orderabilityCommunication3.getBgInfo();
                String iconImage = bgInfo3 != null ? bgInfo3.getIconImage() : null;
                iconImage = iconImage == null ? "" : iconImage;
                if (z28) {
                    z19 = false;
                } else {
                    CustomIcon bgInfo4 = orderabilityCommunication3.getBgInfo();
                    String startColor2 = bgInfo4 != null ? bgInfo4.getStartColor() : null;
                    if (startColor2 == null || StringsKt.T(startColor2)) {
                        z19 = false;
                    } else {
                        CustomIcon bgInfo5 = orderabilityCommunication3.getBgInfo();
                        String endColor2 = bgInfo5 != null ? bgInfo5.getEndColor() : null;
                        if (endColor2 == null || StringsKt.T(endColor2)) {
                            z19 = false;
                        } else {
                            TextMessage title3 = orderabilityCommunication3.getTitle();
                            String text7 = title3 != null ? title3.getText() : null;
                            if (StringsKt.T(text7 == null ? "" : text7)) {
                                TextMessage subTitle3 = orderabilityCommunication3.getSubTitle();
                                String text8 = subTitle3 != null ? subTitle3.getText() : null;
                                if (StringsKt.T(text8 == null ? "" : text8)) {
                                    z19 = false;
                                }
                            }
                            z19 = true;
                        }
                    }
                }
                if (z27) {
                    str26 = text4;
                } else {
                    OrderabilityCommunication orderabilityCommunication4 = orderabilityCommunication3;
                    str26 = text4;
                    if (x.U(new ViewType[]{null, ViewType.VIEW_TYPE_INVALID, viewType}).contains(fVar2.a().f())) {
                        TextMessage message4 = orderabilityCommunication4.getMessage();
                        String text9 = message4 != null ? message4.getText() : null;
                        z20 = StringsKt.T(text9 == null ? "" : text9) ? false : true;
                    }
                    boolean z35 = z20;
                    setU = x.U(new FastestOutletViewType[]{FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE, FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE, FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION});
                    fasterOutletBanner = restaurant2.fasterOutletBanner;
                    if (fasterOutletBanner != null) {
                        fastestOutletViewType = fasterOutletBanner.getFastestOutletViewType();
                    } else {
                        fastestOutletViewType = null;
                    }
                    if (CollectionsKt.N(setU, fastestOutletViewType) || !x.U(new ViewType[]{null, ViewType.VIEW_TYPE_INVALID}).contains(fVar2.a().f())) {
                        z21 = false;
                    } else {
                        z21 = true;
                    }
                    str27 = restaurant2.mLogo;
                    if (str27 != null || StringsKt.T(str27)) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    boolean z36 = !z22;
                    str28 = restaurant2.backgroundImage;
                    if (str28 != null || StringsKt.T(str28)) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    h1Var2 = new in.swiggy.android.widget.menu.header.compose.kit.h1(str26, text5, startColor, endColor, text6, color, iconImage, z19, z35, z21, z36, !z23);
                }
                boolean z37 = z20;
                setU = x.U(new FastestOutletViewType[]{FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE, FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE, FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION});
                fasterOutletBanner = restaurant2.fasterOutletBanner;
                if (fasterOutletBanner != null) {
                    fastestOutletViewType = fasterOutletBanner.getFastestOutletViewType();
                } else {
                    fastestOutletViewType = null;
                }
                if (CollectionsKt.N(setU, fastestOutletViewType)) {
                    z21 = false;
                } else {
                    z21 = false;
                }
                str27 = restaurant2.mLogo;
                if (str27 != null) {
                    z22 = true;
                } else {
                    z22 = true;
                }
                boolean z38 = !z22;
                str28 = restaurant2.backgroundImage;
                if (str28 != null) {
                    z23 = true;
                } else {
                    z23 = true;
                }
                h1Var2 = new in.swiggy.android.widget.menu.header.compose.kit.h1(str26, text5, startColor, endColor, text6, color, iconImage, z19, z37, z21, z38, !z23);
            } else {
                h1Var2 = null;
            }
        }
        boolean zEquals = strB2.equals("v1");
        k kVar2 = this.o;
        if (!restaurant2.q()) {
            if (!zEquals) {
                if (restaurant2.mIsOpen) {
                    RestaurantSla restaurantSla3 = restaurant2.sla;
                    if (restaurantSla3 == null || !restaurantSla3.serviceability.equalsIgnoreCase(RestaurantSla.SERVICEABLE_WITH_BANNER)) {
                        RestaurantSla restaurantSla4 = restaurant2.sla;
                        if (restaurantSla4 != null && restaurantSla4.serviceability.equalsIgnoreCase(RestaurantSla.NOT_SERVICEABLE)) {
                            string = kVar2.getString(i.menu_header_restaurant_unserviceable);
                        }
                        if (z28) {
                            Iterable iterable = restaurant2.mediaItems;
                            iterable = iterable == null ? EmptyList.f87280a : iterable;
                            arrayList4 = new ArrayList();
                            for (Object obj : iterable) {
                                if (obj instanceof MediaItem.ImageMediaItem) {
                                    arrayList4.add(obj);
                                }
                            }
                            imageMediaItem = (MediaItem.ImageMediaItem) CollectionsKt.firstOrNull(arrayList4);
                            if (imageMediaItem != null) {
                                assetId = imageMediaItem.getAssetId();
                            } else {
                                assetId = null;
                            }
                            if (assetId == null) {
                                str2 = "";
                            } else {
                                str2 = assetId;
                            }
                        } else {
                            assetId = restaurant2.backgroundImage;
                            if (assetId == null) {
                                str2 = "";
                            } else {
                                str2 = assetId;
                            }
                        }
                        restaurant = this.u;
                        z3 = this.b;
                        aVarB = fVar2.a().b();
                        zT = StringsKt.T(str2);
                        boolean z39 = !zT;
                        restaurantBackgroundOverlay = restaurant.restaurantBackgroundOverlay;
                        if (restaurantBackgroundOverlay == null && (linearGradient = restaurantBackgroundOverlay.getLinearGradient()) != null) {
                            List colors = linearGradient.getColors();
                            str3 = "";
                            if ((colors instanceof Collection) && colors.isEmpty()) {
                                i7 = 0;
                            } else {
                                Iterator it6 = colors.iterator();
                                i7 = 0;
                                while (it6.hasNext()) {
                                    if (!StringsKt.T((String) it6.next()) && (i7 = i7 + 1) < 0) {
                                        a0.o();
                                        throw null;
                                    }
                                }
                            }
                            if (!(i7 >= 2)) {
                            }
                            if (aVarB == null && (bVarA = aVarB.a()) != null) {
                                List listA = bVarA.a();
                                if ((listA instanceof Collection) && listA.isEmpty()) {
                                    i6 = 0;
                                } else {
                                    Iterator it7 = listA.iterator();
                                    i6 = 0;
                                    while (it7.hasNext()) {
                                        if (!StringsKt.T((String) it7.next()) && (i6 = i6 + 1) < 0) {
                                            a0.o();
                                            throw null;
                                        }
                                    }
                                }
                                bVarA = i6 >= 2 ? bVarA : null;
                            }
                            if (z28) {
                                menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Toing;
                            } else if (zT) {
                                orderabilityCommunication = restaurant.orderabilityCommunication;
                                if (orderabilityCommunication == null && orderabilityCommunication.isRainNudge()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Rain;
                                } else {
                                    menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Default;
                                }
                            } else {
                                menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Image;
                            }
                            if (z28) {
                                cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, "#4D02060C", 1.0f, null, null, null, false, 120);
                            } else {
                                if (!z3 && linearGradient != null) {
                                    List colors2 = linearGradient.getColors();
                                    ArrayList arrayList6 = new ArrayList();
                                    for (Object obj2 : colors2) {
                                        if (!StringsKt.T((String) obj2)) {
                                            arrayList6.add(obj2);
                                        }
                                    }
                                    List colors3 = linearGradient.getColors();
                                    if ((colors3 instanceof Collection) && colors3.isEmpty()) {
                                        i2 = 0;
                                    } else {
                                        Iterator it8 = colors3.iterator();
                                        i2 = 0;
                                        while (it8.hasNext()) {
                                            if (!StringsKt.T((String) it8.next()) && (i2 = i2 + 1) < 0) {
                                                a0.o();
                                                throw null;
                                            }
                                        }
                                    }
                                    List list4 = K;
                                    list4 = i2 == list4.size() ? list4 : null;
                                    list4 = list4 == null ? EmptyList.f87280a : list4;
                                    GradientDrawable.Orientation gradientDirection = linearGradient.getGradientDirection();
                                    switch (gradientDirection == null ? -1 : e.f75419e[gradientDirection.ordinal()]) {
                                        case 1:
                                            menuHeaderGradientDirection = MenuHeaderGradientDirection.LeftToRight;
                                            break;
                                        case 2:
                                            menuHeaderGradientDirection = MenuHeaderGradientDirection.BottomToTop;
                                            break;
                                        case 3:
                                            menuHeaderGradientDirection = MenuHeaderGradientDirection.RightToLeft;
                                            break;
                                        case 4:
                                            menuHeaderGradientDirection = MenuHeaderGradientDirection.BottomLeftToTopRight;
                                            break;
                                        case 5:
                                            menuHeaderGradientDirection = MenuHeaderGradientDirection.TopRightToBottomLeft;
                                            break;
                                        case 6:
                                            menuHeaderGradientDirection = MenuHeaderGradientDirection.TopLeftToBottomRight;
                                            break;
                                        case 7:
                                            menuHeaderGradientDirection = MenuHeaderGradientDirection.BottomRightToTopLeft;
                                            break;
                                        default:
                                            menuHeaderGradientDirection = MenuHeaderGradientDirection.TopToBottom;
                                            break;
                                    }
                                    cVar3 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, arrayList6, list4, menuHeaderGradientDirection, z39, 6);
                                } else if (z3) {
                                    if (restaurantBackgroundOverlay == null && restaurantBackgroundOverlay.getShowOverlay()) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5 || StringsKt.T(restaurantBackgroundOverlay.getOverlayColor())) {
                                        if (z3) {
                                        }
                                        cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                                    } else {
                                        cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, restaurantBackgroundOverlay.getOverlayColor(), restaurantBackgroundOverlay.getOpacity(), null, null, null, false, 120);
                                    }
                                } else if (!z3 || bVarA == null) {
                                    cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                                } else {
                                    List listA2 = bVarA.a();
                                    ArrayList arrayList7 = new ArrayList();
                                    for (Object obj3 : listA2) {
                                        if (!StringsKt.T((String) obj3)) {
                                            arrayList7.add(obj3);
                                        }
                                    }
                                    cVar3 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, arrayList7, null, D(bVarA.b()), false, 86);
                                }
                                cVar2 = cVar3;
                            }
                            in.swiggy.android.widget.menu.header.compose.kit.c cVar6 = cVar2;
                            restaurantSla = restaurant2.sla;
                            if (restaurantSla != null) {
                                iconType = restaurantSla.iconType;
                            } else {
                                iconType = null;
                            }
                            if (iconType == IconType.ICON_TYPE_EXPRESS) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (restaurant2.t()) {
                                menuHeaderSlaStyle = MenuHeaderSlaStyle.OneBlackExpress;
                            } else if (z6) {
                                menuHeaderSlaStyle = MenuHeaderSlaStyle.Express;
                            } else {
                                menuHeaderSlaStyle = MenuHeaderSlaStyle.Regular;
                            }
                            if (restaurant2.t()) {
                                str4 = "secondary_one_blck";
                            } else if (z26) {
                                str4 = "text_color_highest_emphasis";
                            } else {
                                str4 = "text_color_low_emphasis";
                            }
                            c0Var = new c0(menuHeaderSlaStyle, str4);
                            String str30 = (String) map.get(q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class));
                            str30 = str30 == null ? (String) map.get(q.a(RestaurantEntity.class)) : str30;
                            boolean zN = CollectionsKt.N(x.U(new String[]{"brand_pages", "brand_pages_ftue"}), str30);
                            String widgetId = fVar2.getWidgetId();
                            widgetId = StringsKt.T(widgetId) ? null : widgetId;
                            widgetId = widgetId == null ? l.i(hVar2.f69877a, "menu_header_") : widgetId;
                            str5 = restaurant2.mId;
                            str5 = str5 == null ? str3 : str5;
                            String strA = fVar2.a().a();
                            z7 = z6;
                            orderabilityCommunication2 = restaurant2.orderabilityCommunication;
                            if (orderabilityCommunication2 != null) {
                                c0Var2 = c0Var;
                                boolean z40 = orderabilityCommunication2.isRainNudge();
                                if (fVar2.a().f() != ViewType.VIEW_TYPE_TOING) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                str6 = restaurant2.mLogo;
                                if (str6 == null) {
                                    str7 = str3;
                                } else {
                                    str7 = str6;
                                }
                                str8 = restaurant2.mName;
                                if (str8 == null) {
                                    str9 = str3;
                                } else {
                                    str9 = str8;
                                }
                                strB = restaurant2.b();
                                if (strB == null) {
                                    str10 = str3;
                                } else {
                                    str10 = strB;
                                }
                                if (z7 || !restaurant2.q()) {
                                    z9 = false;
                                } else {
                                    z9 = true;
                                }
                                if (l1Var2 == null || z27 || !restaurant2.multiOutlet || !hVar2.n) {
                                    z10 = false;
                                } else {
                                    z10 = true;
                                }
                                strL = restaurant2.l();
                                if (strL == null) {
                                    str11 = str3;
                                } else {
                                    str11 = strL;
                                }
                                str12 = restaurant2.mTotalRatingsString;
                                if (str12 == null) {
                                    str13 = str3;
                                } else {
                                    str13 = str12;
                                }
                                if (z26) {
                                    menuHeaderPresentation = MenuHeaderPresentation.LegacyV4;
                                } else {
                                    menuHeaderPresentation = MenuHeaderPresentation.Modern;
                                }
                                MenuHeaderPresentation menuHeaderPresentation2 = menuHeaderPresentation;
                                strArr = restaurant2.mCuisinesList;
                                if (strArr != null) {
                                    strF2 = x.F(strArr, null, 39);
                                } else {
                                    strF2 = null;
                                }
                                if (strF2 == null) {
                                    str14 = str3;
                                } else {
                                    str14 = strF2;
                                }
                                if (z26 || this.q.f56068f) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                e1 e1VarX = x(restaurant2);
                                if (z26 || z25) {
                                    e1Var = null;
                                } else {
                                    e1Var = e1VarX;
                                }
                                if (z27) {
                                    String str31 = (String) aVar9.f84374c.b;
                                    h0Var = new f0(str31 == null ? str3 : str31, aVar9.f84373a.b);
                                } else if (z32) {
                                    boolean z41 = aVar9.f84380i;
                                    uVarE = mVar2.e();
                                    if (uVarE != null || (m0Var = uVarE.f84470k) == null) {
                                        str15 = null;
                                    } else {
                                        str15 = m0Var.b;
                                    }
                                    h0Var = new h0(z41, str15 == null ? str3 : str15);
                                } else {
                                    h0Var = g0.f75525a;
                                }
                                i0 i0Var = h0Var;
                                bool = restaurant2.hideAdditionalOptions;
                                bool2 = Boolean.TRUE;
                                if (Intrinsics.e(bool, bool2) && !z33 && z30) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                z13 = this.C;
                                if (Intrinsics.e(restaurant2.hideAdditionalOptions, bool2) && z33 == 0 && !zP) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                Set set2 = g.f75432a;
                                Iterable iterable2 = restaurant2.attributes;
                                iterable2 = iterable2 == null ? EmptyList.f87280a : iterable2;
                                arrayList = new ArrayList();
                                it = iterable2.iterator();
                                while (it.hasNext()) {
                                    RestAttributes restAttributes = (RestAttributes) it.next();
                                    set = g.f75432a;
                                    type = restAttributes.getType();
                                    boolean z42 = z13;
                                    if (type == null) {
                                        str25 = str3;
                                    } else {
                                        str25 = type;
                                    }
                                    if (set.contains(str25) || (iconImg = restAttributes.getIconImg()) == null) {
                                        eVar2 = null;
                                    } else {
                                        iconImg = StringsKt.T(iconImg) ? null : iconImg;
                                        if (iconImg == null) {
                                            eVar2 = null;
                                        } else {
                                            eVar2 = new in.swiggy.android.widget.menu.header.compose.kit.e(iconImg, null, MenuHeaderBadgeStyle.RestaurantAttribute);
                                        }
                                    }
                                    if (eVar2 != null) {
                                        arrayList.add(eVar2);
                                    }
                                    it = it;
                                    z13 = z42;
                                }
                                boolean z43 = z13;
                                badges = restaurant2.restaurantBadges;
                                if (badges != null) {
                                    imageBadges = badges.getImageBadges();
                                } else {
                                    imageBadges = null;
                                }
                                imageBadges = imageBadges == null ? EmptyList.f87280a : imageBadges;
                                arrayList2 = new ArrayList();
                                it2 = imageBadges.iterator();
                                while (it2.hasNext()) {
                                    imageBadge = (ImageBadge) it2.next();
                                    imageId = imageBadge.getImageId();
                                    if (imageId == null) {
                                        eVar = null;
                                    } else {
                                        imageId = StringsKt.T(imageId) ? null : imageId;
                                        if (imageId == null) {
                                            eVar = null;
                                        } else {
                                            eVar = new in.swiggy.android.widget.menu.header.compose.kit.e(imageId, imageBadge.getImageDesc(), MenuHeaderBadgeStyle.Image);
                                        }
                                    }
                                    if (eVar != null) {
                                        arrayList2.add(eVar);
                                    }
                                    it2 = it2;
                                    str5 = str5;
                                }
                                String str32 = str5;
                                List listW0 = CollectionsKt.w0(CollectionsKt.j0(arrayList2, arrayList), 2);
                                list = restaurant2.widgetBadges;
                                if (list != null || list.isEmpty()) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                List list5 = this.w;
                                arrayList3 = new ArrayList(b0.q(list5, 10));
                                it3 = list5.iterator();
                                i3 = 0;
                                while (it3.hasNext()) {
                                    next = it3.next();
                                    i5 = i3 + 1;
                                    if (i3 >= 0) {
                                        a0.p();
                                        throw null;
                                    }
                                    cVar4 = (in.swiggy.android.tejas.feature.menu.offer.model.c) next;
                                    strE = cVar4.a().e();
                                    if (!StringsKt.T(strE) || com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar7).a())) {
                                        it4 = it3;
                                        cVar5 = cVar4;
                                    } else {
                                        it4 = it3;
                                        strO = o6.o(strE);
                                        cVar5 = cVar4;
                                        if (strO.length() > 0) {
                                            StringBuilder sb = new StringBuilder();
                                            char cCharAt = strO.charAt(0);
                                            if (Character.isLowerCase(cCharAt)) {
                                                Locale locale = Locale.getDefault();
                                                locale.getClass();
                                                strValueOf = CharsKt.d(cCharAt, locale);
                                            } else {
                                                strValueOf = String.valueOf(cCharAt);
                                            }
                                            sb.append((Object) strValueOf);
                                            sb.append(strO.substring(1));
                                            strE = sb.toString();
                                        } else {
                                            i5 = i5;
                                            mVar2 = mVar2;
                                        }
                                        strK = cVar5.a().k();
                                        if (strK == null) {
                                            strK = str3;
                                        }
                                        arrayList3.add(new g1(strO, strK, kotlinx.coroutines.flow.i.d(((d) this.y.get(i3)).f75413f)));
                                        it3 = it4;
                                        i3 = i5;
                                        mVar2 = mVar2;
                                    }
                                    strO = strE;
                                    strK = cVar5.a().k();
                                    if (strK == null) {
                                        strK = str3;
                                    }
                                    arrayList3.add(new g1(strO, strK, kotlinx.coroutines.flow.i.d(((d) this.y.get(i3)).f75413f)));
                                    it3 = it4;
                                    i3 = i5;
                                    mVar2 = mVar2;
                                }
                                m mVar3 = mVar2;
                                list2 = restaurant2.expectationNotifiers;
                                if (list2 == null && (expectationNotifier = (ExpectationNotifier) CollectionsKt.firstOrNull(list2)) != null && (enrichedText = expectationNotifier.getEnrichedText()) != null) {
                                    String enrichedText = StringsKt.T(enrichedText) ? null : enrichedText;
                                    if (enrichedText != null) {
                                        String string2 = StringsKt.u0(Html.fromHtml(enrichedText, 0).toString()).toString();
                                        string2 = StringsKt.T(string2) ? null : string2;
                                        if (string2 != null) {
                                            IconData icon = expectationNotifier.getIcon();
                                            String imageId2 = icon != null ? icon.getImageId() : null;
                                            imageId2 = imageId2 == null ? str3 : imageId2;
                                            IconData trailingIcon = expectationNotifier.getTrailingIcon();
                                            String imageId3 = trailingIcon != null ? trailingIcon.getImageId() : null;
                                            d0Var = new d0(string2, imageId2, imageId3 == null ? str3 : imageId3, o(restaurant2));
                                        }
                                    }
                                }
                                if (z26) {
                                    d0Var2 = d0Var;
                                } else {
                                    d0Var2 = null;
                                }
                                in.swiggy.android.widget.menu.header.compose.kit.g gVarC = C(fVar2.a().b());
                                in.swiggy.android.widget.menu.header.compose.kit.e0 e0VarW = w(restaurant2);
                                if (z27 && l1Var2 == null) {
                                    e0Var = e0VarW;
                                } else {
                                    e0Var = null;
                                }
                                helpCardWidget = restaurant2.helpCard;
                                if (helpCardWidget == null) {
                                    j0Var = null;
                                } else {
                                    helpCardWidget = (z26 || StringsKt.T(helpCardWidget.getTitle())) ? null : helpCardWidget;
                                    if (helpCardWidget != null) {
                                        String title4 = helpCardWidget.getTitle();
                                        String subTitle4 = helpCardWidget.getSubTitle();
                                        subTitle4 = subTitle4 == null ? str3 : subTitle4;
                                        String image = helpCardWidget.getImage();
                                        image = image == null ? str3 : image;
                                        String callImage = helpCardWidget.getCallImage();
                                        j0Var = new j0(title4, subTitle4, image, helpCardWidget.getPhoneNo(), callImage == null ? str3 : callImage);
                                    } else {
                                        j0Var = null;
                                    }
                                }
                                reviewSummary = restaurant2.reviewSummary;
                                if (reviewSummary == null) {
                                    j1Var = null;
                                } else {
                                    reviewSummary = (z26 || (reviewSummaryTitle = reviewSummary.getReviewSummaryTitle()) == null || StringsKt.T(reviewSummaryTitle) || (reviewSummaryText = reviewSummary.getReviewSummaryText()) == null || StringsKt.T(reviewSummaryText) || !v.t(this.n, "review_summary_visibility", "true")) ? null : reviewSummary;
                                    if (reviewSummary != null) {
                                        String reviewSummaryTitle2 = reviewSummary.getReviewSummaryTitle();
                                        reviewSummaryTitle2 = reviewSummaryTitle2 == null ? str3 : reviewSummaryTitle2;
                                        String reviewSummaryText2 = reviewSummary.getReviewSummaryText();
                                        reviewSummaryText2 = reviewSummaryText2 == null ? str3 : reviewSummaryText2;
                                        String strS = s(restaurant2);
                                        boolean zE = Intrinsics.e(reviewSummary.getDisableRating(), Boolean.FALSE);
                                        readReviewsCta = restaurant2.readReviewsCta;
                                        if (readReviewsCta != null) {
                                            link = readReviewsCta.getLink();
                                        } else {
                                            link = null;
                                        }
                                        j1Var = new j1(reviewSummaryTitle2, reviewSummaryText2, strS, zE, link);
                                    } else {
                                        j1Var = null;
                                    }
                                }
                                str16 = restaurant2.brandHeaderText;
                                str16 = restaurant2.q() ? str16 == null ? str3 : str16 : null;
                                if (str16 == null) {
                                    str17 = str3;
                                } else {
                                    str17 = str16;
                                }
                                boolean zE2 = Intrinsics.e(str30, "brand_pages_ftue");
                                str18 = restaurant2.contentDescription;
                                if (str18 == null) {
                                    str19 = str3;
                                } else {
                                    str19 = str18;
                                }
                                boolean z44 = !z26;
                                if (Intrinsics.e(restaurant2.hideGroupOrder, Boolean.TRUE) && mVar3.b()) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                MenuHeaderToolbarContentTone menuHeaderToolbarContentToneA = A(restaurant2, zN, z44, z16);
                                restaurantSla2 = restaurant2.sla;
                                if (restaurantSla2 != null) {
                                    str20 = restaurantSla2.lastMileDistanceString;
                                } else {
                                    str20 = null;
                                }
                                if (str20 == null) {
                                    str21 = str3;
                                } else {
                                    str21 = str20;
                                }
                                boolean z45 = !restaurant2.hideRatings;
                                str22 = restaurant2.externalRatingsImageUrl;
                                if (str22 == null) {
                                    str23 = str3;
                                } else {
                                    str23 = str22;
                                }
                                in.swiggy.android.widget.menu.header.compose.kit.g gVarC2 = C(fVar2.a().c());
                                if (h1Var2 != null) {
                                    str24 = h1Var2.f75533e;
                                } else {
                                    str24 = null;
                                }
                                if (str24 != null || StringsKt.T(str24)) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                k1VarZ = z(restaurant2, z27, !z17, x.U(new ViewType[]{null, ViewType.VIEW_TYPE_INVALID}).contains(fVar2.a().f()));
                                if (z26) {
                                    k1Var = null;
                                } else {
                                    k1Var = k1VarZ;
                                }
                                if (StringsKt.T(str2) && mVar3.b()) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                i1VarY = y(restaurant2, z18);
                                if (z26) {
                                    i1Var = i1VarY;
                                } else {
                                    i1Var = null;
                                }
                                if (z28) {
                                    menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header3;
                                } else {
                                    menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header4;
                                }
                                MenuHeaderRestaurantTitleStyle menuHeaderRestaurantTitleStyle2 = menuHeaderRestaurantTitleStyle;
                                if (z28) {
                                    i4 = 6;
                                } else {
                                    i4 = 0;
                                }
                                q0 q0VarA = kotlinx.coroutines.flow.i.a(new n1(widgetId, new k2(1.0f), l2.b, new m1(str32, strA, str2, z40, "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/menu_header_rain_animation.lottie", h1Var2, z8, str7, str9, str, str10, z9, z10, str11, str13, menuHeaderPresentation2, str14, z11, e1Var, i0Var, z12, z43, z14, z34, z30, z31, listW0, z15, arrayList3, l1Var2, d0Var2, gVarC, e0Var, j0Var, j1Var, zN, str17, zE2, str19, z28, cVar6, menuHeaderToolbarContentToneA, c0Var2, str21, z45, str23, gVarC2, k1Var, i1Var, 3, menuHeaderRestaurantTitleStyle2, (Map) this.H.getF87262a(), i4, new b(this, 2))));
                                this.I = q0VarA;
                                this.J = kotlinx.coroutines.flow.i.d(q0VarA);
                            }
                            c0Var2 = c0Var;
                            if (fVar2.a().f() != ViewType.VIEW_TYPE_TOING) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            str6 = restaurant2.mLogo;
                            if (str6 == null) {
                                str7 = str3;
                            } else {
                                str7 = str6;
                            }
                            str8 = restaurant2.mName;
                            if (str8 == null) {
                                str9 = str3;
                            } else {
                                str9 = str8;
                            }
                            strB = restaurant2.b();
                            if (strB == null) {
                                str10 = str3;
                            } else {
                                str10 = strB;
                            }
                            if (z7) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            if (l1Var2 == null) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            strL = restaurant2.l();
                            if (strL == null) {
                                str11 = str3;
                            } else {
                                str11 = strL;
                            }
                            str12 = restaurant2.mTotalRatingsString;
                            if (str12 == null) {
                                str13 = str3;
                            } else {
                                str13 = str12;
                            }
                            if (z26) {
                                menuHeaderPresentation = MenuHeaderPresentation.LegacyV4;
                            } else {
                                menuHeaderPresentation = MenuHeaderPresentation.Modern;
                            }
                            MenuHeaderPresentation menuHeaderPresentation3 = menuHeaderPresentation;
                            strArr = restaurant2.mCuisinesList;
                            if (strArr != null) {
                                strF2 = x.F(strArr, null, 39);
                            } else {
                                strF2 = null;
                            }
                            if (strF2 == null) {
                                str14 = str3;
                            } else {
                                str14 = strF2;
                            }
                            if (z26) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            e1 e1VarX2 = x(restaurant2);
                            if (z26) {
                                e1Var = null;
                            } else {
                                e1Var = null;
                            }
                            if (z27) {
                                String str33 = (String) aVar9.f84374c.b;
                                h0Var = new f0(str33 == null ? str3 : str33, aVar9.f84373a.b);
                            } else if (z32) {
                                boolean z46 = aVar9.f84380i;
                                uVarE = mVar2.e();
                                if (uVarE != null) {
                                    str15 = null;
                                } else {
                                    str15 = null;
                                }
                                h0Var = new h0(z46, str15 == null ? str3 : str15);
                            } else {
                                h0Var = g0.f75525a;
                            }
                            i0 i0Var2 = h0Var;
                            bool = restaurant2.hideAdditionalOptions;
                            bool2 = Boolean.TRUE;
                            if (Intrinsics.e(bool, bool2)) {
                                z12 = false;
                            } else {
                                z12 = false;
                            }
                            z13 = this.C;
                            if (Intrinsics.e(restaurant2.hideAdditionalOptions, bool2)) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            Set set3 = g.f75432a;
                            Iterable iterable3 = restaurant2.attributes;
                            if (iterable3 == null) {
                            }
                            arrayList = new ArrayList();
                            it = iterable3.iterator();
                            while (it.hasNext()) {
                                RestAttributes restAttributes2 = (RestAttributes) it.next();
                                set = g.f75432a;
                                type = restAttributes2.getType();
                                boolean z47 = z13;
                                if (type == null) {
                                    str25 = str3;
                                } else {
                                    str25 = type;
                                }
                                if (set.contains(str25)) {
                                    eVar2 = null;
                                } else {
                                    if (StringsKt.T(iconImg)) {
                                    }
                                    if (iconImg == null) {
                                        eVar2 = null;
                                    } else {
                                        eVar2 = new in.swiggy.android.widget.menu.header.compose.kit.e(iconImg, null, MenuHeaderBadgeStyle.RestaurantAttribute);
                                    }
                                }
                                if (eVar2 != null) {
                                    arrayList.add(eVar2);
                                }
                                it = it;
                                z13 = z47;
                            }
                            boolean z48 = z13;
                            badges = restaurant2.restaurantBadges;
                            if (badges != null) {
                                imageBadges = badges.getImageBadges();
                            } else {
                                imageBadges = null;
                            }
                            if (imageBadges == null) {
                            }
                            arrayList2 = new ArrayList();
                            it2 = imageBadges.iterator();
                            while (it2.hasNext()) {
                                imageBadge = (ImageBadge) it2.next();
                                imageId = imageBadge.getImageId();
                                if (imageId == null) {
                                    eVar = null;
                                } else {
                                    if (StringsKt.T(imageId)) {
                                    }
                                    if (imageId == null) {
                                        eVar = null;
                                    } else {
                                        eVar = new in.swiggy.android.widget.menu.header.compose.kit.e(imageId, imageBadge.getImageDesc(), MenuHeaderBadgeStyle.Image);
                                    }
                                }
                                if (eVar != null) {
                                    arrayList2.add(eVar);
                                }
                                it2 = it2;
                                str5 = str5;
                            }
                            String str34 = str5;
                            List listW1 = CollectionsKt.w0(CollectionsKt.j0(arrayList2, arrayList), 2);
                            list = restaurant2.widgetBadges;
                            if (list != null) {
                                z15 = true;
                            } else {
                                z15 = true;
                            }
                            List list6 = this.w;
                            arrayList3 = new ArrayList(b0.q(list6, 10));
                            it3 = list6.iterator();
                            i3 = 0;
                            while (it3.hasNext()) {
                                next = it3.next();
                                i5 = i3 + 1;
                                if (i3 >= 0) {
                                    a0.p();
                                    throw null;
                                }
                                cVar4 = (in.swiggy.android.tejas.feature.menu.offer.model.c) next;
                                strE = cVar4.a().e();
                                if (StringsKt.T(strE)) {
                                    it4 = it3;
                                    cVar5 = cVar4;
                                    strO = strE;
                                } else {
                                    it4 = it3;
                                    cVar5 = cVar4;
                                    strO = strE;
                                }
                                strK = cVar5.a().k();
                                if (strK == null) {
                                    strK = str3;
                                }
                                arrayList3.add(new g1(strO, strK, kotlinx.coroutines.flow.i.d(((d) this.y.get(i3)).f75413f)));
                                it3 = it4;
                                i3 = i5;
                                mVar2 = mVar2;
                            }
                            m mVar4 = mVar2;
                            list2 = restaurant2.expectationNotifiers;
                            d0Var = list2 == null ? null : null;
                            if (z26) {
                                d0Var2 = d0Var;
                            } else {
                                d0Var2 = null;
                            }
                            in.swiggy.android.widget.menu.header.compose.kit.g gVarC3 = C(fVar2.a().b());
                            in.swiggy.android.widget.menu.header.compose.kit.e0 e0VarW2 = w(restaurant2);
                            if (z27) {
                                e0Var = null;
                            } else {
                                e0Var = null;
                            }
                            helpCardWidget = restaurant2.helpCard;
                            if (helpCardWidget == null) {
                                j0Var = null;
                            } else {
                                if (z26) {
                                }
                                if (helpCardWidget != null) {
                                    String title5 = helpCardWidget.getTitle();
                                    String subTitle5 = helpCardWidget.getSubTitle();
                                    if (subTitle5 == null) {
                                    }
                                    String image2 = helpCardWidget.getImage();
                                    if (image2 == null) {
                                    }
                                    String callImage2 = helpCardWidget.getCallImage();
                                    j0Var = new j0(title5, subTitle5, image2, helpCardWidget.getPhoneNo(), callImage2 == null ? str3 : callImage2);
                                } else {
                                    j0Var = null;
                                }
                            }
                            reviewSummary = restaurant2.reviewSummary;
                            if (reviewSummary == null) {
                                j1Var = null;
                            } else {
                                if (z26) {
                                }
                                if (reviewSummary != null) {
                                    String reviewSummaryTitle3 = reviewSummary.getReviewSummaryTitle();
                                    if (reviewSummaryTitle3 == null) {
                                    }
                                    String reviewSummaryText3 = reviewSummary.getReviewSummaryText();
                                    if (reviewSummaryText3 == null) {
                                    }
                                    String strS2 = s(restaurant2);
                                    boolean zE3 = Intrinsics.e(reviewSummary.getDisableRating(), Boolean.FALSE);
                                    readReviewsCta = restaurant2.readReviewsCta;
                                    if (readReviewsCta != null) {
                                        link = readReviewsCta.getLink();
                                    } else {
                                        link = null;
                                    }
                                    j1Var = new j1(reviewSummaryTitle3, reviewSummaryText3, strS2, zE3, link);
                                } else {
                                    j1Var = null;
                                }
                            }
                            str16 = restaurant2.brandHeaderText;
                            if (restaurant2.q()) {
                            }
                            if (str16 == null) {
                                str17 = str3;
                            } else {
                                str17 = str16;
                            }
                            boolean zE4 = Intrinsics.e(str30, "brand_pages_ftue");
                            str18 = restaurant2.contentDescription;
                            if (str18 == null) {
                                str19 = str3;
                            } else {
                                str19 = str18;
                            }
                            boolean z49 = !z26;
                            if (Intrinsics.e(restaurant2.hideGroupOrder, Boolean.TRUE)) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            MenuHeaderToolbarContentTone menuHeaderToolbarContentToneA2 = A(restaurant2, zN, z49, z16);
                            restaurantSla2 = restaurant2.sla;
                            if (restaurantSla2 != null) {
                                str20 = restaurantSla2.lastMileDistanceString;
                            } else {
                                str20 = null;
                            }
                            if (str20 == null) {
                                str21 = str3;
                            } else {
                                str21 = str20;
                            }
                            boolean z410 = !restaurant2.hideRatings;
                            str22 = restaurant2.externalRatingsImageUrl;
                            if (str22 == null) {
                                str23 = str3;
                            } else {
                                str23 = str22;
                            }
                            in.swiggy.android.widget.menu.header.compose.kit.g gVarC4 = C(fVar2.a().c());
                            if (h1Var2 != null) {
                                str24 = h1Var2.f75533e;
                            } else {
                                str24 = null;
                            }
                            if (str24 != null) {
                                z17 = true;
                            } else {
                                z17 = true;
                            }
                            k1VarZ = z(restaurant2, z27, !z17, x.U(new ViewType[]{null, ViewType.VIEW_TYPE_INVALID}).contains(fVar2.a().f()));
                            if (z26) {
                                k1Var = k1VarZ;
                            } else {
                                k1Var = null;
                            }
                            if (StringsKt.T(str2)) {
                                z18 = false;
                            } else {
                                z18 = false;
                            }
                            i1VarY = y(restaurant2, z18);
                            if (z26) {
                                i1Var = i1VarY;
                            } else {
                                i1Var = null;
                            }
                            if (z28) {
                                menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header3;
                            } else {
                                menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header4;
                            }
                            MenuHeaderRestaurantTitleStyle menuHeaderRestaurantTitleStyle3 = menuHeaderRestaurantTitleStyle;
                            if (z28) {
                                i4 = 6;
                            } else {
                                i4 = 0;
                            }
                            q0 q0VarA2 = kotlinx.coroutines.flow.i.a(new n1(widgetId, new k2(1.0f), l2.b, new m1(str34, strA, str2, z40, "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/menu_header_rain_animation.lottie", h1Var2, z8, str7, str9, str, str10, z9, z10, str11, str13, menuHeaderPresentation3, str14, z11, e1Var, i0Var2, z12, z48, z14, z34, z30, z31, listW1, z15, arrayList3, l1Var2, d0Var2, gVarC3, e0Var, j0Var, j1Var, zN, str17, zE4, str19, z28, cVar6, menuHeaderToolbarContentToneA2, c0Var2, str21, z410, str23, gVarC4, k1Var, i1Var, 3, menuHeaderRestaurantTitleStyle3, (Map) this.H.getF87262a(), i4, new b(this, 2))));
                            this.I = q0VarA2;
                            this.J = kotlinx.coroutines.flow.i.d(q0VarA2);
                        }
                        str3 = "";
                        linearGradient = null;
                        if (aVarB == null) {
                        }
                        if (z28) {
                            menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Toing;
                        } else if (zT) {
                            menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Image;
                        } else {
                            orderabilityCommunication = restaurant.orderabilityCommunication;
                            if (orderabilityCommunication == null) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Rain;
                            } else {
                                menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Default;
                            }
                        }
                        if (z28) {
                            cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, "#4D02060C", 1.0f, null, null, null, false, 120);
                        } else if (!z3) {
                            if (z3) {
                                if (z3) {
                                }
                                cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                            } else {
                                if (restaurantBackgroundOverlay == null) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    if (z3) {
                                    }
                                    cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                                } else {
                                    if (z3) {
                                    }
                                    cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                                }
                            }
                        } else if (z3) {
                            if (z3) {
                            }
                            cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                        } else {
                            if (restaurantBackgroundOverlay == null) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                if (z3) {
                                }
                                cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                            } else {
                                if (z3) {
                                }
                                cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                            }
                        }
                        in.swiggy.android.widget.menu.header.compose.kit.c cVar7 = cVar2;
                        restaurantSla = restaurant2.sla;
                        if (restaurantSla != null) {
                            iconType = restaurantSla.iconType;
                        } else {
                            iconType = null;
                        }
                        if (iconType == IconType.ICON_TYPE_EXPRESS) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (restaurant2.t()) {
                            menuHeaderSlaStyle = MenuHeaderSlaStyle.OneBlackExpress;
                        } else if (z6) {
                            menuHeaderSlaStyle = MenuHeaderSlaStyle.Express;
                        } else {
                            menuHeaderSlaStyle = MenuHeaderSlaStyle.Regular;
                        }
                        if (restaurant2.t()) {
                            str4 = "secondary_one_blck";
                        } else if (z26) {
                            str4 = "text_color_low_emphasis";
                        } else {
                            str4 = "text_color_highest_emphasis";
                        }
                        c0Var = new c0(menuHeaderSlaStyle, str4);
                        String str35 = (String) map.get(q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class));
                        if (str35 == null) {
                        }
                        boolean zN2 = CollectionsKt.N(x.U(new String[]{"brand_pages", "brand_pages_ftue"}), str35);
                        String widgetId2 = fVar2.getWidgetId();
                        if (StringsKt.T(widgetId2)) {
                        }
                        if (widgetId2 == null) {
                        }
                        str5 = restaurant2.mId;
                        if (str5 == null) {
                        }
                        String strA2 = fVar2.a().a();
                        z7 = z6;
                        orderabilityCommunication2 = restaurant2.orderabilityCommunication;
                        if (orderabilityCommunication2 != null) {
                            c0Var2 = c0Var;
                            if (orderabilityCommunication2.isRainNudge()) {
                            }
                            if (fVar2.a().f() != ViewType.VIEW_TYPE_TOING) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            str6 = restaurant2.mLogo;
                            if (str6 == null) {
                                str7 = str3;
                            } else {
                                str7 = str6;
                            }
                            str8 = restaurant2.mName;
                            if (str8 == null) {
                                str9 = str3;
                            } else {
                                str9 = str8;
                            }
                            strB = restaurant2.b();
                            if (strB == null) {
                                str10 = str3;
                            } else {
                                str10 = strB;
                            }
                            if (z7) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            if (l1Var2 == null) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            strL = restaurant2.l();
                            if (strL == null) {
                                str11 = str3;
                            } else {
                                str11 = strL;
                            }
                            str12 = restaurant2.mTotalRatingsString;
                            if (str12 == null) {
                                str13 = str3;
                            } else {
                                str13 = str12;
                            }
                            if (z26) {
                                menuHeaderPresentation = MenuHeaderPresentation.LegacyV4;
                            } else {
                                menuHeaderPresentation = MenuHeaderPresentation.Modern;
                            }
                            MenuHeaderPresentation menuHeaderPresentation4 = menuHeaderPresentation;
                            strArr = restaurant2.mCuisinesList;
                            if (strArr != null) {
                                strF2 = x.F(strArr, null, 39);
                            } else {
                                strF2 = null;
                            }
                            if (strF2 == null) {
                                str14 = str3;
                            } else {
                                str14 = strF2;
                            }
                            if (z26) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            e1 e1VarX3 = x(restaurant2);
                            if (z26) {
                                e1Var = null;
                            } else {
                                e1Var = null;
                            }
                            if (z27) {
                                String str36 = (String) aVar9.f84374c.b;
                                h0Var = new f0(str36 == null ? str3 : str36, aVar9.f84373a.b);
                            } else if (z32) {
                                boolean z411 = aVar9.f84380i;
                                uVarE = mVar2.e();
                                if (uVarE != null) {
                                    str15 = null;
                                } else {
                                    str15 = null;
                                }
                                h0Var = new h0(z411, str15 == null ? str3 : str15);
                            } else {
                                h0Var = g0.f75525a;
                            }
                            i0 i0Var3 = h0Var;
                            bool = restaurant2.hideAdditionalOptions;
                            bool2 = Boolean.TRUE;
                            if (Intrinsics.e(bool, bool2)) {
                                z12 = false;
                            } else {
                                z12 = false;
                            }
                            z13 = this.C;
                            if (Intrinsics.e(restaurant2.hideAdditionalOptions, bool2)) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            Set set4 = g.f75432a;
                            Iterable iterable4 = restaurant2.attributes;
                            if (iterable4 == null) {
                            }
                            arrayList = new ArrayList();
                            it = iterable4.iterator();
                            while (it.hasNext()) {
                                RestAttributes restAttributes3 = (RestAttributes) it.next();
                                set = g.f75432a;
                                type = restAttributes3.getType();
                                boolean z412 = z13;
                                if (type == null) {
                                    str25 = str3;
                                } else {
                                    str25 = type;
                                }
                                if (set.contains(str25)) {
                                    eVar2 = null;
                                } else {
                                    if (StringsKt.T(iconImg)) {
                                    }
                                    if (iconImg == null) {
                                        eVar2 = null;
                                    } else {
                                        eVar2 = new in.swiggy.android.widget.menu.header.compose.kit.e(iconImg, null, MenuHeaderBadgeStyle.RestaurantAttribute);
                                    }
                                }
                                if (eVar2 != null) {
                                    arrayList.add(eVar2);
                                }
                                it = it;
                                z13 = z412;
                            }
                            boolean z413 = z13;
                            badges = restaurant2.restaurantBadges;
                            if (badges != null) {
                                imageBadges = badges.getImageBadges();
                            } else {
                                imageBadges = null;
                            }
                            if (imageBadges == null) {
                            }
                            arrayList2 = new ArrayList();
                            it2 = imageBadges.iterator();
                            while (it2.hasNext()) {
                                imageBadge = (ImageBadge) it2.next();
                                imageId = imageBadge.getImageId();
                                if (imageId == null) {
                                    eVar = null;
                                } else {
                                    if (StringsKt.T(imageId)) {
                                    }
                                    if (imageId == null) {
                                        eVar = null;
                                    } else {
                                        eVar = new in.swiggy.android.widget.menu.header.compose.kit.e(imageId, imageBadge.getImageDesc(), MenuHeaderBadgeStyle.Image);
                                    }
                                }
                                if (eVar != null) {
                                    arrayList2.add(eVar);
                                }
                                it2 = it2;
                                str5 = str5;
                            }
                            String str37 = str5;
                            List listW2 = CollectionsKt.w0(CollectionsKt.j0(arrayList2, arrayList), 2);
                            list = restaurant2.widgetBadges;
                            if (list != null) {
                                z15 = true;
                            } else {
                                z15 = true;
                            }
                            List list7 = this.w;
                            arrayList3 = new ArrayList(b0.q(list7, 10));
                            it3 = list7.iterator();
                            i3 = 0;
                            while (it3.hasNext()) {
                                next = it3.next();
                                i5 = i3 + 1;
                                if (i3 >= 0) {
                                    a0.p();
                                    throw null;
                                }
                                cVar4 = (in.swiggy.android.tejas.feature.menu.offer.model.c) next;
                                strE = cVar4.a().e();
                                if (StringsKt.T(strE)) {
                                    it4 = it3;
                                    cVar5 = cVar4;
                                    strO = strE;
                                } else {
                                    it4 = it3;
                                    cVar5 = cVar4;
                                    strO = strE;
                                }
                                strK = cVar5.a().k();
                                if (strK == null) {
                                    strK = str3;
                                }
                                arrayList3.add(new g1(strO, strK, kotlinx.coroutines.flow.i.d(((d) this.y.get(i3)).f75413f)));
                                it3 = it4;
                                i3 = i5;
                                mVar2 = mVar2;
                            }
                            m mVar5 = mVar2;
                            list2 = restaurant2.expectationNotifiers;
                            if (list2 == null) {
                            }
                            if (z26) {
                                d0Var2 = d0Var;
                            } else {
                                d0Var2 = null;
                            }
                            in.swiggy.android.widget.menu.header.compose.kit.g gVarC5 = C(fVar2.a().b());
                            in.swiggy.android.widget.menu.header.compose.kit.e0 e0VarW3 = w(restaurant2);
                            if (z27) {
                                e0Var = null;
                            } else {
                                e0Var = null;
                            }
                            helpCardWidget = restaurant2.helpCard;
                            if (helpCardWidget == null) {
                                j0Var = null;
                            } else {
                                if (z26) {
                                }
                                if (helpCardWidget != null) {
                                    String title6 = helpCardWidget.getTitle();
                                    String subTitle6 = helpCardWidget.getSubTitle();
                                    if (subTitle6 == null) {
                                    }
                                    String image3 = helpCardWidget.getImage();
                                    if (image3 == null) {
                                    }
                                    String callImage3 = helpCardWidget.getCallImage();
                                    j0Var = new j0(title6, subTitle6, image3, helpCardWidget.getPhoneNo(), callImage3 == null ? str3 : callImage3);
                                } else {
                                    j0Var = null;
                                }
                            }
                            reviewSummary = restaurant2.reviewSummary;
                            if (reviewSummary == null) {
                                j1Var = null;
                            } else {
                                if (z26) {
                                }
                                if (reviewSummary != null) {
                                    String reviewSummaryTitle4 = reviewSummary.getReviewSummaryTitle();
                                    if (reviewSummaryTitle4 == null) {
                                    }
                                    String reviewSummaryText4 = reviewSummary.getReviewSummaryText();
                                    if (reviewSummaryText4 == null) {
                                    }
                                    String strS3 = s(restaurant2);
                                    boolean zE5 = Intrinsics.e(reviewSummary.getDisableRating(), Boolean.FALSE);
                                    readReviewsCta = restaurant2.readReviewsCta;
                                    if (readReviewsCta != null) {
                                        link = readReviewsCta.getLink();
                                    } else {
                                        link = null;
                                    }
                                    j1Var = new j1(reviewSummaryTitle4, reviewSummaryText4, strS3, zE5, link);
                                } else {
                                    j1Var = null;
                                }
                            }
                            str16 = restaurant2.brandHeaderText;
                            if (restaurant2.q()) {
                            }
                            if (str16 == null) {
                                str17 = str3;
                            } else {
                                str17 = str16;
                            }
                            boolean zE6 = Intrinsics.e(str35, "brand_pages_ftue");
                            str18 = restaurant2.contentDescription;
                            if (str18 == null) {
                                str19 = str3;
                            } else {
                                str19 = str18;
                            }
                            boolean z414 = !z26;
                            if (Intrinsics.e(restaurant2.hideGroupOrder, Boolean.TRUE)) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            MenuHeaderToolbarContentTone menuHeaderToolbarContentToneA3 = A(restaurant2, zN2, z414, z16);
                            restaurantSla2 = restaurant2.sla;
                            if (restaurantSla2 != null) {
                                str20 = restaurantSla2.lastMileDistanceString;
                            } else {
                                str20 = null;
                            }
                            if (str20 == null) {
                                str21 = str3;
                            } else {
                                str21 = str20;
                            }
                            boolean z415 = !restaurant2.hideRatings;
                            str22 = restaurant2.externalRatingsImageUrl;
                            if (str22 == null) {
                                str23 = str3;
                            } else {
                                str23 = str22;
                            }
                            in.swiggy.android.widget.menu.header.compose.kit.g gVarC6 = C(fVar2.a().c());
                            if (h1Var2 != null) {
                                str24 = h1Var2.f75533e;
                            } else {
                                str24 = null;
                            }
                            if (str24 != null) {
                                z17 = true;
                            } else {
                                z17 = true;
                            }
                            k1VarZ = z(restaurant2, z27, !z17, x.U(new ViewType[]{null, ViewType.VIEW_TYPE_INVALID}).contains(fVar2.a().f()));
                            if (z26) {
                                k1Var = k1VarZ;
                            } else {
                                k1Var = null;
                            }
                            if (StringsKt.T(str2)) {
                                z18 = false;
                            } else {
                                z18 = false;
                            }
                            i1VarY = y(restaurant2, z18);
                            if (z26) {
                                i1Var = i1VarY;
                            } else {
                                i1Var = null;
                            }
                            if (z28) {
                                menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header3;
                            } else {
                                menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header4;
                            }
                            MenuHeaderRestaurantTitleStyle menuHeaderRestaurantTitleStyle4 = menuHeaderRestaurantTitleStyle;
                            if (z28) {
                                i4 = 6;
                            } else {
                                i4 = 0;
                            }
                            q0 q0VarA3 = kotlinx.coroutines.flow.i.a(new n1(widgetId2, new k2(1.0f), l2.b, new m1(str37, strA2, str2, z40, "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/menu_header_rain_animation.lottie", h1Var2, z8, str7, str9, str, str10, z9, z10, str11, str13, menuHeaderPresentation4, str14, z11, e1Var, i0Var3, z12, z413, z14, z34, z30, z31, listW2, z15, arrayList3, l1Var2, d0Var2, gVarC5, e0Var, j0Var, j1Var, zN2, str17, zE6, str19, z28, cVar7, menuHeaderToolbarContentToneA3, c0Var2, str21, z415, str23, gVarC6, k1Var, i1Var, 3, menuHeaderRestaurantTitleStyle4, (Map) this.H.getF87262a(), i4, new b(this, 2))));
                            this.I = q0VarA3;
                            this.J = kotlinx.coroutines.flow.i.d(q0VarA3);
                        }
                        c0Var2 = c0Var;
                        if (fVar2.a().f() != ViewType.VIEW_TYPE_TOING) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        str6 = restaurant2.mLogo;
                        if (str6 == null) {
                            str7 = str3;
                        } else {
                            str7 = str6;
                        }
                        str8 = restaurant2.mName;
                        if (str8 == null) {
                            str9 = str3;
                        } else {
                            str9 = str8;
                        }
                        strB = restaurant2.b();
                        if (strB == null) {
                            str10 = str3;
                        } else {
                            str10 = strB;
                        }
                        if (z7) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        if (l1Var2 == null) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        strL = restaurant2.l();
                        if (strL == null) {
                            str11 = str3;
                        } else {
                            str11 = strL;
                        }
                        str12 = restaurant2.mTotalRatingsString;
                        if (str12 == null) {
                            str13 = str3;
                        } else {
                            str13 = str12;
                        }
                        if (z26) {
                            menuHeaderPresentation = MenuHeaderPresentation.LegacyV4;
                        } else {
                            menuHeaderPresentation = MenuHeaderPresentation.Modern;
                        }
                        MenuHeaderPresentation menuHeaderPresentation5 = menuHeaderPresentation;
                        strArr = restaurant2.mCuisinesList;
                        if (strArr != null) {
                            strF2 = x.F(strArr, null, 39);
                        } else {
                            strF2 = null;
                        }
                        if (strF2 == null) {
                            str14 = str3;
                        } else {
                            str14 = strF2;
                        }
                        if (z26) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        e1 e1VarX4 = x(restaurant2);
                        if (z26) {
                            e1Var = null;
                        } else {
                            e1Var = null;
                        }
                        if (z27) {
                            String str38 = (String) aVar9.f84374c.b;
                            h0Var = new f0(str38 == null ? str3 : str38, aVar9.f84373a.b);
                        } else if (z32) {
                            boolean z416 = aVar9.f84380i;
                            uVarE = mVar2.e();
                            if (uVarE != null) {
                                str15 = null;
                            } else {
                                str15 = null;
                            }
                            h0Var = new h0(z416, str15 == null ? str3 : str15);
                        } else {
                            h0Var = g0.f75525a;
                        }
                        i0 i0Var4 = h0Var;
                        bool = restaurant2.hideAdditionalOptions;
                        bool2 = Boolean.TRUE;
                        if (Intrinsics.e(bool, bool2)) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        z13 = this.C;
                        if (Intrinsics.e(restaurant2.hideAdditionalOptions, bool2)) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        Set set5 = g.f75432a;
                        Iterable iterable5 = restaurant2.attributes;
                        if (iterable5 == null) {
                        }
                        arrayList = new ArrayList();
                        it = iterable5.iterator();
                        while (it.hasNext()) {
                            RestAttributes restAttributes4 = (RestAttributes) it.next();
                            set = g.f75432a;
                            type = restAttributes4.getType();
                            boolean z417 = z13;
                            if (type == null) {
                                str25 = str3;
                            } else {
                                str25 = type;
                            }
                            if (set.contains(str25)) {
                                eVar2 = null;
                            } else {
                                if (StringsKt.T(iconImg)) {
                                }
                                if (iconImg == null) {
                                    eVar2 = null;
                                } else {
                                    eVar2 = new in.swiggy.android.widget.menu.header.compose.kit.e(iconImg, null, MenuHeaderBadgeStyle.RestaurantAttribute);
                                }
                            }
                            if (eVar2 != null) {
                                arrayList.add(eVar2);
                            }
                            it = it;
                            z13 = z417;
                        }
                        boolean z418 = z13;
                        badges = restaurant2.restaurantBadges;
                        if (badges != null) {
                            imageBadges = badges.getImageBadges();
                        } else {
                            imageBadges = null;
                        }
                        if (imageBadges == null) {
                        }
                        arrayList2 = new ArrayList();
                        it2 = imageBadges.iterator();
                        while (it2.hasNext()) {
                            imageBadge = (ImageBadge) it2.next();
                            imageId = imageBadge.getImageId();
                            if (imageId == null) {
                                eVar = null;
                            } else {
                                if (StringsKt.T(imageId)) {
                                }
                                if (imageId == null) {
                                    eVar = null;
                                } else {
                                    eVar = new in.swiggy.android.widget.menu.header.compose.kit.e(imageId, imageBadge.getImageDesc(), MenuHeaderBadgeStyle.Image);
                                }
                            }
                            if (eVar != null) {
                                arrayList2.add(eVar);
                            }
                            it2 = it2;
                            str5 = str5;
                        }
                        String str39 = str5;
                        List listW3 = CollectionsKt.w0(CollectionsKt.j0(arrayList2, arrayList), 2);
                        list = restaurant2.widgetBadges;
                        if (list != null) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        List list8 = this.w;
                        arrayList3 = new ArrayList(b0.q(list8, 10));
                        it3 = list8.iterator();
                        i3 = 0;
                        while (it3.hasNext()) {
                            next = it3.next();
                            i5 = i3 + 1;
                            if (i3 >= 0) {
                                a0.p();
                                throw null;
                            }
                            cVar4 = (in.swiggy.android.tejas.feature.menu.offer.model.c) next;
                            strE = cVar4.a().e();
                            if (StringsKt.T(strE)) {
                                it4 = it3;
                                cVar5 = cVar4;
                                strO = strE;
                            } else {
                                it4 = it3;
                                cVar5 = cVar4;
                                strO = strE;
                            }
                            strK = cVar5.a().k();
                            if (strK == null) {
                                strK = str3;
                            }
                            arrayList3.add(new g1(strO, strK, kotlinx.coroutines.flow.i.d(((d) this.y.get(i3)).f75413f)));
                            it3 = it4;
                            i3 = i5;
                            mVar2 = mVar2;
                        }
                        m mVar6 = mVar2;
                        list2 = restaurant2.expectationNotifiers;
                        if (list2 == null) {
                        }
                        if (z26) {
                            d0Var2 = d0Var;
                        } else {
                            d0Var2 = null;
                        }
                        in.swiggy.android.widget.menu.header.compose.kit.g gVarC7 = C(fVar2.a().b());
                        in.swiggy.android.widget.menu.header.compose.kit.e0 e0VarW4 = w(restaurant2);
                        if (z27) {
                            e0Var = null;
                        } else {
                            e0Var = null;
                        }
                        helpCardWidget = restaurant2.helpCard;
                        if (helpCardWidget == null) {
                            j0Var = null;
                        } else {
                            if (z26) {
                            }
                            if (helpCardWidget != null) {
                                String title7 = helpCardWidget.getTitle();
                                String subTitle7 = helpCardWidget.getSubTitle();
                                if (subTitle7 == null) {
                                }
                                String image4 = helpCardWidget.getImage();
                                if (image4 == null) {
                                }
                                String callImage4 = helpCardWidget.getCallImage();
                                j0Var = new j0(title7, subTitle7, image4, helpCardWidget.getPhoneNo(), callImage4 == null ? str3 : callImage4);
                            } else {
                                j0Var = null;
                            }
                        }
                        reviewSummary = restaurant2.reviewSummary;
                        if (reviewSummary == null) {
                            j1Var = null;
                        } else {
                            if (z26) {
                            }
                            if (reviewSummary != null) {
                                String reviewSummaryTitle5 = reviewSummary.getReviewSummaryTitle();
                                if (reviewSummaryTitle5 == null) {
                                }
                                String reviewSummaryText5 = reviewSummary.getReviewSummaryText();
                                if (reviewSummaryText5 == null) {
                                }
                                String strS4 = s(restaurant2);
                                boolean zE7 = Intrinsics.e(reviewSummary.getDisableRating(), Boolean.FALSE);
                                readReviewsCta = restaurant2.readReviewsCta;
                                if (readReviewsCta != null) {
                                    link = readReviewsCta.getLink();
                                } else {
                                    link = null;
                                }
                                j1Var = new j1(reviewSummaryTitle5, reviewSummaryText5, strS4, zE7, link);
                            } else {
                                j1Var = null;
                            }
                        }
                        str16 = restaurant2.brandHeaderText;
                        if (restaurant2.q()) {
                        }
                        if (str16 == null) {
                            str17 = str3;
                        } else {
                            str17 = str16;
                        }
                        boolean zE8 = Intrinsics.e(str35, "brand_pages_ftue");
                        str18 = restaurant2.contentDescription;
                        if (str18 == null) {
                            str19 = str3;
                        } else {
                            str19 = str18;
                        }
                        boolean z419 = !z26;
                        if (Intrinsics.e(restaurant2.hideGroupOrder, Boolean.TRUE)) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        MenuHeaderToolbarContentTone menuHeaderToolbarContentToneA4 = A(restaurant2, zN2, z419, z16);
                        restaurantSla2 = restaurant2.sla;
                        if (restaurantSla2 != null) {
                            str20 = restaurantSla2.lastMileDistanceString;
                        } else {
                            str20 = null;
                        }
                        if (str20 == null) {
                            str21 = str3;
                        } else {
                            str21 = str20;
                        }
                        boolean z4110 = !restaurant2.hideRatings;
                        str22 = restaurant2.externalRatingsImageUrl;
                        if (str22 == null) {
                            str23 = str3;
                        } else {
                            str23 = str22;
                        }
                        in.swiggy.android.widget.menu.header.compose.kit.g gVarC8 = C(fVar2.a().c());
                        if (h1Var2 != null) {
                            str24 = h1Var2.f75533e;
                        } else {
                            str24 = null;
                        }
                        if (str24 != null) {
                            z17 = true;
                        } else {
                            z17 = true;
                        }
                        k1VarZ = z(restaurant2, z27, !z17, x.U(new ViewType[]{null, ViewType.VIEW_TYPE_INVALID}).contains(fVar2.a().f()));
                        if (z26) {
                            k1Var = k1VarZ;
                        } else {
                            k1Var = null;
                        }
                        if (StringsKt.T(str2)) {
                            z18 = false;
                        } else {
                            z18 = false;
                        }
                        i1VarY = y(restaurant2, z18);
                        if (z26) {
                            i1Var = i1VarY;
                        } else {
                            i1Var = null;
                        }
                        if (z28) {
                            menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header3;
                        } else {
                            menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header4;
                        }
                        MenuHeaderRestaurantTitleStyle menuHeaderRestaurantTitleStyle5 = menuHeaderRestaurantTitleStyle;
                        if (z28) {
                            i4 = 6;
                        } else {
                            i4 = 0;
                        }
                        q0 q0VarA4 = kotlinx.coroutines.flow.i.a(new n1(widgetId2, new k2(1.0f), l2.b, new m1(str39, strA2, str2, z40, "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/menu_header_rain_animation.lottie", h1Var2, z8, str7, str9, str, str10, z9, z10, str11, str13, menuHeaderPresentation5, str14, z11, e1Var, i0Var4, z12, z418, z14, z34, z30, z31, listW3, z15, arrayList3, l1Var2, d0Var2, gVarC7, e0Var, j0Var, j1Var, zN2, str17, zE8, str19, z28, cVar7, menuHeaderToolbarContentToneA4, c0Var2, str21, z4110, str23, gVarC8, k1Var, i1Var, 3, menuHeaderRestaurantTitleStyle5, (Map) this.H.getF87262a(), i4, new b(this, 2))));
                        this.I = q0VarA4;
                        this.J = kotlinx.coroutines.flow.i.d(q0VarA4);
                    }
                    string = kVar2.getString(i.menu_header_restaurant_temporarily_unserviceable);
                } else {
                    string = kVar2.getString(i.menu_header_restaurant_closed);
                }
            }
            str = "";
            if (z28) {
                Iterable iterable6 = restaurant2.mediaItems;
                if (iterable6 == null) {
                }
                arrayList4 = new ArrayList();
                while (r1.hasNext()) {
                    if (obj instanceof MediaItem.ImageMediaItem) {
                        arrayList4.add(obj);
                    }
                }
                imageMediaItem = (MediaItem.ImageMediaItem) CollectionsKt.firstOrNull(arrayList4);
                if (imageMediaItem != null) {
                    assetId = imageMediaItem.getAssetId();
                } else {
                    assetId = null;
                }
                if (assetId == null) {
                    str2 = "";
                } else {
                    str2 = assetId;
                }
            } else {
                assetId = restaurant2.backgroundImage;
                if (assetId == null) {
                    str2 = "";
                } else {
                    str2 = assetId;
                }
            }
            restaurant = this.u;
            z3 = this.b;
            aVarB = fVar2.a().b();
            zT = StringsKt.T(str2);
            boolean z310 = !zT;
            restaurantBackgroundOverlay = restaurant.restaurantBackgroundOverlay;
            if (restaurantBackgroundOverlay == null) {
                str3 = "";
                linearGradient = null;
            } else {
                str3 = "";
                linearGradient = null;
            }
            if (aVarB == null) {
            }
            if (z28) {
                menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Toing;
            } else if (zT) {
                menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Image;
            } else {
                orderabilityCommunication = restaurant.orderabilityCommunication;
                if (orderabilityCommunication == null) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if (z4) {
                    menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Rain;
                } else {
                    menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Default;
                }
            }
            if (z28) {
                cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, "#4D02060C", 1.0f, null, null, null, false, 120);
            } else if (!z3) {
                if (z3) {
                    if (z3) {
                    }
                    cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                } else {
                    if (restaurantBackgroundOverlay == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        if (z3) {
                        }
                        cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                    } else {
                        if (z3) {
                        }
                        cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                    }
                }
            } else if (z3) {
                if (z3) {
                }
                cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
            } else {
                if (restaurantBackgroundOverlay == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (z5) {
                    if (z3) {
                    }
                    cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                } else {
                    if (z3) {
                    }
                    cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                }
            }
            in.swiggy.android.widget.menu.header.compose.kit.c cVar8 = cVar2;
            restaurantSla = restaurant2.sla;
            if (restaurantSla != null) {
                iconType = restaurantSla.iconType;
            } else {
                iconType = null;
            }
            if (iconType == IconType.ICON_TYPE_EXPRESS) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (restaurant2.t()) {
                menuHeaderSlaStyle = MenuHeaderSlaStyle.OneBlackExpress;
            } else if (z6) {
                menuHeaderSlaStyle = MenuHeaderSlaStyle.Express;
            } else {
                menuHeaderSlaStyle = MenuHeaderSlaStyle.Regular;
            }
            if (restaurant2.t()) {
                str4 = "secondary_one_blck";
            } else if (z26) {
                str4 = "text_color_low_emphasis";
            } else {
                str4 = "text_color_highest_emphasis";
            }
            c0Var = new c0(menuHeaderSlaStyle, str4);
            String str310 = (String) map.get(q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class));
            if (str310 == null) {
            }
            boolean zN3 = CollectionsKt.N(x.U(new String[]{"brand_pages", "brand_pages_ftue"}), str310);
            String widgetId3 = fVar2.getWidgetId();
            if (StringsKt.T(widgetId3)) {
            }
            if (widgetId3 == null) {
            }
            str5 = restaurant2.mId;
            if (str5 == null) {
            }
            String strA3 = fVar2.a().a();
            z7 = z6;
            orderabilityCommunication2 = restaurant2.orderabilityCommunication;
            if (orderabilityCommunication2 != null) {
                c0Var2 = c0Var;
                if (orderabilityCommunication2.isRainNudge()) {
                }
                if (fVar2.a().f() != ViewType.VIEW_TYPE_TOING) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                str6 = restaurant2.mLogo;
                if (str6 == null) {
                    str7 = str3;
                } else {
                    str7 = str6;
                }
                str8 = restaurant2.mName;
                if (str8 == null) {
                    str9 = str3;
                } else {
                    str9 = str8;
                }
                strB = restaurant2.b();
                if (strB == null) {
                    str10 = str3;
                } else {
                    str10 = strB;
                }
                if (z7) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (l1Var2 == null) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                strL = restaurant2.l();
                if (strL == null) {
                    str11 = str3;
                } else {
                    str11 = strL;
                }
                str12 = restaurant2.mTotalRatingsString;
                if (str12 == null) {
                    str13 = str3;
                } else {
                    str13 = str12;
                }
                if (z26) {
                    menuHeaderPresentation = MenuHeaderPresentation.LegacyV4;
                } else {
                    menuHeaderPresentation = MenuHeaderPresentation.Modern;
                }
                MenuHeaderPresentation menuHeaderPresentation6 = menuHeaderPresentation;
                strArr = restaurant2.mCuisinesList;
                if (strArr != null) {
                    strF2 = x.F(strArr, null, 39);
                } else {
                    strF2 = null;
                }
                if (strF2 == null) {
                    str14 = str3;
                } else {
                    str14 = strF2;
                }
                if (z26) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                e1 e1VarX5 = x(restaurant2);
                if (z26) {
                    e1Var = null;
                } else {
                    e1Var = null;
                }
                if (z27) {
                    String str311 = (String) aVar9.f84374c.b;
                    h0Var = new f0(str311 == null ? str3 : str311, aVar9.f84373a.b);
                } else if (z32) {
                    boolean z4111 = aVar9.f84380i;
                    uVarE = mVar2.e();
                    if (uVarE != null) {
                        str15 = null;
                    } else {
                        str15 = null;
                    }
                    h0Var = new h0(z4111, str15 == null ? str3 : str15);
                } else {
                    h0Var = g0.f75525a;
                }
                i0 i0Var5 = h0Var;
                bool = restaurant2.hideAdditionalOptions;
                bool2 = Boolean.TRUE;
                if (Intrinsics.e(bool, bool2)) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                z13 = this.C;
                if (Intrinsics.e(restaurant2.hideAdditionalOptions, bool2)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                Set set6 = g.f75432a;
                Iterable iterable7 = restaurant2.attributes;
                if (iterable7 == null) {
                }
                arrayList = new ArrayList();
                it = iterable7.iterator();
                while (it.hasNext()) {
                    RestAttributes restAttributes5 = (RestAttributes) it.next();
                    set = g.f75432a;
                    type = restAttributes5.getType();
                    boolean z4112 = z13;
                    if (type == null) {
                        str25 = str3;
                    } else {
                        str25 = type;
                    }
                    if (set.contains(str25)) {
                        eVar2 = null;
                    } else {
                        if (StringsKt.T(iconImg)) {
                        }
                        if (iconImg == null) {
                            eVar2 = null;
                        } else {
                            eVar2 = new in.swiggy.android.widget.menu.header.compose.kit.e(iconImg, null, MenuHeaderBadgeStyle.RestaurantAttribute);
                        }
                    }
                    if (eVar2 != null) {
                        arrayList.add(eVar2);
                    }
                    it = it;
                    z13 = z4112;
                }
                boolean z4113 = z13;
                badges = restaurant2.restaurantBadges;
                if (badges != null) {
                    imageBadges = badges.getImageBadges();
                } else {
                    imageBadges = null;
                }
                if (imageBadges == null) {
                }
                arrayList2 = new ArrayList();
                it2 = imageBadges.iterator();
                while (it2.hasNext()) {
                    imageBadge = (ImageBadge) it2.next();
                    imageId = imageBadge.getImageId();
                    if (imageId == null) {
                        eVar = null;
                    } else {
                        if (StringsKt.T(imageId)) {
                        }
                        if (imageId == null) {
                            eVar = null;
                        } else {
                            eVar = new in.swiggy.android.widget.menu.header.compose.kit.e(imageId, imageBadge.getImageDesc(), MenuHeaderBadgeStyle.Image);
                        }
                    }
                    if (eVar != null) {
                        arrayList2.add(eVar);
                    }
                    it2 = it2;
                    str5 = str5;
                }
                String str312 = str5;
                List listW4 = CollectionsKt.w0(CollectionsKt.j0(arrayList2, arrayList), 2);
                list = restaurant2.widgetBadges;
                if (list != null) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                List list9 = this.w;
                arrayList3 = new ArrayList(b0.q(list9, 10));
                it3 = list9.iterator();
                i3 = 0;
                while (it3.hasNext()) {
                    next = it3.next();
                    i5 = i3 + 1;
                    if (i3 >= 0) {
                        a0.p();
                        throw null;
                    }
                    cVar4 = (in.swiggy.android.tejas.feature.menu.offer.model.c) next;
                    strE = cVar4.a().e();
                    if (StringsKt.T(strE)) {
                        it4 = it3;
                        cVar5 = cVar4;
                        strO = strE;
                    } else {
                        it4 = it3;
                        cVar5 = cVar4;
                        strO = strE;
                    }
                    strK = cVar5.a().k();
                    if (strK == null) {
                        strK = str3;
                    }
                    arrayList3.add(new g1(strO, strK, kotlinx.coroutines.flow.i.d(((d) this.y.get(i3)).f75413f)));
                    it3 = it4;
                    i3 = i5;
                    mVar2 = mVar2;
                }
                m mVar7 = mVar2;
                list2 = restaurant2.expectationNotifiers;
                if (list2 == null) {
                }
                if (z26) {
                    d0Var2 = d0Var;
                } else {
                    d0Var2 = null;
                }
                in.swiggy.android.widget.menu.header.compose.kit.g gVarC9 = C(fVar2.a().b());
                in.swiggy.android.widget.menu.header.compose.kit.e0 e0VarW5 = w(restaurant2);
                if (z27) {
                    e0Var = null;
                } else {
                    e0Var = null;
                }
                helpCardWidget = restaurant2.helpCard;
                if (helpCardWidget == null) {
                    j0Var = null;
                } else {
                    if (z26) {
                    }
                    if (helpCardWidget != null) {
                        String title8 = helpCardWidget.getTitle();
                        String subTitle8 = helpCardWidget.getSubTitle();
                        if (subTitle8 == null) {
                        }
                        String image5 = helpCardWidget.getImage();
                        if (image5 == null) {
                        }
                        String callImage5 = helpCardWidget.getCallImage();
                        j0Var = new j0(title8, subTitle8, image5, helpCardWidget.getPhoneNo(), callImage5 == null ? str3 : callImage5);
                    } else {
                        j0Var = null;
                    }
                }
                reviewSummary = restaurant2.reviewSummary;
                if (reviewSummary == null) {
                    j1Var = null;
                } else {
                    if (z26) {
                    }
                    if (reviewSummary != null) {
                        String reviewSummaryTitle6 = reviewSummary.getReviewSummaryTitle();
                        if (reviewSummaryTitle6 == null) {
                        }
                        String reviewSummaryText6 = reviewSummary.getReviewSummaryText();
                        if (reviewSummaryText6 == null) {
                        }
                        String strS5 = s(restaurant2);
                        boolean zE9 = Intrinsics.e(reviewSummary.getDisableRating(), Boolean.FALSE);
                        readReviewsCta = restaurant2.readReviewsCta;
                        if (readReviewsCta != null) {
                            link = readReviewsCta.getLink();
                        } else {
                            link = null;
                        }
                        j1Var = new j1(reviewSummaryTitle6, reviewSummaryText6, strS5, zE9, link);
                    } else {
                        j1Var = null;
                    }
                }
                str16 = restaurant2.brandHeaderText;
                if (restaurant2.q()) {
                }
                if (str16 == null) {
                    str17 = str3;
                } else {
                    str17 = str16;
                }
                boolean zE10 = Intrinsics.e(str310, "brand_pages_ftue");
                str18 = restaurant2.contentDescription;
                if (str18 == null) {
                    str19 = str3;
                } else {
                    str19 = str18;
                }
                boolean z4114 = !z26;
                if (Intrinsics.e(restaurant2.hideGroupOrder, Boolean.TRUE)) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                MenuHeaderToolbarContentTone menuHeaderToolbarContentToneA5 = A(restaurant2, zN3, z4114, z16);
                restaurantSla2 = restaurant2.sla;
                if (restaurantSla2 != null) {
                    str20 = restaurantSla2.lastMileDistanceString;
                } else {
                    str20 = null;
                }
                if (str20 == null) {
                    str21 = str3;
                } else {
                    str21 = str20;
                }
                boolean z4115 = !restaurant2.hideRatings;
                str22 = restaurant2.externalRatingsImageUrl;
                if (str22 == null) {
                    str23 = str3;
                } else {
                    str23 = str22;
                }
                in.swiggy.android.widget.menu.header.compose.kit.g gVarC10 = C(fVar2.a().c());
                if (h1Var2 != null) {
                    str24 = h1Var2.f75533e;
                } else {
                    str24 = null;
                }
                if (str24 != null) {
                    z17 = true;
                } else {
                    z17 = true;
                }
                k1VarZ = z(restaurant2, z27, !z17, x.U(new ViewType[]{null, ViewType.VIEW_TYPE_INVALID}).contains(fVar2.a().f()));
                if (z26) {
                    k1Var = k1VarZ;
                } else {
                    k1Var = null;
                }
                if (StringsKt.T(str2)) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                i1VarY = y(restaurant2, z18);
                if (z26) {
                    i1Var = i1VarY;
                } else {
                    i1Var = null;
                }
                if (z28) {
                    menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header3;
                } else {
                    menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header4;
                }
                MenuHeaderRestaurantTitleStyle menuHeaderRestaurantTitleStyle6 = menuHeaderRestaurantTitleStyle;
                if (z28) {
                    i4 = 6;
                } else {
                    i4 = 0;
                }
                q0 q0VarA5 = kotlinx.coroutines.flow.i.a(new n1(widgetId3, new k2(1.0f), l2.b, new m1(str312, strA3, str2, z40, "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/menu_header_rain_animation.lottie", h1Var2, z8, str7, str9, str, str10, z9, z10, str11, str13, menuHeaderPresentation6, str14, z11, e1Var, i0Var5, z12, z4113, z14, z34, z30, z31, listW4, z15, arrayList3, l1Var2, d0Var2, gVarC9, e0Var, j0Var, j1Var, zN3, str17, zE10, str19, z28, cVar8, menuHeaderToolbarContentToneA5, c0Var2, str21, z4115, str23, gVarC10, k1Var, i1Var, 3, menuHeaderRestaurantTitleStyle6, (Map) this.H.getF87262a(), i4, new b(this, 2))));
                this.I = q0VarA5;
                this.J = kotlinx.coroutines.flow.i.d(q0VarA5);
            }
            c0Var2 = c0Var;
            if (fVar2.a().f() != ViewType.VIEW_TYPE_TOING) {
                z8 = true;
            } else {
                z8 = false;
            }
            str6 = restaurant2.mLogo;
            if (str6 == null) {
                str7 = str3;
            } else {
                str7 = str6;
            }
            str8 = restaurant2.mName;
            if (str8 == null) {
                str9 = str3;
            } else {
                str9 = str8;
            }
            strB = restaurant2.b();
            if (strB == null) {
                str10 = str3;
            } else {
                str10 = strB;
            }
            if (z7) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (l1Var2 == null) {
                z10 = false;
            } else {
                z10 = false;
            }
            strL = restaurant2.l();
            if (strL == null) {
                str11 = str3;
            } else {
                str11 = strL;
            }
            str12 = restaurant2.mTotalRatingsString;
            if (str12 == null) {
                str13 = str3;
            } else {
                str13 = str12;
            }
            if (z26) {
                menuHeaderPresentation = MenuHeaderPresentation.LegacyV4;
            } else {
                menuHeaderPresentation = MenuHeaderPresentation.Modern;
            }
            MenuHeaderPresentation menuHeaderPresentation7 = menuHeaderPresentation;
            strArr = restaurant2.mCuisinesList;
            if (strArr != null) {
                strF2 = x.F(strArr, null, 39);
            } else {
                strF2 = null;
            }
            if (strF2 == null) {
                str14 = str3;
            } else {
                str14 = strF2;
            }
            if (z26) {
                z11 = true;
            } else {
                z11 = true;
            }
            e1 e1VarX6 = x(restaurant2);
            if (z26) {
                e1Var = null;
            } else {
                e1Var = null;
            }
            if (z27) {
                String str313 = (String) aVar9.f84374c.b;
                h0Var = new f0(str313 == null ? str3 : str313, aVar9.f84373a.b);
            } else if (z32) {
                boolean z4116 = aVar9.f84380i;
                uVarE = mVar2.e();
                if (uVarE != null) {
                    str15 = null;
                } else {
                    str15 = null;
                }
                h0Var = new h0(z4116, str15 == null ? str3 : str15);
            } else {
                h0Var = g0.f75525a;
            }
            i0 i0Var6 = h0Var;
            bool = restaurant2.hideAdditionalOptions;
            bool2 = Boolean.TRUE;
            if (Intrinsics.e(bool, bool2)) {
                z12 = false;
            } else {
                z12 = false;
            }
            z13 = this.C;
            if (Intrinsics.e(restaurant2.hideAdditionalOptions, bool2)) {
                z14 = false;
            } else {
                z14 = false;
            }
            Set set7 = g.f75432a;
            Iterable iterable8 = restaurant2.attributes;
            if (iterable8 == null) {
            }
            arrayList = new ArrayList();
            it = iterable8.iterator();
            while (it.hasNext()) {
                RestAttributes restAttributes6 = (RestAttributes) it.next();
                set = g.f75432a;
                type = restAttributes6.getType();
                boolean z4117 = z13;
                if (type == null) {
                    str25 = str3;
                } else {
                    str25 = type;
                }
                if (set.contains(str25)) {
                    eVar2 = null;
                } else {
                    if (StringsKt.T(iconImg)) {
                    }
                    if (iconImg == null) {
                        eVar2 = null;
                    } else {
                        eVar2 = new in.swiggy.android.widget.menu.header.compose.kit.e(iconImg, null, MenuHeaderBadgeStyle.RestaurantAttribute);
                    }
                }
                if (eVar2 != null) {
                    arrayList.add(eVar2);
                }
                it = it;
                z13 = z4117;
            }
            boolean z4118 = z13;
            badges = restaurant2.restaurantBadges;
            if (badges != null) {
                imageBadges = badges.getImageBadges();
            } else {
                imageBadges = null;
            }
            if (imageBadges == null) {
            }
            arrayList2 = new ArrayList();
            it2 = imageBadges.iterator();
            while (it2.hasNext()) {
                imageBadge = (ImageBadge) it2.next();
                imageId = imageBadge.getImageId();
                if (imageId == null) {
                    eVar = null;
                } else {
                    if (StringsKt.T(imageId)) {
                    }
                    if (imageId == null) {
                        eVar = null;
                    } else {
                        eVar = new in.swiggy.android.widget.menu.header.compose.kit.e(imageId, imageBadge.getImageDesc(), MenuHeaderBadgeStyle.Image);
                    }
                }
                if (eVar != null) {
                    arrayList2.add(eVar);
                }
                it2 = it2;
                str5 = str5;
            }
            String str314 = str5;
            List listW5 = CollectionsKt.w0(CollectionsKt.j0(arrayList2, arrayList), 2);
            list = restaurant2.widgetBadges;
            if (list != null) {
                z15 = true;
            } else {
                z15 = true;
            }
            List list10 = this.w;
            arrayList3 = new ArrayList(b0.q(list10, 10));
            it3 = list10.iterator();
            i3 = 0;
            while (it3.hasNext()) {
                next = it3.next();
                i5 = i3 + 1;
                if (i3 >= 0) {
                    a0.p();
                    throw null;
                }
                cVar4 = (in.swiggy.android.tejas.feature.menu.offer.model.c) next;
                strE = cVar4.a().e();
                if (StringsKt.T(strE)) {
                    it4 = it3;
                    cVar5 = cVar4;
                    strO = strE;
                } else {
                    it4 = it3;
                    cVar5 = cVar4;
                    strO = strE;
                }
                strK = cVar5.a().k();
                if (strK == null) {
                    strK = str3;
                }
                arrayList3.add(new g1(strO, strK, kotlinx.coroutines.flow.i.d(((d) this.y.get(i3)).f75413f)));
                it3 = it4;
                i3 = i5;
                mVar2 = mVar2;
            }
            m mVar8 = mVar2;
            list2 = restaurant2.expectationNotifiers;
            if (list2 == null) {
            }
            if (z26) {
                d0Var2 = d0Var;
            } else {
                d0Var2 = null;
            }
            in.swiggy.android.widget.menu.header.compose.kit.g gVarC11 = C(fVar2.a().b());
            in.swiggy.android.widget.menu.header.compose.kit.e0 e0VarW6 = w(restaurant2);
            if (z27) {
                e0Var = null;
            } else {
                e0Var = null;
            }
            helpCardWidget = restaurant2.helpCard;
            if (helpCardWidget == null) {
                j0Var = null;
            } else {
                if (z26) {
                }
                if (helpCardWidget != null) {
                    String title9 = helpCardWidget.getTitle();
                    String subTitle9 = helpCardWidget.getSubTitle();
                    if (subTitle9 == null) {
                    }
                    String image6 = helpCardWidget.getImage();
                    if (image6 == null) {
                    }
                    String callImage6 = helpCardWidget.getCallImage();
                    j0Var = new j0(title9, subTitle9, image6, helpCardWidget.getPhoneNo(), callImage6 == null ? str3 : callImage6);
                } else {
                    j0Var = null;
                }
            }
            reviewSummary = restaurant2.reviewSummary;
            if (reviewSummary == null) {
                j1Var = null;
            } else {
                if (z26) {
                }
                if (reviewSummary != null) {
                    String reviewSummaryTitle7 = reviewSummary.getReviewSummaryTitle();
                    if (reviewSummaryTitle7 == null) {
                    }
                    String reviewSummaryText7 = reviewSummary.getReviewSummaryText();
                    if (reviewSummaryText7 == null) {
                    }
                    String strS6 = s(restaurant2);
                    boolean zE11 = Intrinsics.e(reviewSummary.getDisableRating(), Boolean.FALSE);
                    readReviewsCta = restaurant2.readReviewsCta;
                    if (readReviewsCta != null) {
                        link = readReviewsCta.getLink();
                    } else {
                        link = null;
                    }
                    j1Var = new j1(reviewSummaryTitle7, reviewSummaryText7, strS6, zE11, link);
                } else {
                    j1Var = null;
                }
            }
            str16 = restaurant2.brandHeaderText;
            if (restaurant2.q()) {
            }
            if (str16 == null) {
                str17 = str3;
            } else {
                str17 = str16;
            }
            boolean zE12 = Intrinsics.e(str310, "brand_pages_ftue");
            str18 = restaurant2.contentDescription;
            if (str18 == null) {
                str19 = str3;
            } else {
                str19 = str18;
            }
            boolean z4119 = !z26;
            if (Intrinsics.e(restaurant2.hideGroupOrder, Boolean.TRUE)) {
                z16 = false;
            } else {
                z16 = false;
            }
            MenuHeaderToolbarContentTone menuHeaderToolbarContentToneA6 = A(restaurant2, zN3, z4119, z16);
            restaurantSla2 = restaurant2.sla;
            if (restaurantSla2 != null) {
                str20 = restaurantSla2.lastMileDistanceString;
            } else {
                str20 = null;
            }
            if (str20 == null) {
                str21 = str3;
            } else {
                str21 = str20;
            }
            boolean z41110 = !restaurant2.hideRatings;
            str22 = restaurant2.externalRatingsImageUrl;
            if (str22 == null) {
                str23 = str3;
            } else {
                str23 = str22;
            }
            in.swiggy.android.widget.menu.header.compose.kit.g gVarC12 = C(fVar2.a().c());
            if (h1Var2 != null) {
                str24 = h1Var2.f75533e;
            } else {
                str24 = null;
            }
            if (str24 != null) {
                z17 = true;
            } else {
                z17 = true;
            }
            k1VarZ = z(restaurant2, z27, !z17, x.U(new ViewType[]{null, ViewType.VIEW_TYPE_INVALID}).contains(fVar2.a().f()));
            if (z26) {
                k1Var = k1VarZ;
            } else {
                k1Var = null;
            }
            if (StringsKt.T(str2)) {
                z18 = false;
            } else {
                z18 = false;
            }
            i1VarY = y(restaurant2, z18);
            if (z26) {
                i1Var = i1VarY;
            } else {
                i1Var = null;
            }
            if (z28) {
                menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header3;
            } else {
                menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header4;
            }
            MenuHeaderRestaurantTitleStyle menuHeaderRestaurantTitleStyle7 = menuHeaderRestaurantTitleStyle;
            if (z28) {
                i4 = 6;
            } else {
                i4 = 0;
            }
            q0 q0VarA6 = kotlinx.coroutines.flow.i.a(new n1(widgetId3, new k2(1.0f), l2.b, new m1(str314, strA3, str2, z40, "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/menu_header_rain_animation.lottie", h1Var2, z8, str7, str9, str, str10, z9, z10, str11, str13, menuHeaderPresentation7, str14, z11, e1Var, i0Var6, z12, z4118, z14, z34, z30, z31, listW5, z15, arrayList3, l1Var2, d0Var2, gVarC11, e0Var, j0Var, j1Var, zN3, str17, zE12, str19, z28, cVar8, menuHeaderToolbarContentToneA6, c0Var2, str21, z41110, str23, gVarC12, k1Var, i1Var, 3, menuHeaderRestaurantTitleStyle7, (Map) this.H.getF87262a(), i4, new b(this, 2))));
            this.I = q0VarA6;
            this.J = kotlinx.coroutines.flow.i.d(q0VarA6);
        }
        String strH = this.v;
        if (StringsKt.T(strH) && (strH = restaurant2.k()) == null) {
            strH = "";
        }
        if (StringsKt.T(strH)) {
            strH = restaurant2.h();
            strH = z26 ? strH == null ? "" : strH : null;
            if (strH == null) {
                strH = "";
            }
        }
        string = kotlin.text.x.t(strH, "MINS", "mins", false);
        str = string;
        if (z28) {
            Iterable iterable9 = restaurant2.mediaItems;
            if (iterable9 == null) {
            }
            arrayList4 = new ArrayList();
            while (r1.hasNext()) {
                if (obj instanceof MediaItem.ImageMediaItem) {
                    arrayList4.add(obj);
                }
            }
            imageMediaItem = (MediaItem.ImageMediaItem) CollectionsKt.firstOrNull(arrayList4);
            if (imageMediaItem != null) {
                assetId = imageMediaItem.getAssetId();
            } else {
                assetId = null;
            }
            if (assetId == null) {
                str2 = "";
            } else {
                str2 = assetId;
            }
        } else {
            assetId = restaurant2.backgroundImage;
            if (assetId == null) {
                str2 = "";
            } else {
                str2 = assetId;
            }
        }
        restaurant = this.u;
        z3 = this.b;
        aVarB = fVar2.a().b();
        zT = StringsKt.T(str2);
        boolean z311 = !zT;
        restaurantBackgroundOverlay = restaurant.restaurantBackgroundOverlay;
        if (restaurantBackgroundOverlay == null) {
            str3 = "";
            linearGradient = null;
        } else {
            str3 = "";
            linearGradient = null;
        }
        if (aVarB == null) {
        }
        if (z28) {
            menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Toing;
        } else if (zT) {
            menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Image;
        } else {
            orderabilityCommunication = restaurant.orderabilityCommunication;
            if (orderabilityCommunication == null) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (z4) {
                menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Rain;
            } else {
                menuHeaderBackgroundKind = MenuHeaderBackgroundKind.Default;
            }
        }
        if (z28) {
            cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, "#4D02060C", 1.0f, null, null, null, false, 120);
        } else if (!z3) {
            if (z3) {
                if (z3) {
                }
                cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
            } else {
                if (restaurantBackgroundOverlay == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (z5) {
                    if (z3) {
                    }
                    cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                } else {
                    if (z3) {
                    }
                    cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
                }
            }
        } else if (z3) {
            if (z3) {
            }
            cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
        } else {
            if (restaurantBackgroundOverlay == null) {
                z5 = false;
            } else {
                z5 = false;
            }
            if (z5) {
                if (z3) {
                }
                cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
            } else {
                if (z3) {
                }
                cVar2 = new in.swiggy.android.widget.menu.header.compose.kit.c(menuHeaderBackgroundKind, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, 126);
            }
        }
        in.swiggy.android.widget.menu.header.compose.kit.c cVar9 = cVar2;
        restaurantSla = restaurant2.sla;
        if (restaurantSla != null) {
            iconType = restaurantSla.iconType;
        } else {
            iconType = null;
        }
        if (iconType == IconType.ICON_TYPE_EXPRESS) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (restaurant2.t()) {
            menuHeaderSlaStyle = MenuHeaderSlaStyle.OneBlackExpress;
        } else if (z6) {
            menuHeaderSlaStyle = MenuHeaderSlaStyle.Express;
        } else {
            menuHeaderSlaStyle = MenuHeaderSlaStyle.Regular;
        }
        if (restaurant2.t()) {
            str4 = "secondary_one_blck";
        } else if (z26) {
            str4 = "text_color_low_emphasis";
        } else {
            str4 = "text_color_highest_emphasis";
        }
        c0Var = new c0(menuHeaderSlaStyle, str4);
        String str315 = (String) map.get(q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class));
        if (str315 == null) {
        }
        boolean zN4 = CollectionsKt.N(x.U(new String[]{"brand_pages", "brand_pages_ftue"}), str315);
        String widgetId4 = fVar2.getWidgetId();
        if (StringsKt.T(widgetId4)) {
        }
        if (widgetId4 == null) {
        }
        str5 = restaurant2.mId;
        if (str5 == null) {
        }
        String strA4 = fVar2.a().a();
        z7 = z6;
        orderabilityCommunication2 = restaurant2.orderabilityCommunication;
        if (orderabilityCommunication2 != null) {
            c0Var2 = c0Var;
            if (orderabilityCommunication2.isRainNudge()) {
            }
            if (fVar2.a().f() != ViewType.VIEW_TYPE_TOING) {
                z8 = true;
            } else {
                z8 = false;
            }
            str6 = restaurant2.mLogo;
            if (str6 == null) {
                str7 = str3;
            } else {
                str7 = str6;
            }
            str8 = restaurant2.mName;
            if (str8 == null) {
                str9 = str3;
            } else {
                str9 = str8;
            }
            strB = restaurant2.b();
            if (strB == null) {
                str10 = str3;
            } else {
                str10 = strB;
            }
            if (z7) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (l1Var2 == null) {
                z10 = false;
            } else {
                z10 = false;
            }
            strL = restaurant2.l();
            if (strL == null) {
                str11 = str3;
            } else {
                str11 = strL;
            }
            str12 = restaurant2.mTotalRatingsString;
            if (str12 == null) {
                str13 = str3;
            } else {
                str13 = str12;
            }
            if (z26) {
                menuHeaderPresentation = MenuHeaderPresentation.LegacyV4;
            } else {
                menuHeaderPresentation = MenuHeaderPresentation.Modern;
            }
            MenuHeaderPresentation menuHeaderPresentation8 = menuHeaderPresentation;
            strArr = restaurant2.mCuisinesList;
            if (strArr != null) {
                strF2 = x.F(strArr, null, 39);
            } else {
                strF2 = null;
            }
            if (strF2 == null) {
                str14 = str3;
            } else {
                str14 = strF2;
            }
            if (z26) {
                z11 = true;
            } else {
                z11 = true;
            }
            e1 e1VarX7 = x(restaurant2);
            if (z26) {
                e1Var = null;
            } else {
                e1Var = null;
            }
            if (z27) {
                String str316 = (String) aVar9.f84374c.b;
                h0Var = new f0(str316 == null ? str3 : str316, aVar9.f84373a.b);
            } else if (z32) {
                boolean z41111 = aVar9.f84380i;
                uVarE = mVar2.e();
                if (uVarE != null) {
                    str15 = null;
                } else {
                    str15 = null;
                }
                h0Var = new h0(z41111, str15 == null ? str3 : str15);
            } else {
                h0Var = g0.f75525a;
            }
            i0 i0Var7 = h0Var;
            bool = restaurant2.hideAdditionalOptions;
            bool2 = Boolean.TRUE;
            if (Intrinsics.e(bool, bool2)) {
                z12 = false;
            } else {
                z12 = false;
            }
            z13 = this.C;
            if (Intrinsics.e(restaurant2.hideAdditionalOptions, bool2)) {
                z14 = false;
            } else {
                z14 = false;
            }
            Set set8 = g.f75432a;
            Iterable iterable10 = restaurant2.attributes;
            if (iterable10 == null) {
            }
            arrayList = new ArrayList();
            it = iterable10.iterator();
            while (it.hasNext()) {
                RestAttributes restAttributes7 = (RestAttributes) it.next();
                set = g.f75432a;
                type = restAttributes7.getType();
                boolean z41112 = z13;
                if (type == null) {
                    str25 = str3;
                } else {
                    str25 = type;
                }
                if (set.contains(str25)) {
                    eVar2 = null;
                } else {
                    if (StringsKt.T(iconImg)) {
                    }
                    if (iconImg == null) {
                        eVar2 = null;
                    } else {
                        eVar2 = new in.swiggy.android.widget.menu.header.compose.kit.e(iconImg, null, MenuHeaderBadgeStyle.RestaurantAttribute);
                    }
                }
                if (eVar2 != null) {
                    arrayList.add(eVar2);
                }
                it = it;
                z13 = z41112;
            }
            boolean z41113 = z13;
            badges = restaurant2.restaurantBadges;
            if (badges != null) {
                imageBadges = badges.getImageBadges();
            } else {
                imageBadges = null;
            }
            if (imageBadges == null) {
            }
            arrayList2 = new ArrayList();
            it2 = imageBadges.iterator();
            while (it2.hasNext()) {
                imageBadge = (ImageBadge) it2.next();
                imageId = imageBadge.getImageId();
                if (imageId == null) {
                    eVar = null;
                } else {
                    if (StringsKt.T(imageId)) {
                    }
                    if (imageId == null) {
                        eVar = null;
                    } else {
                        eVar = new in.swiggy.android.widget.menu.header.compose.kit.e(imageId, imageBadge.getImageDesc(), MenuHeaderBadgeStyle.Image);
                    }
                }
                if (eVar != null) {
                    arrayList2.add(eVar);
                }
                it2 = it2;
                str5 = str5;
            }
            String str317 = str5;
            List listW6 = CollectionsKt.w0(CollectionsKt.j0(arrayList2, arrayList), 2);
            list = restaurant2.widgetBadges;
            if (list != null) {
                z15 = true;
            } else {
                z15 = true;
            }
            List list11 = this.w;
            arrayList3 = new ArrayList(b0.q(list11, 10));
            it3 = list11.iterator();
            i3 = 0;
            while (it3.hasNext()) {
                next = it3.next();
                i5 = i3 + 1;
                if (i3 >= 0) {
                    a0.p();
                    throw null;
                }
                cVar4 = (in.swiggy.android.tejas.feature.menu.offer.model.c) next;
                strE = cVar4.a().e();
                if (StringsKt.T(strE)) {
                    it4 = it3;
                    cVar5 = cVar4;
                    strO = strE;
                } else {
                    it4 = it3;
                    cVar5 = cVar4;
                    strO = strE;
                }
                strK = cVar5.a().k();
                if (strK == null) {
                    strK = str3;
                }
                arrayList3.add(new g1(strO, strK, kotlinx.coroutines.flow.i.d(((d) this.y.get(i3)).f75413f)));
                it3 = it4;
                i3 = i5;
                mVar2 = mVar2;
            }
            m mVar9 = mVar2;
            list2 = restaurant2.expectationNotifiers;
            if (list2 == null) {
            }
            if (z26) {
                d0Var2 = d0Var;
            } else {
                d0Var2 = null;
            }
            in.swiggy.android.widget.menu.header.compose.kit.g gVarC13 = C(fVar2.a().b());
            in.swiggy.android.widget.menu.header.compose.kit.e0 e0VarW7 = w(restaurant2);
            if (z27) {
                e0Var = null;
            } else {
                e0Var = null;
            }
            helpCardWidget = restaurant2.helpCard;
            if (helpCardWidget == null) {
                j0Var = null;
            } else {
                if (z26) {
                }
                if (helpCardWidget != null) {
                    String title10 = helpCardWidget.getTitle();
                    String subTitle10 = helpCardWidget.getSubTitle();
                    if (subTitle10 == null) {
                    }
                    String image7 = helpCardWidget.getImage();
                    if (image7 == null) {
                    }
                    String callImage7 = helpCardWidget.getCallImage();
                    j0Var = new j0(title10, subTitle10, image7, helpCardWidget.getPhoneNo(), callImage7 == null ? str3 : callImage7);
                } else {
                    j0Var = null;
                }
            }
            reviewSummary = restaurant2.reviewSummary;
            if (reviewSummary == null) {
                j1Var = null;
            } else {
                if (z26) {
                }
                if (reviewSummary != null) {
                    String reviewSummaryTitle8 = reviewSummary.getReviewSummaryTitle();
                    if (reviewSummaryTitle8 == null) {
                    }
                    String reviewSummaryText8 = reviewSummary.getReviewSummaryText();
                    if (reviewSummaryText8 == null) {
                    }
                    String strS7 = s(restaurant2);
                    boolean zE13 = Intrinsics.e(reviewSummary.getDisableRating(), Boolean.FALSE);
                    readReviewsCta = restaurant2.readReviewsCta;
                    if (readReviewsCta != null) {
                        link = readReviewsCta.getLink();
                    } else {
                        link = null;
                    }
                    j1Var = new j1(reviewSummaryTitle8, reviewSummaryText8, strS7, zE13, link);
                } else {
                    j1Var = null;
                }
            }
            str16 = restaurant2.brandHeaderText;
            if (restaurant2.q()) {
            }
            if (str16 == null) {
                str17 = str3;
            } else {
                str17 = str16;
            }
            boolean zE14 = Intrinsics.e(str315, "brand_pages_ftue");
            str18 = restaurant2.contentDescription;
            if (str18 == null) {
                str19 = str3;
            } else {
                str19 = str18;
            }
            boolean z41114 = !z26;
            if (Intrinsics.e(restaurant2.hideGroupOrder, Boolean.TRUE)) {
                z16 = false;
            } else {
                z16 = false;
            }
            MenuHeaderToolbarContentTone menuHeaderToolbarContentToneA7 = A(restaurant2, zN4, z41114, z16);
            restaurantSla2 = restaurant2.sla;
            if (restaurantSla2 != null) {
                str20 = restaurantSla2.lastMileDistanceString;
            } else {
                str20 = null;
            }
            if (str20 == null) {
                str21 = str3;
            } else {
                str21 = str20;
            }
            boolean z41115 = !restaurant2.hideRatings;
            str22 = restaurant2.externalRatingsImageUrl;
            if (str22 == null) {
                str23 = str3;
            } else {
                str23 = str22;
            }
            in.swiggy.android.widget.menu.header.compose.kit.g gVarC14 = C(fVar2.a().c());
            if (h1Var2 != null) {
                str24 = h1Var2.f75533e;
            } else {
                str24 = null;
            }
            if (str24 != null) {
                z17 = true;
            } else {
                z17 = true;
            }
            k1VarZ = z(restaurant2, z27, !z17, x.U(new ViewType[]{null, ViewType.VIEW_TYPE_INVALID}).contains(fVar2.a().f()));
            if (z26) {
                k1Var = k1VarZ;
            } else {
                k1Var = null;
            }
            if (StringsKt.T(str2)) {
                z18 = false;
            } else {
                z18 = false;
            }
            i1VarY = y(restaurant2, z18);
            if (z26) {
                i1Var = i1VarY;
            } else {
                i1Var = null;
            }
            if (z28) {
                menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header3;
            } else {
                menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header4;
            }
            MenuHeaderRestaurantTitleStyle menuHeaderRestaurantTitleStyle8 = menuHeaderRestaurantTitleStyle;
            if (z28) {
                i4 = 6;
            } else {
                i4 = 0;
            }
            q0 q0VarA7 = kotlinx.coroutines.flow.i.a(new n1(widgetId4, new k2(1.0f), l2.b, new m1(str317, strA4, str2, z40, "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/menu_header_rain_animation.lottie", h1Var2, z8, str7, str9, str, str10, z9, z10, str11, str13, menuHeaderPresentation8, str14, z11, e1Var, i0Var7, z12, z41113, z14, z34, z30, z31, listW6, z15, arrayList3, l1Var2, d0Var2, gVarC13, e0Var, j0Var, j1Var, zN4, str17, zE14, str19, z28, cVar9, menuHeaderToolbarContentToneA7, c0Var2, str21, z41115, str23, gVarC14, k1Var, i1Var, 3, menuHeaderRestaurantTitleStyle8, (Map) this.H.getF87262a(), i4, new b(this, 2))));
            this.I = q0VarA7;
            this.J = kotlinx.coroutines.flow.i.d(q0VarA7);
        }
        c0Var2 = c0Var;
        if (fVar2.a().f() != ViewType.VIEW_TYPE_TOING) {
            z8 = true;
        } else {
            z8 = false;
        }
        str6 = restaurant2.mLogo;
        if (str6 == null) {
            str7 = str3;
        } else {
            str7 = str6;
        }
        str8 = restaurant2.mName;
        if (str8 == null) {
            str9 = str3;
        } else {
            str9 = str8;
        }
        strB = restaurant2.b();
        if (strB == null) {
            str10 = str3;
        } else {
            str10 = strB;
        }
        if (z7) {
            z9 = false;
        } else {
            z9 = false;
        }
        if (l1Var2 == null) {
            z10 = false;
        } else {
            z10 = false;
        }
        strL = restaurant2.l();
        if (strL == null) {
            str11 = str3;
        } else {
            str11 = strL;
        }
        str12 = restaurant2.mTotalRatingsString;
        if (str12 == null) {
            str13 = str3;
        } else {
            str13 = str12;
        }
        if (z26) {
            menuHeaderPresentation = MenuHeaderPresentation.LegacyV4;
        } else {
            menuHeaderPresentation = MenuHeaderPresentation.Modern;
        }
        MenuHeaderPresentation menuHeaderPresentation9 = menuHeaderPresentation;
        strArr = restaurant2.mCuisinesList;
        if (strArr != null) {
            strF2 = x.F(strArr, null, 39);
        } else {
            strF2 = null;
        }
        if (strF2 == null) {
            str14 = str3;
        } else {
            str14 = strF2;
        }
        if (z26) {
            z11 = true;
        } else {
            z11 = true;
        }
        e1 e1VarX8 = x(restaurant2);
        if (z26) {
            e1Var = null;
        } else {
            e1Var = null;
        }
        if (z27) {
            String str318 = (String) aVar9.f84374c.b;
            h0Var = new f0(str318 == null ? str3 : str318, aVar9.f84373a.b);
        } else if (z32) {
            boolean z41116 = aVar9.f84380i;
            uVarE = mVar2.e();
            if (uVarE != null) {
                str15 = null;
            } else {
                str15 = null;
            }
            h0Var = new h0(z41116, str15 == null ? str3 : str15);
        } else {
            h0Var = g0.f75525a;
        }
        i0 i0Var8 = h0Var;
        bool = restaurant2.hideAdditionalOptions;
        bool2 = Boolean.TRUE;
        if (Intrinsics.e(bool, bool2)) {
            z12 = false;
        } else {
            z12 = false;
        }
        z13 = this.C;
        if (Intrinsics.e(restaurant2.hideAdditionalOptions, bool2)) {
            z14 = false;
        } else {
            z14 = false;
        }
        Set set9 = g.f75432a;
        Iterable iterable11 = restaurant2.attributes;
        if (iterable11 == null) {
        }
        arrayList = new ArrayList();
        it = iterable11.iterator();
        while (it.hasNext()) {
            RestAttributes restAttributes8 = (RestAttributes) it.next();
            set = g.f75432a;
            type = restAttributes8.getType();
            boolean z41117 = z13;
            if (type == null) {
                str25 = str3;
            } else {
                str25 = type;
            }
            if (set.contains(str25)) {
                eVar2 = null;
            } else {
                if (StringsKt.T(iconImg)) {
                }
                if (iconImg == null) {
                    eVar2 = null;
                } else {
                    eVar2 = new in.swiggy.android.widget.menu.header.compose.kit.e(iconImg, null, MenuHeaderBadgeStyle.RestaurantAttribute);
                }
            }
            if (eVar2 != null) {
                arrayList.add(eVar2);
            }
            it = it;
            z13 = z41117;
        }
        boolean z41118 = z13;
        badges = restaurant2.restaurantBadges;
        if (badges != null) {
            imageBadges = badges.getImageBadges();
        } else {
            imageBadges = null;
        }
        if (imageBadges == null) {
        }
        arrayList2 = new ArrayList();
        it2 = imageBadges.iterator();
        while (it2.hasNext()) {
            imageBadge = (ImageBadge) it2.next();
            imageId = imageBadge.getImageId();
            if (imageId == null) {
                eVar = null;
            } else {
                if (StringsKt.T(imageId)) {
                }
                if (imageId == null) {
                    eVar = null;
                } else {
                    eVar = new in.swiggy.android.widget.menu.header.compose.kit.e(imageId, imageBadge.getImageDesc(), MenuHeaderBadgeStyle.Image);
                }
            }
            if (eVar != null) {
                arrayList2.add(eVar);
            }
            it2 = it2;
            str5 = str5;
        }
        String str319 = str5;
        List listW7 = CollectionsKt.w0(CollectionsKt.j0(arrayList2, arrayList), 2);
        list = restaurant2.widgetBadges;
        if (list != null) {
            z15 = true;
        } else {
            z15 = true;
        }
        List list12 = this.w;
        arrayList3 = new ArrayList(b0.q(list12, 10));
        it3 = list12.iterator();
        i3 = 0;
        while (it3.hasNext()) {
            next = it3.next();
            i5 = i3 + 1;
            if (i3 >= 0) {
                a0.p();
                throw null;
            }
            cVar4 = (in.swiggy.android.tejas.feature.menu.offer.model.c) next;
            strE = cVar4.a().e();
            if (StringsKt.T(strE)) {
                it4 = it3;
                cVar5 = cVar4;
                strO = strE;
            } else {
                it4 = it3;
                cVar5 = cVar4;
                strO = strE;
            }
            strK = cVar5.a().k();
            if (strK == null) {
                strK = str3;
            }
            arrayList3.add(new g1(strO, strK, kotlinx.coroutines.flow.i.d(((d) this.y.get(i3)).f75413f)));
            it3 = it4;
            i3 = i5;
            mVar2 = mVar2;
        }
        m mVar10 = mVar2;
        list2 = restaurant2.expectationNotifiers;
        if (list2 == null) {
        }
        if (z26) {
            d0Var2 = d0Var;
        } else {
            d0Var2 = null;
        }
        in.swiggy.android.widget.menu.header.compose.kit.g gVarC15 = C(fVar2.a().b());
        in.swiggy.android.widget.menu.header.compose.kit.e0 e0VarW8 = w(restaurant2);
        if (z27) {
            e0Var = null;
        } else {
            e0Var = null;
        }
        helpCardWidget = restaurant2.helpCard;
        if (helpCardWidget == null) {
            j0Var = null;
        } else {
            if (z26) {
            }
            if (helpCardWidget != null) {
                String title11 = helpCardWidget.getTitle();
                String subTitle11 = helpCardWidget.getSubTitle();
                if (subTitle11 == null) {
                }
                String image8 = helpCardWidget.getImage();
                if (image8 == null) {
                }
                String callImage8 = helpCardWidget.getCallImage();
                j0Var = new j0(title11, subTitle11, image8, helpCardWidget.getPhoneNo(), callImage8 == null ? str3 : callImage8);
            } else {
                j0Var = null;
            }
        }
        reviewSummary = restaurant2.reviewSummary;
        if (reviewSummary == null) {
            j1Var = null;
        } else {
            if (z26) {
            }
            if (reviewSummary != null) {
                String reviewSummaryTitle9 = reviewSummary.getReviewSummaryTitle();
                if (reviewSummaryTitle9 == null) {
                }
                String reviewSummaryText9 = reviewSummary.getReviewSummaryText();
                if (reviewSummaryText9 == null) {
                }
                String strS8 = s(restaurant2);
                boolean zE15 = Intrinsics.e(reviewSummary.getDisableRating(), Boolean.FALSE);
                readReviewsCta = restaurant2.readReviewsCta;
                if (readReviewsCta != null) {
                    link = readReviewsCta.getLink();
                } else {
                    link = null;
                }
                j1Var = new j1(reviewSummaryTitle9, reviewSummaryText9, strS8, zE15, link);
            } else {
                j1Var = null;
            }
        }
        str16 = restaurant2.brandHeaderText;
        if (restaurant2.q()) {
        }
        if (str16 == null) {
            str17 = str3;
        } else {
            str17 = str16;
        }
        boolean zE16 = Intrinsics.e(str315, "brand_pages_ftue");
        str18 = restaurant2.contentDescription;
        if (str18 == null) {
            str19 = str3;
        } else {
            str19 = str18;
        }
        boolean z41119 = !z26;
        if (Intrinsics.e(restaurant2.hideGroupOrder, Boolean.TRUE)) {
            z16 = false;
        } else {
            z16 = false;
        }
        MenuHeaderToolbarContentTone menuHeaderToolbarContentToneA8 = A(restaurant2, zN4, z41119, z16);
        restaurantSla2 = restaurant2.sla;
        if (restaurantSla2 != null) {
            str20 = restaurantSla2.lastMileDistanceString;
        } else {
            str20 = null;
        }
        if (str20 == null) {
            str21 = str3;
        } else {
            str21 = str20;
        }
        boolean z411110 = !restaurant2.hideRatings;
        str22 = restaurant2.externalRatingsImageUrl;
        if (str22 == null) {
            str23 = str3;
        } else {
            str23 = str22;
        }
        in.swiggy.android.widget.menu.header.compose.kit.g gVarC16 = C(fVar2.a().c());
        if (h1Var2 != null) {
            str24 = h1Var2.f75533e;
        } else {
            str24 = null;
        }
        if (str24 != null) {
            z17 = true;
        } else {
            z17 = true;
        }
        k1VarZ = z(restaurant2, z27, !z17, x.U(new ViewType[]{null, ViewType.VIEW_TYPE_INVALID}).contains(fVar2.a().f()));
        if (z26) {
            k1Var = k1VarZ;
        } else {
            k1Var = null;
        }
        if (StringsKt.T(str2)) {
            z18 = false;
        } else {
            z18 = false;
        }
        i1VarY = y(restaurant2, z18);
        if (z26) {
            i1Var = i1VarY;
        } else {
            i1Var = null;
        }
        if (z28) {
            menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header3;
        } else {
            menuHeaderRestaurantTitleStyle = MenuHeaderRestaurantTitleStyle.Header4;
        }
        MenuHeaderRestaurantTitleStyle menuHeaderRestaurantTitleStyle9 = menuHeaderRestaurantTitleStyle;
        if (z28) {
            i4 = 6;
        } else {
            i4 = 0;
        }
        q0 q0VarA8 = kotlinx.coroutines.flow.i.a(new n1(widgetId4, new k2(1.0f), l2.b, new m1(str319, strA4, str2, z40, "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/menu_header_rain_animation.lottie", h1Var2, z8, str7, str9, str, str10, z9, z10, str11, str13, menuHeaderPresentation9, str14, z11, e1Var, i0Var8, z12, z41118, z14, z34, z30, z31, listW7, z15, arrayList3, l1Var2, d0Var2, gVarC15, e0Var, j0Var, j1Var, zN4, str17, zE16, str19, z28, cVar9, menuHeaderToolbarContentToneA8, c0Var2, str21, z411110, str23, gVarC16, k1Var, i1Var, 3, menuHeaderRestaurantTitleStyle9, (Map) this.H.getF87262a(), i4, new b(this, 2))));
        this.I = q0VarA8;
        this.J = kotlinx.coroutines.flow.i.d(q0VarA8);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0064  */
    public static MenuHeaderToolbarContentTone A(Restaurant restaurant, boolean z, boolean z2, boolean z3) {
        int i2;
        boolean z4;
        LinearGradientWithOrientation linearGradient;
        RestaurantBackgroundOverlay restaurantBackgroundOverlay = restaurant.restaurantBackgroundOverlay;
        List colors = (restaurantBackgroundOverlay == null || (linearGradient = restaurantBackgroundOverlay.getLinearGradient()) == null) ? null : linearGradient.getColors();
        if (colors == null) {
            colors = EmptyList.f87280a;
        }
        List list = colors;
        if ((list instanceof Collection) && list.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it = list.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (!StringsKt.T((String) it.next()) && (i2 = i2 + 1) < 0) {
                    a0.o();
                    throw null;
                }
            }
        }
        boolean z5 = i2 >= 2;
        if (!z2 && !z) {
            String str = restaurant.backgroundImage;
            z4 = !(str == null || StringsKt.T(str)) || z5;
        }
        if (restaurant.menuType == MenuType.HOMESTYLE_FOOD && !z2) {
            return MenuHeaderToolbarContentTone.Dark92;
        }
        if (!z4 || z3) {
            return z4 ? MenuHeaderToolbarContentTone.Dark92 : MenuHeaderToolbarContentTone.Dark75;
        }
        return MenuHeaderToolbarContentTone.Light;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0018 A[SYNTHETIC] */
    public static in.swiggy.android.widget.menu.header.compose.kit.g C(in.swiggy.android.tejas.feature.menu.header.model.a aVar) {
        MenuHeaderChinTokenType menuHeaderChinTokenType;
        in.swiggy.android.widget.menu.header.compose.kit.f fVar;
        MenuHeaderTextDecoration menuHeaderTextDecoration;
        LabelFont fontName;
        if (aVar != null) {
            List listA = aVar.c().a();
            ArrayList arrayList = new ArrayList();
            Iterator it = listA.iterator();
            while (true) {
                if (!it.hasNext()) {
                    if (arrayList.isEmpty()) {
                        break;
                    }
                    MediaItem mediaItemB = aVar.b();
                    MediaItem.ImageMediaItem imageMediaItem = mediaItemB instanceof MediaItem.ImageMediaItem ? (MediaItem.ImageMediaItem) mediaItemB : null;
                    String assetId = imageMediaItem != null ? imageMediaItem.getAssetId() : null;
                    String str = assetId != null ? assetId : "";
                    in.swiggy.android.tejas.commons.gradient.b bVarA = aVar.a();
                    List listA2 = bVarA != null ? bVarA.a() : null;
                    if (listA2 == null) {
                        listA2 = EmptyList.f87280a;
                    }
                    in.swiggy.android.tejas.commons.gradient.b bVarA2 = aVar.a();
                    return new in.swiggy.android.widget.menu.header.compose.kit.g(arrayList, str, listA2, D(bVarA2 != null ? bVarA2.b() : null));
                }
                in.swiggy.android.tejas.feature.menu.header.model.g gVar = (in.swiggy.android.tejas.feature.menu.header.model.g) it.next();
                int i2 = e.f75417c[gVar.c().ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        menuHeaderChinTokenType = MenuHeaderChinTokenType.Image;
                    } else {
                        if (i2 != 3) {
                            p.j();
                            return null;
                        }
                        fVar = null;
                    }
                    if (fVar != null) {
                        arrayList.add(fVar);
                    }
                } else {
                    menuHeaderChinTokenType = MenuHeaderChinTokenType.Text;
                }
                MenuHeaderChinTokenType menuHeaderChinTokenType2 = menuHeaderChinTokenType;
                String strA = gVar.a();
                TextStyle textStyleB = gVar.b();
                String textColor = textStyleB != null ? textStyleB.getTextColor() : null;
                String str2 = textColor == null ? "" : textColor;
                TextStyle textStyleB2 = gVar.b();
                String strName = (textStyleB2 == null || (fontName = textStyleB2.getFontName()) == null) ? null : fontName.name();
                String str3 = strName == null ? "" : strName;
                TextStyle textStyleB3 = gVar.b();
                TextDecoration textDecoration = textStyleB3 != null ? textStyleB3.getTextDecoration() : null;
                int i3 = textDecoration == null ? -1 : e.f75418d[textDecoration.ordinal()];
                if (i3 != 1) {
                    menuHeaderTextDecoration = i3 != 2 ? MenuHeaderTextDecoration.None : MenuHeaderTextDecoration.Underline;
                } else {
                    menuHeaderTextDecoration = MenuHeaderTextDecoration.StrikeThrough;
                }
                fVar = new in.swiggy.android.widget.menu.header.compose.kit.f(strA, menuHeaderChinTokenType2, str2, str3, menuHeaderTextDecoration);
                if (fVar != null) {
                    arrayList.add(fVar);
                }
            }
        }
        return null;
    }

    public static MenuHeaderGradientDirection D(GradientDirection gradientDirection) {
        if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_LEFT_TO_RIGHT.INSTANCE)) {
            return MenuHeaderGradientDirection.LeftToRight;
        }
        if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_BOTTOM_TO_TOP.INSTANCE)) {
            return MenuHeaderGradientDirection.BottomToTop;
        }
        if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_RIGHT_TO_LEFT.INSTANCE)) {
            return MenuHeaderGradientDirection.RightToLeft;
        }
        if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT.INSTANCE)) {
            return MenuHeaderGradientDirection.BottomLeftToTopRight;
        }
        if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT.INSTANCE)) {
            return MenuHeaderGradientDirection.TopRightToBottomLeft;
        }
        if (Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT.INSTANCE)) {
            return MenuHeaderGradientDirection.TopLeftToBottomRight;
        }
        return Intrinsics.e(gradientDirection, GradientDirection.GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT.INSTANCE) ? MenuHeaderGradientDirection.BottomRightToTopLeft : MenuHeaderGradientDirection.TopToBottom;
    }

    public static ArrayList G(Restaurant restaurant) {
        String iconImg;
        String imageDesc;
        Iterable iterable = restaurant.attributes;
        if (iterable == null) {
            iterable = EmptyList.f87280a;
        }
        Iterable<RestAttributes> iterable2 = iterable;
        int i2 = 0;
        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
            for (RestAttributes restAttributes : iterable2) {
                Set set = g.f75432a;
                String type = restAttributes.getType();
                if (type == null) {
                    type = "";
                }
                if (set.contains(type) && (iconImg = restAttributes.getIconImg()) != null && !StringsKt.T(iconImg) && (i2 = i2 + 1) < 0) {
                    a0.o();
                    throw null;
                }
            }
        }
        if (i2 > 2) {
            i2 = 2;
        }
        Badges badges = restaurant.restaurantBadges;
        List imageBadges = badges != null ? badges.getImageBadges() : null;
        if (imageBadges == null) {
            imageBadges = EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : imageBadges) {
            String imageId = ((ImageBadge) obj).getImageId();
            if (imageId != null && !StringsKt.T(imageId)) {
                arrayList.add(obj);
            }
        }
        List listW0 = CollectionsKt.w0(arrayList, 2 - i2);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listW0) {
            ImageBadge imageBadge = (ImageBadge) obj2;
            String imageId2 = imageBadge.getImageId();
            if (imageId2 != null && !StringsKt.T(imageId2) && (imageDesc = imageBadge.getImageDesc()) != null && !StringsKt.T(imageDesc)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public static boolean o(Restaurant restaurant) {
        ExpectationNotifier expectationNotifier;
        IconData icon;
        List<ExpectationNotifier> list = restaurant.expectationNotifiers;
        if (list == null || (expectationNotifier = (ExpectationNotifier) CollectionsKt.firstOrNull(list)) == null || (icon = expectationNotifier.getIcon()) == null || !icon.getClickable()) {
            return false;
        }
        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HALF_CARD) {
            return false;
        }
        FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
        return (fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) != FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION;
    }

    public static String s(Restaurant restaurant) {
        String str = restaurant.mAvgRatingString;
        String str2 = null;
        if (str == null || StringsKt.T(str) || str.equals("--")) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        String str3 = restaurant.mTotalRatingsString;
        if (str3 != null && !StringsKt.T(str3)) {
            str2 = str3;
        }
        List listJ = a0.j(str, str2 != null ? str2 : "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            if (!StringsKt.T((String) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.b0(arrayList, ", ", null, null, null, 62);
    }

    public static String t(ArrayList arrayList) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ImageBadge imageBadge = (ImageBadge) it.next();
            jSONArray.put(new JSONObject().put(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, imageBadge.getImageDesc()).put("imageId", imageBadge.getImageId()));
        }
        String string = JSONArrayInstrumentation.toString(jSONArray);
        string.getClass();
        return string;
    }

    public static k1 z(Restaurant restaurant, boolean z, boolean z2, boolean z3) {
        RxPersonalisationMarker rxPersonalisationMarker;
        MenuHeaderSocialMarkerIcon menuHeaderSocialMarkerIcon;
        if (!z && !z2 && z3 && (rxPersonalisationMarker = restaurant.rxPersonalisationMarker) != null) {
            String text = rxPersonalisationMarker.getText();
            String str = !StringsKt.T(text) ? text : null;
            if (str != null) {
                int i2 = e.b[rxPersonalisationMarker.getMarkerType().ordinal()];
                if (i2 != 1) {
                    menuHeaderSocialMarkerIcon = i2 != 2 ? MenuHeaderSocialMarkerIcon.Favourite : MenuHeaderSocialMarkerIcon.EarnBenefit;
                } else {
                    menuHeaderSocialMarkerIcon = MenuHeaderSocialMarkerIcon.HighlyRated;
                }
                MenuHeaderSocialMarkerIcon menuHeaderSocialMarkerIcon2 = menuHeaderSocialMarkerIcon;
                if (menuHeaderSocialMarkerIcon2 != MenuHeaderSocialMarkerIcon.EarnBenefit) {
                    return new k1(str, menuHeaderSocialMarkerIcon2, null, null, null, null, null, 252);
                }
                String leftIconId = rxPersonalisationMarker.getLeftIconId();
                String str2 = leftIconId == null ? "" : leftIconId;
                String infoIconId = rxPersonalisationMarker.getInfoIconId();
                String str3 = infoIconId == null ? "" : infoIconId;
                String backgroundColor = rxPersonalisationMarker.getBackgroundColor();
                String str4 = backgroundColor == null ? "" : backgroundColor;
                String lottieUrl = rxPersonalisationMarker.getLottieUrl();
                String str5 = lottieUrl == null ? "" : lottieUrl;
                String deeplink = rxPersonalisationMarker.getDeeplink();
                return new k1(str, menuHeaderSocialMarkerIcon2, str2, str3, str4, str5, deeplink == null ? "" : deeplink, 4);
            }
        }
        return null;
    }

    public final void F(boolean z) {
        if (this.C == z) {
            return;
        }
        this.C = z;
        q0 q0Var = this.I;
        Object value = q0Var.getValue();
        n1 n1Var = value instanceof n1 ? (n1) value : null;
        if (n1Var == null) {
            return;
        }
        n1 n1VarN = n1.n(n1Var, m1.a(n1Var.f75588f, z, -2097153, 4194303));
        q0Var.getClass();
        q0Var.l(null, n1VarN);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.J;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) throws JSONException {
        in.swiggy.android.tejas.feature.menu.offer.model.c cVar;
        String impressionObjectName;
        String strValueOf;
        Map<String, String> mapI;
        String clickObjectName;
        String strValueOf2;
        Map<String, String> mapI2;
        m1 m1Var;
        k1 k1Var;
        m1 m1Var2;
        j1 j1Var;
        String str;
        m1 m1Var3;
        j0 j0Var;
        List<ExpectationNotifier> list;
        ExpectationNotifier expectationNotifier;
        String siblingOutletId;
        String requestId;
        m1 m1Var4;
        in.swiggy.android.widget.compose.kit.h hVar = this.f75422d;
        Function1 function1 = hVar.p;
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.menu.header.compose.kit.h.f75528a);
        b2 b2Var = this.f75424f;
        if (zEquals) {
            b2Var.f69854a.a(d1.f69865a);
            return;
        }
        if (bVar.equals(s.f75601a)) {
            function1.invoke(in.swiggy.android.widget.menu.header.compose.kit.m0.f75570a);
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.menu.header.compose.kit.q.f75597a)) {
            function1.invoke(in.swiggy.android.widget.menu.header.compose.kit.p0.f75596a);
            return;
        }
        if (bVar.equals(r.f75599a)) {
            function1.invoke(in.swiggy.android.widget.menu.header.compose.kit.q0.f75598a);
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.menu.header.compose.kit.p.f75595a)) {
            function1.invoke(n0.f75584a);
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.menu.header.compose.kit.o.f75590a)) {
            p();
            return;
        }
        boolean zEquals2 = bVar.equals(z.f75617a);
        in.swiggy.android.analytics.interfaces.a aVar = this.f75423e;
        Restaurant restaurant = this.u;
        if (zEquals2) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Long l2 = this.D;
            if (l2 == null || jElapsedRealtime - l2.longValue() >= UIConstant.DOUBLE_CLICK_TIME_INTERVAL) {
                this.D = Long.valueOf(jElapsedRealtime);
                String str2 = restaurant.mId;
                String str3 = str2 == null ? "" : str2;
                String strD = w.D("https://www.swiggy.com/menu/", str3, "?source=sharing");
                aVar.d(aVar.g("menu", "click-share-button", str3, ""));
                in.swiggy.android.analytics.interfaces.a aVar2 = this.f75423e;
                aVar2.a(aVar2.q("menu", "impression-share-source", str3, "", ""));
                function1.invoke(new b1(restaurant, strD));
                return;
            }
            return;
        }
        boolean zEquals3 = bVar.equals(in.swiggy.android.widget.menu.header.compose.kit.i.f75541a);
        q0 q0Var = this.I;
        if (zEquals3) {
            Object value = q0Var.getValue();
            n1 n1Var = value instanceof n1 ? (n1) value : null;
            List list2 = (n1Var == null || (m1Var4 = n1Var.f75588f) == null) ? null : m1Var4.A;
            if (list2 == null) {
                list2 = EmptyList.f87280a;
            }
            if (list2.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(G(restaurant));
            String str4 = restaurant.mId;
            String strT = t(arrayList);
            in.swiggy.android.tejas.feature.menu.header.model.f fVar = this.f75420a;
            RequestContextMetadata contextMetadata = fVar.getContextMetadata();
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "null";
            }
            HashMap mapE = kotlin.collections.p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId));
            in.swiggy.android.analytics.interfaces.a aVar3 = this.f75423e;
            aVar3.d(aVar3.i("menu", "click-menu-badge", str4, "9999", strT, mapE));
            if (arrayList.isEmpty()) {
                return;
            }
            String str5 = restaurant.mId;
            RequestContextMetadata contextMetadata2 = fVar.getContextMetadata();
            function1.invoke(new s0(str5, contextMetadata2 != null ? contextMetadata2.getRequestId() : null, arrayList));
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.menu.header.compose.kit.w.f75611a)) {
            if (restaurant.multiOutlet && hVar.n) {
                function1.invoke(new y0(restaurant, i()));
                return;
            }
            return;
        }
        if (bVar.equals(n.f75583a)) {
            FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
            if (fasterOutletBanner == null || fasterOutletBanner.getFastestOutletViewType() == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION || (siblingOutletId = fasterOutletBanner.getSiblingOutletId()) == null) {
                return;
            }
            String str6 = StringsKt.T(siblingOutletId) ? null : siblingOutletId;
            if (str6 == null) {
                return;
            }
            function1.invoke(new in.swiggy.android.widget.menu.header.compose.kit.d1(str6));
            String str7 = restaurant.mId;
            String strH = h();
            in.swiggy.android.analytics.interfaces.a aVar4 = this.f75423e;
            aVar4.d(aVar4.q("menu", "click-nudge-change-outlet", str7, "-", strH));
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.menu.header.compose.kit.m.f75569a)) {
            if (!o(restaurant) || (list = restaurant.expectationNotifiers) == null || (expectationNotifier = (ExpectationNotifier) CollectionsKt.firstOrNull(list)) == null) {
                return;
            }
            String str8 = restaurant.mId;
            String enrichedText = expectationNotifier.getEnrichedText();
            String str9 = enrichedText != null ? enrichedText : "";
            IconData icon = expectationNotifier.getIcon();
            String strG = g(str9, icon != null ? icon.getImageId() : null);
            in.swiggy.android.analytics.interfaces.a aVar5 = this.f75423e;
            aVar5.d(aVar5.q("menu", "click-pricing-comms", str8, "", strG));
            function1.invoke(new t0(restaurant));
            return;
        }
        if (bVar.equals(t.f75604a)) {
            Object value2 = q0Var.getValue();
            n1 n1Var2 = value2 instanceof n1 ? (n1) value2 : null;
            if (n1Var2 == null || (m1Var3 = n1Var2.f75588f) == null || (j0Var = m1Var3.H) == null) {
                return;
            }
            aVar.d(aVar.t("menu", "click-need-help-button", "-", 9999));
            function1.invoke(new o0(j0Var.f75552e));
            return;
        }
        if (bVar.equals(y.f75615a)) {
            Object value3 = q0Var.getValue();
            n1 n1Var3 = value3 instanceof n1 ? (n1) value3 : null;
            if (n1Var3 == null || (m1Var2 = n1Var3.f75588f) == null || (j1Var = m1Var2.I) == null || (str = j1Var.f75556e) == null) {
                return;
            }
            String str10 = StringsKt.T(str) ? null : str;
            if (str10 == null) {
                return;
            }
            String str11 = restaurant.mId;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(EntityTileTextContainer.TITLE, j1Var.f75553a);
            String strO = a1.o(jSONObject, jSONObject, in.swiggy.android.tejas.oldapi.models.order.t.TYPE_SUMMARY, j1Var.b);
            Map mapI3 = i();
            in.swiggy.android.analytics.interfaces.a aVar6 = this.f75423e;
            aVar6.d(aVar6.i("menu", "click-rnr-widget-read-top-reviews", str11, "", strO, mapI3));
            b2Var.f69854a.a(new in.swiggy.android.widget.compose.kit.n1(str10));
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.menu.header.compose.kit.x.f75613a)) {
            if (!this.b || restaurant.pocketHeroMenuPopup == null) {
                return;
            }
            String str12 = restaurant.mId;
            JSONObject jSONObjectPut = new JSONObject().put("category", "POCKETHERO").put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, restaurant.mId);
            String string = jSONObjectPut == null ? jSONObjectPut.toString() : JSONObjectInstrumentation.toString(jSONObjectPut);
            in.swiggy.android.analytics.interfaces.a aVar7 = this.f75423e;
            aVar7.d(aVar7.q("menu", "click_menu_benefit", str12, "0", string));
            function1.invoke(new c1(restaurant));
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.menu.header.compose.kit.a0.f75485a)) {
            Object value4 = q0Var.getValue();
            n1 n1Var4 = value4 instanceof n1 ? (n1) value4 : null;
            if (n1Var4 == null || (m1Var = n1Var4.f75588f) == null || (k1Var = m1Var.V) == null) {
                return;
            }
            String str13 = k1Var.f75564g;
            String str14 = StringsKt.T(str13) ? null : str13;
            if (str14 != null) {
                b2Var.f69854a.a(new in.swiggy.android.widget.compose.kit.n1(str14));
                return;
            }
            return;
        }
        boolean z = bVar instanceof in.swiggy.android.widget.menu.header.compose.kit.v;
        List list3 = this.w;
        if (z) {
            int i2 = ((in.swiggy.android.widget.menu.header.compose.kit.v) bVar).f75609a;
            in.swiggy.android.tejas.feature.menu.offer.model.c cVar2 = (in.swiggy.android.tejas.feature.menu.offer.model.c) CollectionsKt.W(i2, list3);
            if (cVar2 == null) {
                return;
            }
            OfferHalfCardInfo offerHalfCardInfoB = cVar2.b();
            CTA cta = cVar2.getCta();
            String link = cta != null ? cta.getLink() : null;
            if (offerHalfCardInfoB != null) {
                function1.invoke(new w0(OfferHalfCardInfo.a(offerHalfCardInfoB, BusinessLine.Food)));
            } else if (link == null || StringsKt.T(link)) {
                ArrayList arrayListJ = cVar2.a().j();
                String strN = cVar2.a().n();
                String strO2 = cVar2.a().o();
                if (strO2 == null) {
                    strO2 = "";
                }
                if (!StringsKt.T(strO2)) {
                    strO2 = strO2.concat(" ");
                }
                function1.invoke(new x0(new PostableOfferRequest(arrayListJ, strN, strO2, cVar2.a().p())));
            } else {
                b2Var.f69854a.a(new in.swiggy.android.widget.compose.kit.n1(link));
            }
            AnalyticsData analyticsDataA = cVar2.a().a();
            if (analyticsDataA == null || (clickObjectName = analyticsDataA.getClickObjectName()) == null) {
                clickObjectName = "click-bxgy-coupon";
            }
            String str15 = clickObjectName;
            String strO3 = cVar2.a().o();
            String str16 = strO3 == null ? "" : strO3;
            int i3 = i2 + 1;
            AnalyticsData analyticsDataA2 = cVar2.a().a();
            if (analyticsDataA2 == null || (strValueOf2 = analyticsDataA2.getContext()) == null) {
                strValueOf2 = String.valueOf(cVar2.a().d());
            }
            String str17 = strValueOf2;
            AnalyticsData analyticsData = cVar2.getAnalyticsData();
            if (analyticsData == null || (mapI2 = analyticsData.getExtraData()) == null) {
                mapI2 = i();
            }
            Map<String, String> map = mapI2;
            in.swiggy.android.analytics.interfaces.a aVar8 = this.f75423e;
            aVar8.d(aVar8.s("menu", str15, str16, i3, str17, map));
            return;
        }
        if (!(bVar instanceof in.swiggy.android.widget.menu.header.compose.kit.u)) {
            if (bVar.equals(in.swiggy.android.widget.menu.header.compose.kit.l.f75565a)) {
                function1.invoke(in.swiggy.android.widget.menu.header.compose.kit.a1.f75486a);
                return;
            }
            if (!bVar.equals(in.swiggy.android.widget.menu.header.compose.kit.j.f75548a)) {
                if (bVar instanceof in.swiggy.android.widget.menu.header.compose.kit.k) {
                    in.swiggy.android.widget.menu.header.compose.kit.k kVar = (in.swiggy.android.widget.menu.header.compose.kit.k) bVar;
                    function1.invoke(new l0(kVar.f75557a, kVar.b));
                    return;
                }
                return;
            }
            Object value5 = q0Var.getValue();
            n1 n1Var5 = value5 instanceof n1 ? (n1) value5 : null;
            if (n1Var5 == null) {
                return;
            }
            n1 n1VarN = n1.n(n1Var5, m1.a(n1Var5.f75588f, false, -1, 4194271));
            q0Var.getClass();
            q0Var.l(null, n1VarN);
            return;
        }
        int i4 = ((in.swiggy.android.widget.menu.header.compose.kit.u) bVar).f75606a;
        if (this.z.add(Integer.valueOf(i4)) && (cVar = (in.swiggy.android.tejas.feature.menu.offer.model.c) CollectionsKt.W(i4, list3)) != null) {
            AnalyticsData analyticsDataA3 = cVar.a().a();
            if (analyticsDataA3 == null || (impressionObjectName = analyticsDataA3.getImpressionObjectName()) == null) {
                impressionObjectName = "impression-bxgy-coupon";
            }
            String str18 = impressionObjectName;
            String strO4 = cVar.a().o();
            String str19 = strO4 == null ? "" : strO4;
            int i5 = i4 + 1;
            AnalyticsData analyticsDataA4 = cVar.a().a();
            if (analyticsDataA4 == null || (strValueOf = analyticsDataA4.getContext()) == null) {
                strValueOf = String.valueOf(cVar.a().d());
            }
            String str20 = strValueOf;
            if (analyticsDataA3 == null || (mapI = analyticsDataA3.getExtraData()) == null) {
                mapI = i();
            }
            Map<String, String> map2 = mapI;
            in.swiggy.android.analytics.interfaces.a aVar9 = this.f75423e;
            aVar9.a(aVar9.s("menu", str18, str19, i5, str20, map2));
        }
    }

    public final String g(String str, String str2) throws JSONException {
        JSONObject jSONObjectP = com.appsflyer.internal.k.p("message", str);
        Restaurant restaurant = this.u;
        RestaurantSla restaurantSla = restaurant.sla;
        jSONObjectP.put("SLA", String.valueOf(restaurantSla != null ? Integer.valueOf(restaurantSla.deliveryTime) : null));
        RestaurantSla restaurantSla2 = restaurant.sla;
        jSONObjectP.put("LM_Distance", String.valueOf(restaurantSla2 != null ? restaurantSla2.lastMileTravel : null));
        jSONObjectP.put("icon_id", str2);
        String string = JSONObjectInstrumentation.toString(jSONObjectP);
        string.getClass();
        return string;
    }

    public final String h() throws JSONException {
        String siblingOutletId;
        String str;
        Float f2;
        Restaurant restaurant = this.u;
        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
        JSONObject jSONObject = new JSONObject();
        String str2 = "-";
        if (fasterOutletBanner == null || (siblingOutletId = fasterOutletBanner.getSiblingOutletId()) == null) {
            siblingOutletId = "-";
        }
        jSONObject.put("nudge_restaurant_id", siblingOutletId);
        RestaurantSla restaurantSla = restaurant.sla;
        jSONObject.put("faster_outlet_sla_diff", String.valueOf((restaurantSla != null ? restaurantSla.deliveryTime : 0) - (fasterOutletBanner != null ? fasterOutletBanner.getDeliveryTime() : 0)));
        RestaurantSla restaurantSla2 = restaurant.sla;
        float lm_distance = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fFloatValue = (restaurantSla2 == null || (f2 = restaurantSla2.lastMileTravel) == null) ? 0.0f : f2.floatValue();
        if (fasterOutletBanner != null) {
            lm_distance = fasterOutletBanner.getLm_distance();
        }
        jSONObject.put("faster_outlet_lm_distance_diff", String.valueOf(fFloatValue - lm_distance));
        RestaurantSla restaurantSla3 = restaurant.sla;
        if (restaurantSla3 != null && (str = restaurantSla3.serviceability) != null) {
            str2 = str;
        }
        jSONObject.put("restaurant_serviceability", str2);
        jSONObject.put("restaurant_availability", String.valueOf(restaurant.q()));
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    public final Map i() {
        return (Map) this.F.getF87262a();
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        if (this.B) {
            return;
        }
        final int i2 = 1;
        this.B = true;
        io.reactivex.internal.operators.flowable.a0 a0VarI = ((in.swiggy.android.repositories.saveablecontexts.f) this.f75426h).O.i(io.reactivex.android.schedulers.b.a());
        final MenuHeaderComposeViewModel$init$1 menuHeaderComposeViewModel$init$1 = new MenuHeaderComposeViewModel$init$1(1, this, f.class, "onLoggedInStatusChanged", "onLoggedInStatusChanged(Z)V", 0);
        final int i3 = 0;
        io.reactivex.disposables.b bVarL = a0VarI.l(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.menu.header.compose.factory.c
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i4 = i3;
                Function1 function1 = menuHeaderComposeViewModel$init$1;
                switch (i4) {
                    case 0:
                        ((MenuHeaderComposeViewModel$init$1) function1).invoke(obj);
                        break;
                    case 1:
                        ((MenuHeaderComposeViewModel$init$3) function1).invoke(obj);
                        break;
                    default:
                        ((in.swiggy.android.widget.animated.carousel.compose.factory.a) function1).invoke(obj);
                        break;
                }
            }
        }, new in.swiggy.android.widget.dish.compose.factory.d(8, new in.swiggy.android.widget.meals.compose.factory.f(26)));
        io.reactivex.internal.disposables.a aVar = this.f75431m;
        aVar.b(bVarL);
        io.reactivex.subjects.c cVar = this.f75430l.f77246f;
        final MenuHeaderComposeViewModel$init$3 menuHeaderComposeViewModel$init$3 = new MenuHeaderComposeViewModel$init$3(1, this, f.class, "onFavouriteResponse", "onFavouriteResponse(Lin/swiggy/android/tejas/Response;)V", 0);
        aVar.b(cVar.subscribe(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.menu.header.compose.factory.c
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i4 = i2;
                Function1 function1 = menuHeaderComposeViewModel$init$3;
                switch (i4) {
                    case 0:
                        ((MenuHeaderComposeViewModel$init$1) function1).invoke(obj);
                        break;
                    case 1:
                        ((MenuHeaderComposeViewModel$init$3) function1).invoke(obj);
                        break;
                    default:
                        ((in.swiggy.android.widget.animated.carousel.compose.factory.a) function1).invoke(obj);
                        break;
                }
            }
        }, new in.swiggy.android.widget.dish.compose.factory.d(9, new in.swiggy.android.widget.meals.compose.factory.f(27))));
        ArrayList<d> arrayList = new ArrayList();
        for (Object obj : this.y) {
            if (((d) obj).f75411d != MenuHeaderComposeViewModel$OfferTimerMode.None) {
                arrayList.add(obj);
            }
        }
        for (d dVar : arrayList) {
            int i4 = io.reactivex.d.f86431a;
            io.reactivex.internal.operators.flowable.f0 f0Var = new io.reactivex.internal.operators.flowable.f0(io.reactivex.d.q(1L, TimeUnit.SECONDS, io.reactivex.schedulers.f.b).i(io.reactivex.android.schedulers.b.a()));
            final in.swiggy.android.widget.animated.carousel.compose.factory.a aVar2 = new in.swiggy.android.widget.animated.carousel.compose.factory.a(19, dVar, this);
            final int i5 = 2;
            io.reactivex.disposables.b bVarK = f0Var.k(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.menu.header.compose.factory.c
                @Override // io.reactivex.functions.b
                public final void accept(Object obj2) {
                    int i6 = i5;
                    Function1 function1 = aVar2;
                    switch (i6) {
                        case 0:
                            ((MenuHeaderComposeViewModel$init$1) function1).invoke(obj2);
                            break;
                        case 1:
                            ((MenuHeaderComposeViewModel$init$3) function1).invoke(obj2);
                            break;
                        default:
                            ((in.swiggy.android.widget.animated.carousel.compose.factory.a) function1).invoke(obj2);
                            break;
                    }
                }
            });
            dVar.f75415h = (LambdaSubscriber) bVarK;
            aVar.b(bVarK);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() throws JSONException {
        String str;
        Object failure;
        String str2;
        m1 m1Var;
        i1 i1Var;
        m1 m1Var2;
        String requestId;
        m1 m1Var3;
        m1 m1Var4;
        j1 j1Var;
        m1 m1Var5;
        j0 j0Var;
        ExpectationNotifier expectationNotifier;
        String enrichedText;
        m1 m1Var6;
        e1 e1Var;
        in.swiggy.android.widget.compose.kit.h hVar = this.f75422d;
        Function1 function1 = hVar.p;
        if (this.A) {
            return;
        }
        this.A = true;
        boolean z = this.b;
        Restaurant restaurant = this.u;
        if (!z) {
            String str3 = restaurant.mId;
            String str4 = str3 == null ? "" : str3;
            Map mapI = i();
            in.swiggy.android.analytics.interfaces.a aVar = this.f75423e;
            aVar.a(aVar.v(0, "menu", "impression-menu-header", str4, mapI));
        }
        String str5 = restaurant.mId;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("dropdown_shown", String.valueOf(restaurant.multiOutlet && hVar.n));
        RestaurantSla restaurantSla = restaurant.sla;
        if (restaurantSla == null || (str = restaurantSla.serviceability) == null) {
            str = "-";
        }
        jSONObject.put("restaurant_serviceability", str);
        jSONObject.put("restaurant_availability", String.valueOf(restaurant.q()));
        RestaurantAvailability restaurantAvailability = restaurant.availability;
        String str6 = restaurantAvailability != null ? restaurantAvailability.nextCloseTime : null;
        try {
            kotlin.k kVar = Result.b;
            if (str6 != null) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PayU3DS2Constants.DD_MM_YY_HH_MM_SS_DATE_FORMAT, Locale.US);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
                Date date = simpleDateFormat.parse(str6);
                if (date != null) {
                    failure = Long.valueOf(date.getTime() / 1000);
                } else {
                    failure = null;
                }
            } else {
                failure = null;
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Long l2 = (Long) failure;
        long jLongValue = l2 != null ? l2.longValue() : 0L;
        h1 h1Var = this.q;
        Long l3 = h1Var.f56066d;
        jSONObject.put("outlet_closes_in_seconds", (int) (jLongValue - (l3 != null ? l3.longValue() : 0L)));
        jSONObject.put("item_info_expanded", (h1Var.f56068f && j.O(((in.swiggy.android.repositories.saveablecontexts.h) this.f75425g).b("ntr_description", "true"), j.O("true", false))) ? 1 : 0);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        Map map = (Map) this.G.getF87262a();
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f75423e;
        aVar2.a(aVar2.i("menu", "impression-outlet-dropdown", str5, "", string, map));
        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
        if (fasterOutletBanner != null && w(restaurant) != null && fasterOutletBanner.getFastestOutletViewType() != FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION) {
            String str7 = restaurant.mId;
            String strH = h();
            in.swiggy.android.analytics.interfaces.a aVar3 = this.f75423e;
            aVar3.a(aVar3.q("menu", "impression-nudge-change-outlet", str7, "", strH));
        }
        TrainOrderDetailsData trainOrderDetailsData = restaurant.trainOrderDetails;
        if (trainOrderDetailsData != null) {
            String str8 = restaurant.mId;
            String str9 = str8 == null ? "" : str8;
            String title = trainOrderDetailsData.getTitle();
            in.swiggy.android.analytics.interfaces.a aVar4 = this.f75423e;
            aVar4.a(aVar4.q("menu", "rx_title_card_irctc", str9, "", title));
        }
        q0 q0Var = this.I;
        Object value = q0Var.getValue();
        n1 n1Var = value instanceof n1 ? (n1) value : null;
        if (n1Var != null && (m1Var6 = n1Var.f75588f) != null && (e1Var = m1Var6.s) != null) {
            SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
            Integer badgeType = swiggyOneInfo != null ? swiggyOneInfo.getBadgeType() : null;
            if (badgeType == null || badgeType.intValue() != 3) {
                String str10 = (badgeType != null && badgeType.intValue() == 1) ? "impression-now-on-one-badge" : (badgeType != null && badgeType.intValue() == 4) ? "impression-blck-benefit-badge" : "impression-one-benefit-badge";
                String str11 = restaurant.mId;
                String str12 = str11 == null ? "" : str11;
                String str13 = e1Var.b;
                Map mapI2 = i();
                in.swiggy.android.analytics.interfaces.a aVar5 = this.f75423e;
                aVar5.a(aVar5.i("menu", str10, str12, "-", str13, mapI2));
            }
        }
        List<ExpectationNotifier> list = restaurant.expectationNotifiers;
        if (list != null && (expectationNotifier = (ExpectationNotifier) CollectionsKt.firstOrNull(list)) != null && (enrichedText = expectationNotifier.getEnrichedText()) != null) {
            if (StringsKt.T(enrichedText)) {
                enrichedText = null;
            }
            if (enrichedText != null) {
                String str14 = restaurant.mId;
                IconData icon = expectationNotifier.getIcon();
                String strG = g(enrichedText, icon != null ? icon.getImageId() : null);
                in.swiggy.android.analytics.interfaces.a aVar6 = this.f75423e;
                aVar6.a(aVar6.q("menu", "impression-pricing-comms", str14, "", strG));
            }
        }
        OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
        if (orderabilityCommunication != null && orderabilityCommunication.getMessage() != null) {
            JSONObject jSONObject2 = new JSONObject();
            TextMessage title2 = orderabilityCommunication.getTitle();
            jSONObject2.put(EntityTileTextContainer.TITLE, String.valueOf(title2 != null ? title2.getText() : null));
            TextMessage subTitle = orderabilityCommunication.getSubTitle();
            jSONObject2.put("subtitle", String.valueOf(subTitle != null ? subTitle.getText() : null));
            TextMessage message = orderabilityCommunication.getMessage();
            jSONObject2.put("message", String.valueOf(message != null ? message.getText() : null));
            String string2 = JSONObjectInstrumentation.toString(jSONObject2);
            string2.getClass();
            String str15 = restaurant.mId;
            in.swiggy.android.analytics.interfaces.a aVar7 = this.f75423e;
            aVar7.a(aVar7.q("menu", "impression-menu-preorder-comm", str15, null, string2));
        }
        Object value2 = q0Var.getValue();
        n1 n1Var2 = value2 instanceof n1 ? (n1) value2 : null;
        if (n1Var2 != null && (m1Var5 = n1Var2.f75588f) != null && (j0Var = m1Var5.H) != null && !StringsKt.T(j0Var.f75549a)) {
            in.swiggy.android.analytics.interfaces.a aVar8 = this.f75423e;
            aVar8.a(aVar8.t("menu", "impression-need-help-button", "-", 9999));
        }
        Object value3 = q0Var.getValue();
        n1 n1Var3 = value3 instanceof n1 ? (n1) value3 : null;
        if (n1Var3 != null && (m1Var4 = n1Var3.f75588f) != null && (j1Var = m1Var4.I) != null) {
            String str16 = restaurant.mId;
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(EntityTileTextContainer.TITLE, j1Var.f75553a);
            String strO = a1.o(jSONObject3, jSONObject3, in.swiggy.android.tejas.oldapi.models.order.t.TYPE_SUMMARY, j1Var.b);
            Map mapI3 = i();
            in.swiggy.android.analytics.interfaces.a aVar9 = this.f75423e;
            aVar9.a(aVar9.i("menu", "impression-rnr-widget", str16, "", strO, mapI3));
        }
        Object value4 = q0Var.getValue();
        n1 n1Var4 = value4 instanceof n1 ? (n1) value4 : null;
        List list2 = (n1Var4 == null || (m1Var3 = n1Var4.f75588f) == null) ? null : m1Var3.A;
        if (list2 == null) {
            list2 = EmptyList.f87280a;
        }
        if (!list2.isEmpty()) {
            ArrayList arrayListG = G(restaurant);
            String str17 = restaurant.mId;
            String strT = t(arrayListG);
            RequestContextMetadata contextMetadata = this.f75420a.getContextMetadata();
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "null";
            }
            HashMap mapE = kotlin.collections.p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId));
            in.swiggy.android.analytics.interfaces.a aVar10 = this.f75423e;
            aVar10.a(aVar10.i("menu", "impression-menu-badge", str17, "9999", strT, mapE));
        }
        Object value5 = q0Var.getValue();
        n1 n1Var5 = value5 instanceof n1 ? (n1) value5 : null;
        if (n1Var5 != null && (m1Var2 = n1Var5.f75588f) != null) {
            Iterator it = x.v(new in.swiggy.android.widget.menu.header.compose.kit.g[]{m1Var2.F, m1Var2.U}).iterator();
            while (it.hasNext()) {
                ArrayList arrayList = ((in.swiggy.android.widget.menu.header.compose.kit.g) it.next()).f75522a;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((in.swiggy.android.widget.menu.header.compose.kit.f) obj).b == MenuHeaderChinTokenType.Text) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((in.swiggy.android.widget.menu.header.compose.kit.f) it2.next()).f75516a);
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (!StringsKt.T((String) obj2)) {
                        arrayList4.add(obj2);
                    }
                }
                if (!arrayList4.isEmpty()) {
                    String str18 = restaurant.mId;
                    String string3 = arrayList4.toString();
                    Map mapI4 = i();
                    in.swiggy.android.analytics.interfaces.a aVar11 = this.f75423e;
                    aVar11.a(aVar11.s("menu", "impression-header-chin", str18, 9999, string3, mapI4));
                }
            }
        }
        in.swiggy.koordinates.compass.core.b bVar = this.s;
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
        eVar.getClass();
        int i2 = 2;
        int i3 = (eVar.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? 1 : 2;
        List listP = ((in.swiggy.android.repositories.saveablecontexts.f) this.f75426h).p();
        if (listP == null) {
            listP = EmptyList.f87280a;
        }
        in.swiggy.android.swiggylocation.helpers.a aVarM = in.swiggy.android.utils.toolargetool.d.m(bVar, listP, this.t);
        String str19 = aVarM != null ? aVarM.f64732a : null;
        if (str19 != null && str19.length() != 0) {
            i2 = 1;
        }
        int i4 = i3 * i2;
        for (int i5 = 0; i5 < i4; i5++) {
            if (restaurant.q() && StringsKt.T(this.v)) {
                RestaurantSla restaurantSla2 = restaurant.sla;
                boolean z2 = (restaurantSla2 != null ? restaurantSla2.iconType : null) == IconType.ICON_TYPE_EXPRESS;
                if (!z || z2) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("SLA", restaurant.o());
                    jSONObject4.put("LM_Distance", restaurant.h());
                    if (z2) {
                        jSONObject4.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SLA_TYPE, "express");
                    }
                    String string4 = JSONObjectInstrumentation.toString(jSONObject4);
                    string4.getClass();
                    if (z2) {
                        String str20 = restaurant.mId;
                        in.swiggy.android.analytics.interfaces.a aVar12 = this.f75423e;
                        aVar12.a(aVar12.q("menu", "impression-sla", str20, "-", string4));
                    }
                    if (!z) {
                        String str21 = restaurant.mId;
                        Map mapI5 = i();
                        in.swiggy.android.analytics.interfaces.a aVar13 = this.f75423e;
                        aVar13.a(aVar13.i("menu", "impression-sla", str21, "-", string4, mapI5));
                    }
                }
            }
        }
        if (z) {
            if (restaurant.pocketHeroMenuPopup != null) {
                String str22 = restaurant.mId;
                JSONObject jSONObjectPut = new JSONObject().put("category", "POCKETHERO");
                String string5 = jSONObjectPut == null ? jSONObjectPut.toString() : JSONObjectInstrumentation.toString(jSONObjectPut);
                in.swiggy.android.analytics.interfaces.a aVar14 = this.f75423e;
                aVar14.a(aVar14.f(0, "menu", "impression_menu_benefit", str22, string5));
            }
            MenuHeaderLottie menuHeaderLottie = restaurant.menuHeaderLottie;
            if (menuHeaderLottie != null) {
                Object value6 = q0Var.getValue();
                n1 n1Var6 = value6 instanceof n1 ? (n1) value6 : null;
                if (n1Var6 != null && (m1Var = n1Var6.f75588f) != null && (i1Var = m1Var.W) != null && i1Var.b) {
                    CappingMode cappingMode = CappingMode.VIEW;
                    String entityId = menuHeaderLottie.getEntityId();
                    if (entityId == null) {
                        entityId = "";
                    }
                    String entityType = menuHeaderLottie.getEntityType();
                    this.p.c(cappingMode, new in.swiggy.android.cappingsdk.a(entityId, entityType != null ? entityType : "", menuHeaderLottie.getFrequencyCapping(), true));
                    String str23 = restaurant.mId;
                    JSONObject jSONObjectPut2 = new JSONObject().put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, restaurant.mId).put("category", "POCKETHERO").put("lottie", true);
                    String string6 = jSONObjectPut2 == null ? jSONObjectPut2.toString() : JSONObjectInstrumentation.toString(jSONObjectPut2);
                    in.swiggy.android.analytics.interfaces.a aVar15 = this.f75423e;
                    aVar15.a(aVar15.f(0, "menu", "impression_menu_benefit", str23, string6));
                }
            }
        }
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = restaurant.pocketHeroMenuPopup;
        if (pocketHeroMenuHeaderPopUp != null ? Intrinsics.e(pocketHeroMenuHeaderPopUp.getAutoShow(), Boolean.TRUE) : false) {
            function1.invoke(new k0(restaurant, new b(this, 1)));
        }
        if (o(restaurant) && !this.f75421c && ((str2 = this.f75429k.f84377f) == null || str2.length() == 0)) {
            function1.invoke(new t0(restaurant));
        }
        FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
        if (fasterOutletBanner2 != null && fasterOutletBanner2.getFastestOutletViewType() == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HALF_CARD && hVar.o) {
            function1.invoke(new u0(restaurant, fasterOutletBanner2, i()));
        }
    }

    public final void p() {
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) this.f75426h).T();
        Restaurant restaurant = this.u;
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.f75430l;
        if (!zT) {
            String str = restaurant.mId;
            str.getClass();
            iVar.getClass();
            iVar.f77252l = str;
            this.f75422d.p.invoke(v0.f75610a);
            return;
        }
        F(!this.C);
        String strValueOf = String.valueOf(this.C);
        in.swiggy.android.analytics.interfaces.a aVar = this.f75423e;
        aVar.d(aVar.t("menu", "click-favourite", strValueOf, 9999));
        in.swiggy.android.tejas.oldapi.network.requests.o oVar = new in.swiggy.android.tejas.oldapi.network.requests.o(this.C, restaurant.mId);
        iVar.getClass();
        iVar.f77248h.invoke(oVar);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    public final f1 v(d dVar) {
        long j2;
        String string;
        boolean z = dVar.f75414g;
        boolean z2 = dVar.f75410c;
        String str = dVar.b;
        in.swiggy.android.tejas.feature.menu.offer.model.b bVar = dVar.f75409a;
        MenuHeaderComposeViewModel$OfferTimerMode menuHeaderComposeViewModel$OfferTimerMode = dVar.f75411d;
        String string2 = "";
        k kVar = this.o;
        if (z && menuHeaderComposeViewModel$OfferTimerMode == MenuHeaderComposeViewModel$OfferTimerMode.New) {
            string = kVar.getString(i.menu_header_offer_new_expired);
        } else if (z && menuHeaderComposeViewModel$OfferTimerMode == MenuHeaderComposeViewModel$OfferTimerMode.Legacy) {
            string = kVar.getString(i.menu_header_offer_expired);
        } else if (menuHeaderComposeViewModel$OfferTimerMode == MenuHeaderComposeViewModel$OfferTimerMode.New) {
            long j3 = dVar.f75412e;
            String strO = bVar.o();
            string = kVar.d(!(strO == null || StringsKt.T(strO)) ? i.menu_header_offer_new_expiry_with_divider : i.menu_header_offer_new_expiry, Long.valueOf(j3 / 3600), Long.valueOf((j3 % 3600) / 60), Long.valueOf(j3 % 60));
        } else if (menuHeaderComposeViewModel$OfferTimerMode == MenuHeaderComposeViewModel$OfferTimerMode.Legacy) {
            long j4 = dVar.f75412e;
            string = kVar.d(i.menu_header_offer_legacy_expiry, Long.valueOf(j4 / 3600), Long.valueOf((j4 % 3600) / 60), Long.valueOf(j4 % 60));
        } else {
            boolean zR = bVar.r();
            long j5 = this.x;
            if (zR) {
                j2 = 1;
            } else {
                long j6 = j5 + 1;
                j2 = 1;
                long j7 = dVar.f75412e;
                if (j6 <= j7 && j7 < 86400) {
                    string = kVar.getString(i.menu_header_offer_expires_today);
                }
            }
            if (bVar.r()) {
                string = "";
            } else {
                long j8 = j5 + j2;
                long j9 = dVar.f75412e;
                if (j8 > j9 || j9 >= 172800) {
                    string = "";
                } else {
                    string = kVar.getString(i.menu_header_offer_expires_in_one_day);
                }
            }
        }
        String strK = z2 ? !StringsKt.T(str) ? w.k(" |  ", bVar.b()) : bVar.b() : "";
        StringBuilder sb = new StringBuilder();
        if (!StringsKt.T(str)) {
            sb.append(str);
            sb.append(SafeJsonPrimitive.NULL_CHAR);
        }
        sb.append(string);
        sb.append(strK);
        String string3 = StringsKt.w0(sb.toString()).toString();
        boolean z3 = dVar.f75414g;
        if (z3 && menuHeaderComposeViewModel$OfferTimerMode == MenuHeaderComposeViewModel$OfferTimerMode.New) {
            string2 = kVar.getString(i.menu_header_offer_ended_accessibility);
        } else if (z3 && menuHeaderComposeViewModel$OfferTimerMode == MenuHeaderComposeViewModel$OfferTimerMode.Legacy) {
            string2 = kVar.getString(i.menu_header_offer_expired_accessibility);
        }
        String strB = bVar.b();
        if (!z2) {
            strB = null;
        }
        ArrayList arrayListS = CollectionsKt.S(a0.j(str, strB, string2));
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListS) {
            if (!StringsKt.T((String) obj)) {
                arrayList.add(obj);
            }
        }
        return new f1(string3, CollectionsKt.b0(arrayList, ", ", null, null, null, 62));
    }

    public final in.swiggy.android.widget.menu.header.compose.kit.e0 w(Restaurant restaurant) {
        MenuHeaderFasterOutletVariant menuHeaderFasterOutletVariant;
        TextMessage message;
        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
        if (fasterOutletBanner != null) {
            int i2 = e.f75416a[fasterOutletBanner.getFastestOutletViewType().ordinal()];
            if (i2 == 1) {
                menuHeaderFasterOutletVariant = MenuHeaderFasterOutletVariant.Static;
            } else if (i2 == 2) {
                menuHeaderFasterOutletVariant = MenuHeaderFasterOutletVariant.Haptic;
            } else if (i2 == 3) {
                menuHeaderFasterOutletVariant = MenuHeaderFasterOutletVariant.AutomaticTransition;
            } else if (i2 != 4 && i2 != 5) {
                p.j();
                return null;
            }
            MenuHeaderFasterOutletVariant menuHeaderFasterOutletVariant2 = menuHeaderFasterOutletVariant;
            OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
            String text = (orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null) ? null : message.getText();
            if (text == null || text.length() == 0) {
                TextMessage title = fasterOutletBanner.getTitle();
                String text2 = title != null ? title.getText() : null;
                String str = text2 == null ? "" : text2;
                TextMessage subTitle = fasterOutletBanner.getSubTitle();
                String text3 = subTitle != null ? subTitle.getText() : null;
                String str2 = text3 == null ? "" : text3;
                String siblingOutletId = fasterOutletBanner.getSiblingOutletId();
                String str3 = siblingOutletId == null ? "" : siblingOutletId;
                if (!StringsKt.T(str) || !StringsKt.T(str2)) {
                    return new in.swiggy.android.widget.menu.header.compose.kit.e0(str, str2, str3, menuHeaderFasterOutletVariant2, !((in.swiggy.android.repositories.saveablecontexts.h) this.f75425g).b("menu_header_ntr_rtr", "v3").equals("v3"), menuHeaderFasterOutletVariant2 == MenuHeaderFasterOutletVariant.AutomaticTransition ? this.E + 3200 : 0L);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x010c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0123  */
    /* JADX WARN: Code duplicated, block: B:85:0x0126  */
    public final e1 x(Restaurant restaurant) {
        String strB0;
        MenuHeaderLoyaltyVariant menuHeaderLoyaltyVariant;
        String str;
        String string;
        CommsStyling commsStyling;
        OrderabilityCommunication orderabilityCommunication;
        String offerTextColor;
        CommsStyling commsStyling2;
        CommsStyling commsStyling3;
        String strValueOf;
        SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
        String str2 = null;
        if (swiggyOneInfo != null) {
            Integer badgeType = swiggyOneInfo.getBadgeType();
            if (badgeType != null && badgeType.intValue() == 3) {
                strB0 = swiggyOneInfo.getNonSwiggyOneFreedelMessage();
                if (strB0 == null) {
                    strB0 = "";
                }
            } else {
                ArrayList arrayListS = CollectionsKt.S(a0.j(swiggyOneInfo.getExclusiveOfferMessage(), swiggyOneInfo.getFreeDelMessage()));
                ArrayList arrayList = new ArrayList();
                for (Object obj : arrayListS) {
                    if (!StringsKt.T((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                strB0 = CollectionsKt.b0(arrayList, " + ", null, null, null, 62);
            }
            if (strB0.length() > 0) {
                StringBuilder sb = new StringBuilder();
                char cCharAt = strB0.charAt(0);
                if (Character.isLowerCase(cCharAt)) {
                    Locale locale = Locale.getDefault();
                    locale.getClass();
                    strValueOf = CharsKt.d(cCharAt, locale);
                } else {
                    strValueOf = String.valueOf(cCharAt);
                }
                sb.append((Object) strValueOf);
                sb.append(strB0.substring(1));
                strB0 = sb.toString();
            }
            String str3 = strB0;
            SwiggyOneLogo logoCtx = swiggyOneInfo.getLogoCtx();
            String logo = logoCtx != null ? logoCtx.getLogo() : null;
            String str4 = logo == null ? "" : logo;
            if (!StringsKt.T(str3) || !StringsKt.T(str4)) {
                Integer badgeType2 = swiggyOneInfo.getBadgeType();
                if (badgeType2 != null && badgeType2.intValue() == 1) {
                    menuHeaderLoyaltyVariant = MenuHeaderLoyaltyVariant.NowOnOne;
                } else if (badgeType2 != null && badgeType2.intValue() == 3) {
                    menuHeaderLoyaltyVariant = MenuHeaderLoyaltyVariant.OfferPack;
                } else {
                    menuHeaderLoyaltyVariant = (badgeType2 != null && badgeType2.intValue() == 4) ? MenuHeaderLoyaltyVariant.OneBlack : MenuHeaderLoyaltyVariant.Regular;
                }
                MenuHeaderLoyaltyVariant menuHeaderLoyaltyVariant2 = menuHeaderLoyaltyVariant;
                Integer badgeType3 = swiggyOneInfo.getBadgeType();
                if (badgeType3 != null && badgeType3.intValue() == 4) {
                    OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                    if (orderabilityCommunication2 == null || (commsStyling3 = orderabilityCommunication2.getCommsStyling()) == null || (offerTextColor = commsStyling3.getFreeDeliveryTextColor()) == null) {
                        orderabilityCommunication = restaurant.orderabilityCommunication;
                        if (orderabilityCommunication != null || (commsStyling2 = orderabilityCommunication.getCommsStyling()) == null || (offerTextColor = commsStyling2.getOfferTextColor()) == null || StringsKt.T(offerTextColor)) {
                            offerTextColor = null;
                        }
                        if (offerTextColor == null) {
                            offerTextColor = "#F1593B";
                        }
                    } else {
                        if (StringsKt.T(offerTextColor)) {
                            offerTextColor = null;
                        }
                        if (offerTextColor == null) {
                            orderabilityCommunication = restaurant.orderabilityCommunication;
                            if (orderabilityCommunication != null) {
                                offerTextColor = null;
                            } else {
                                offerTextColor = null;
                            }
                            if (offerTextColor == null) {
                                offerTextColor = "#F1593B";
                            }
                        }
                    }
                    str = offerTextColor;
                } else {
                    str = "";
                }
                OrderabilityCommunication orderabilityCommunication3 = restaurant.orderabilityCommunication;
                String offerBackgroundImage = (orderabilityCommunication3 == null || (commsStyling = orderabilityCommunication3.getCommsStyling()) == null) ? null : commsStyling.getOfferBackgroundImage();
                if (offerBackgroundImage == null) {
                    offerBackgroundImage = "";
                }
                Integer badgeType4 = swiggyOneInfo.getBadgeType();
                if (badgeType4 != null && badgeType4.intValue() == 4) {
                    str2 = offerBackgroundImage;
                }
                String str5 = str2 == null ? "" : str2;
                Integer badgeType5 = swiggyOneInfo.getBadgeType();
                boolean z = badgeType5 != null && badgeType5.intValue() == 1;
                Integer badgeType6 = swiggyOneInfo.getBadgeType();
                return new e1(str4, str3, menuHeaderLoyaltyVariant2, str, str5, z, (badgeType6 == null || badgeType6.intValue() != 1 || (string = this.n.getString("now_on_one_lottie_url", "https://media-assets.swiggy.com/swiggy/raw/upload/InstamartAssets/Swiggy%20One/One_animation_badge.json")) == null) ? "" : string);
            }
        }
        return null;
    }

    public final i1 y(Restaurant restaurant, boolean z) {
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = restaurant.pocketHeroMenuPopup;
        MenuHeaderLottie menuHeaderLottie = restaurant.menuHeaderLottie;
        if (pocketHeroMenuHeaderPopUp == null) {
            String menuHeaderLottie2 = menuHeaderLottie != null ? menuHeaderLottie.getMenuHeaderLottie() : null;
            if (menuHeaderLottie2 == null || StringsKt.T(menuHeaderLottie2)) {
                return null;
            }
        }
        String menuHeaderLottie3 = menuHeaderLottie != null ? menuHeaderLottie.getMenuHeaderLottie() : null;
        boolean z2 = menuHeaderLottie3 == null || StringsKt.T(menuHeaderLottie3);
        String menuHeaderLottie4 = menuHeaderLottie != null ? menuHeaderLottie.getMenuHeaderLottie() : null;
        if (menuHeaderLottie4 == null) {
            menuHeaderLottie4 = "";
        }
        boolean z3 = (z2 || z) ? false : true;
        boolean z4 = pocketHeroMenuHeaderPopUp != null && z2;
        String string = this.o.getString(i.menu_header_pocket_hero_available);
        String str = restaurant.backgroundImage;
        boolean z5 = !(str == null || StringsKt.T(str));
        String entityId = menuHeaderLottie != null ? menuHeaderLottie.getEntityId() : null;
        String str2 = entityId == null ? "" : entityId;
        String entityType = menuHeaderLottie != null ? menuHeaderLottie.getEntityType() : null;
        return new i1(menuHeaderLottie4, z3, z4, string, z5, str2, entityType == null ? r9 : entityType);
    }
}
