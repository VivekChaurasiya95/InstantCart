package in.swiggy.android.mxn.feature.dineout.entityTile.viewModel;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.exoplayer2.r;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import defpackage.w;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.menupage.viewmodel.q;
import in.swiggy.android.mvvm.p;
import in.swiggy.android.tejas.commons.container.model.AnimationType;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ActionButtonData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.AdditionalInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.BadgeData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.CallOutData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityInfoWithMastheadData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityShortInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityShortInfoStyle;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.FavouriteData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.OutLetTimingData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ShapeEnum;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ShareData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.TimingsInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.MastHeadEntityType;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTextInfo;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTimingData;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.ShapeEnumData;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g extends in.swiggy.android.landingkit.viewmodels.a implements s, in.swiggy.android.listingkit.interfaces.g {
    public int A;
    public final ObservableBoolean B;
    public ObservableBoolean C;
    public in.swiggy.android.composer.common.m D;
    public in.swiggy.android.mxn.feature.home.video.f E;
    public boolean F;
    public final VideoCard G;
    public final Media H;
    public final int I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EntityInfoWithMastheadData f58526a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f58527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BusinessLine f58528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f58529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f58530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f58531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IFeatureFlags f58532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f58533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.apputils.configurablerating.b f58534j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f58535k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f58536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f58537m;
    public in.swiggy.android.analytics.newrelic.b n;
    public final ArrayList o;
    public final ArrayList p;
    public in.swiggy.android.discovery.services.d q;
    public io.reactivex.processors.b r;
    public SharedPreferences s;
    public r t;
    public in.swiggy.android.mvvm.services.k u;
    public in.swiggy.android.analytics.interfaces.a v;
    public in.swiggy.android.apputils.interfaces.c w;
    public in.swiggy.android.repositories.interfaces.b x;
    public d0 y;
    public LambdaSubscriber z;

    public g(EntityInfoWithMastheadData entityInfoWithMastheadData, int i2, AnalyticsData analyticsData, BusinessLine businessLine, String str) {
        Object obj;
        Object next;
        VideoCard videoCard;
        String url;
        businessLine.getClass();
        str.getClass();
        this.f58526a = entityInfoWithMastheadData;
        this.b = i2;
        this.f58527c = analyticsData;
        this.f58528d = businessLine;
        this.f58529e = str;
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.A = 100;
        this.B = new ObservableBoolean(true);
        this.F = in.swiggy.android.mxn.feature.home.video.f.W1;
        Iterator<T> it = entityInfoWithMastheadData.getMediaFiles().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((Media) next).getType(), "VIDEO"));
        Media media = (Media) next;
        if (media != null) {
            String id = media.getId();
            String str2 = id == null ? "" : id;
            Media placeholder = media.getPlaceholder();
            String str3 = (placeholder == null || (url = placeholder.getUrl()) == null) ? "" : url;
            String url2 = media.getUrl();
            String str4 = url2 == null ? "" : url2;
            VideoCard videoCardInfo = media.getVideoCardInfo();
            boolean mute = videoCardInfo != null ? videoCardInfo.getMute() : true;
            VideoCard videoCardInfo2 = media.getVideoCardInfo();
            videoCard = new VideoCard(str2, str3, str4, null, videoCardInfo2 != null ? videoCardInfo2.getAutoPlay() : false, mute, false, null, 0, false, null, null, null, false, null, null, null, null, null, null, 1048520, null);
        } else {
            videoCard = null;
        }
        this.G = videoCard;
        for (Object obj2 : this.f58526a.getMediaFiles()) {
            if (Intrinsics.e(((Media) obj2).getType(), "VIDEO")) {
                obj = obj2;
                break;
            }
        }
        this.H = (Media) obj;
        List<Media> mediaFiles = this.f58526a.getMediaFiles();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : mediaFiles) {
            if (Intrinsics.e(((Media) obj3).getType(), "VIDEO")) {
                arrayList.add(obj3);
            }
        }
        this.I = arrayList.size();
    }

    /* JADX WARN: Code duplicated, block: B:201:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:207:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:209:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:210:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:213:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:214:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:225:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:227:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:228:0x0400  */
    /* JADX WARN: Code duplicated, block: B:233:0x040f  */
    /* JADX WARN: Code duplicated, block: B:241:0x0429  */
    /* JADX WARN: Code duplicated, block: B:246:0x043a  */
    /* JADX WARN: Code duplicated, block: B:249:0x0440  */
    /* JADX WARN: Code duplicated, block: B:255:0x0454  */
    /* JADX WARN: Code duplicated, block: B:261:0x0469  */
    /* JADX WARN: Code duplicated, block: B:267:0x0480  */
    /* JADX WARN: Code duplicated, block: B:272:0x0498  */
    /* JADX WARN: Code duplicated, block: B:277:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:282:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:285:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:286:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:289:0x052e  */
    /* JADX WARN: Code duplicated, block: B:290:0x0531  */
    /* JADX WARN: Code duplicated, block: B:293:0x0541  */
    /* JADX WARN: Code duplicated, block: B:294:0x0544  */
    /* JADX WARN: Code duplicated, block: B:302:0x0582  */
    /* JADX WARN: Code duplicated, block: B:305:0x058a  */
    /* JADX WARN: Code duplicated, block: B:307:0x0592  */
    /* JADX WARN: Code duplicated, block: B:310:0x059b  */
    /* JADX WARN: Code duplicated, block: B:312:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:313:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:315:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:316:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:322:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:328:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:335:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:342:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:345:0x0604  */
    /* JADX WARN: Code duplicated, block: B:350:0x0624  */
    /* JADX WARN: Code duplicated, block: B:356:0x0636  */
    /* JADX WARN: Code duplicated, block: B:363:0x0649  */
    /* JADX WARN: Code duplicated, block: B:369:0x065c  */
    /* JADX WARN: Code duplicated, block: B:372:0x0661  */
    /* JADX WARN: Code duplicated, block: B:374:0x0674  */
    /* JADX WARN: Code duplicated, block: B:380:0x068a  */
    /* JADX WARN: Code duplicated, block: B:383:0x069b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:384:0x069d  */
    /* JADX WARN: Code duplicated, block: B:385:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:386:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:394:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:396:0x06c0 A[PHI: r9
  0x06c0: PHI (r9v43 java.lang.String) = (r9v16 java.lang.String), (r9v16 java.lang.String), (r9v17 java.lang.String) binds: [B:395:0x06be, B:412:0x06f0, B:407:0x06d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:397:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:410:0x06ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:411:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:415:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:416:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:419:0x0702  */
    /* JADX WARN: Code duplicated, block: B:420:0x0709  */
    /* JADX WARN: Code duplicated, block: B:426:0x071e  */
    /* JADX WARN: Code duplicated, block: B:429:0x0723  */
    /* JADX WARN: Code duplicated, block: B:430:0x0726  */
    /* JADX WARN: Code duplicated, block: B:432:0x072a  */
    /* JADX WARN: Code duplicated, block: B:434:0x0730  */
    /* JADX WARN: Code duplicated, block: B:437:0x0738  */
    /* JADX WARN: Code duplicated, block: B:438:0x073d  */
    /* JADX WARN: Code duplicated, block: B:440:0x0740  */
    /* JADX WARN: Code duplicated, block: B:442:0x0743  */
    /* JADX WARN: Code duplicated, block: B:444:0x074e  */
    /* JADX WARN: Code duplicated, block: B:446:0x0751  */
    /* JADX WARN: Code duplicated, block: B:448:0x0756  */
    /* JADX WARN: Code duplicated, block: B:449:0x0759  */
    /* JADX WARN: Code duplicated, block: B:457:0x0775  */
    /* JADX WARN: Code duplicated, block: B:460:0x077a  */
    /* JADX WARN: Code duplicated, block: B:461:0x077c  */
    /* JADX WARN: Code duplicated, block: B:464:0x0781  */
    /* JADX WARN: Code duplicated, block: B:465:0x0786  */
    /* JADX WARN: Code duplicated, block: B:467:0x0789  */
    /* JADX WARN: Code duplicated, block: B:468:0x078e  */
    /* JADX WARN: Code duplicated, block: B:471:0x0796  */
    /* JADX WARN: Code duplicated, block: B:472:0x079a  */
    /* JADX WARN: Code duplicated, block: B:474:0x079d  */
    /* JADX WARN: Code duplicated, block: B:475:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:478:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:479:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:482:0x080a  */
    /* JADX WARN: Code duplicated, block: B:484:0x080e  */
    /* JADX WARN: Code duplicated, block: B:487:0x082c  */
    /* JADX WARN: Code duplicated, block: B:490:0x0844  */
    /* JADX WARN: Code duplicated, block: B:492:0x084a  */
    /* JADX WARN: Code duplicated, block: B:494:0x0850  */
    /* JADX WARN: Code duplicated, block: B:496:0x0856  */
    /* JADX WARN: Code duplicated, block: B:498:0x085e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r14v19, types: [in.swiggy.android.apputils.configurablerating.b] */
    /* JADX WARN: Type inference failed for: r28v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r28v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r39v0 */
    /* JADX WARN: Type inference failed for: r39v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r39v2 */
    /* JADX WARN: Type inference failed for: r43v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v57 */
    /* JADX WARN: Type inference failed for: r9v59 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final in.swiggy.dls.componentkit.rdpmasthead.datamodels.b F0() {
        EntityShortInfoStyle entityShortInfoStyle;
        EntityShortInfoStyle entityShortInfoStyle2;
        ?? E0;
        ?? arrayList;
        Object obj;
        String str;
        LocationInfo locationInfo;
        String distanceString;
        String formattedAddress;
        EntityShortInfoData info;
        String navigationUrl;
        String vegClassifier;
        EntityShortInfoData info2;
        ActionButtonData actionButtonData;
        boolean z;
        String costForTwo;
        TextInfoV2 status;
        DoTextInfoV2 doTextInfoV2D;
        DoTextInfoV2 doTextInfoV2D2;
        String style;
        ?? r14;
        RatingAssetBracket ratingAssetBracketA;
        String icon;
        EntityShortInfoStyle entityShortInfoStyle3;
        in.swiggy.android.dls.imageloading.e eVarM0;
        String description;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.e eVar;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Float fValueOf4;
        String containerColor;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.e eVar2;
        Integer numValueOf;
        Integer numValueOf2;
        OutletTimingData outletTimingData;
        IFeatureFlags iFeatureFlags;
        String value;
        boolean z2;
        String secondaryText;
        ObservableBoolean observableBoolean;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.d dVar;
        TextInfoV2 text;
        DoTextInfoV2 doTextInfoV2C;
        TextInfoV2 subText;
        DoTextInfoV2 doTextInfoV2C2;
        String iconUrl;
        in.swiggy.android.dls.imageloading.e eVarM1;
        AdditionalInfoData additionalInfo;
        in.swiggy.android.commonsui.utils.dls.j jVar;
        boolean z3;
        ?? r43;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.d dVar2;
        TextInfoV2 text2;
        DoTextInfoV2 doTextInfoV2C3;
        TextInfoV2 subText2;
        DoTextInfoV2 doTextInfoV2C4;
        String iconUrl2;
        in.swiggy.android.dls.imageloading.e eVarM2;
        AdditionalInfoData additionalInfo2;
        in.swiggy.android.commonsui.utils.dls.j jVar2;
        in.swiggy.android.commons.utils.contextservice.c cVar;
        boolean z4;
        LocationInfo locationInfo2;
        String distanceString2;
        String formattedAddress2;
        String str2;
        TextInfoV2 callOutText;
        String callOutBackgroundColor;
        EntityShortInfoData info3;
        AnimationType calloutTextAnimationType;
        boolean z5;
        String creativeId;
        ShapeEnum shapeEnum;
        int i2;
        ShapeEnumData shapeEnumData;
        EntityShortInfoData info4;
        AnimationType badgeAnimationType;
        boolean z6;
        List<String> borderGradient;
        String backgroundColour;
        l lVar;
        boolean z7;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.a aVar;
        Boolean boolValueOf;
        String str3;
        String str4;
        CallOutData callOut;
        BadgeData badge;
        CallOutData callOut2;
        LocationInfo locationInfo3;
        TimingsInfoData timingsInfo;
        TimingsInfoData timingsInfo2;
        TimingsInfoData timingsInfo3;
        TimingsInfoData timingsInfo4;
        LocationInfo locationInfo4;
        LocationInfo locationInfo5;
        LocationInfo locationInfo6;
        LocationInfo locationInfo7;
        TimingsInfoData timingsInfo5;
        OutLetTimingData outletTiming;
        CornerRadius containerCornerRadius;
        CornerRadius containerCornerRadius2;
        CornerRadius containerCornerRadius3;
        CornerRadius containerCornerRadius4;
        Rating rating;
        Rating rating2;
        Rating rating3;
        TimingsInfoData timingsInfo6;
        TextInfoV2 message;
        TimingsInfoData timingsInfo7;
        EntityShortInfoData info5;
        ActionButtonData actionButtonData2;
        List<CTA> actionList;
        LocationInfo locationInfo8;
        LocationInfo locationInfo9;
        CTA cta;
        CtaMetaInfo meta;
        LocationInfo locationInfo10;
        TimingsInfoData timingsInfo8;
        OutLetTimingData outletTiming2;
        List<TextInfo> infoList;
        Rating rating4;
        List<String> cuisines;
        String str5;
        final g gVar = this;
        VideoCard videoCard = gVar.G;
        if (videoCard != null) {
            ThemeType themeTypeE = gVar.R0().e(gVar.f58528d, null, gVar.f58529e);
            EntityShortInfoData info6 = gVar.f58526a.getInfo();
            in.swiggy.android.listingkit.utils.c cVarK0 = gVar.K0(info6 != null ? info6.getTransformedStyle() : null);
            int iD = cVarK0.d();
            int iC = cVarK0.c();
            SharedPreferences sharedPreferences = gVar.s;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            r rVar = gVar.t;
            if (rVar == null) {
                Intrinsics.l("simpleExoPlayer");
                throw null;
            }
            in.swiggy.android.mvvm.services.k kVar = gVar.u;
            if (kVar == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f58537m;
            if (cVar2 == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            in.swiggy.android.analytics.interfaces.a aVar2 = gVar.v;
            if (aVar2 == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            boolean autoPlay = videoCard.getAutoPlay();
            in.swiggy.android.apputils.interfaces.c cVar3 = gVar.w;
            if (cVar3 == null) {
                Intrinsics.l("audioFocusService");
                throw null;
            }
            BaseEntityTypeVM$getVideoViewModel$1$1 baseEntityTypeVM$getVideoViewModel$1$1 = new BaseEntityTypeVM$getVideoViewModel$1$1(0, gVar, g.class, "onEntityVideoImpression", "onEntityVideoImpression()V", 0);
            in.swiggy.android.repositories.interfaces.b bVar = gVar.x;
            if (bVar == null) {
                Intrinsics.l("xpExperimentContext");
                throw null;
            }
            in.swiggy.android.analytics.newrelic.b bVar2 = gVar.n;
            if (bVar2 == null) {
                Intrinsics.l("newrelicUtils");
                throw null;
            }
            in.swiggy.android.mxn.feature.home.video.f fVar = new in.swiggy.android.mxn.feature.home.video.f(videoCard, iD, iC, sharedPreferences, rVar, kVar, cVar2, new p(9), aVar2, autoPlay, cVar3, null, new p(10), baseEntityTypeVM$getVideoViewModel$1$1, null, null, null, bVar, bVar2, gVar.f58528d, themeTypeE, null, null, 105349120);
            gVar = this;
            gVar.E = fVar;
            fVar.d();
            entityShortInfoStyle = null;
        } else {
            entityShortInfoStyle = null;
        }
        if (gVar.G == null) {
            in.swiggy.android.commonsui.utils.dls.j jVar3 = gVar.f58531g;
            if (jVar3 == null) {
                ?? r28 = entityShortInfoStyle;
                Intrinsics.l("dlsImageUrlBuilder");
                throw r28;
            }
            in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Dineout, null, null, false, false, 958);
            in.swiggy.android.commonsui.utils.dls.i iVar = gVar.f58533i;
            if (iVar == null) {
                ?? r29 = entityShortInfoStyle;
                Intrinsics.l("dlsImageLoader");
                throw r29;
            }
            in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.componentkit.f.dls_ck_bg_dinersone_rx_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
            EntityInfoWithMastheadData entityInfoWithMastheadData = gVar.f58526a;
            if (entityInfoWithMastheadData.getMediaFiles().isEmpty()) {
                String str6 = "dineout/rx-card/placeholder_horizontal.png";
                try {
                    if (StringsKt.K("dineout/rx-card/placeholder_horizontal.png", "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                        str6 = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t("dineout/rx-card/placeholder_horizontal.png", "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                    }
                } catch (Exception unused) {
                }
                entityShortInfoStyle2 = entityShortInfoStyle;
                E0 = z.c(new in.swiggy.dls.componentkit.rdpmasthead.datamodels.c(new in.swiggy.android.dls.imageloading.e(str6, aVarA, gVarC), "dineout/rx-card/placeholder_horizontal.png", "dineout/rx-card/placeholder_horizontal.png", "", null, null));
            } else {
                List<Media> mediaFiles = entityInfoWithMastheadData.getMediaFiles();
                ArrayList arrayList2 = new ArrayList(b0.q(mediaFiles, 10));
                for (Media media : mediaFiles) {
                    String url = media.getUrl();
                    EntityShortInfoStyle entityShortInfoStyle4 = entityShortInfoStyle;
                    String str7 = url == null ? "" : url;
                    try {
                        str5 = StringsKt.K(str7, "https://media-assets.swiggy.com/swiggy/image/upload/", false) ? (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str7, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null)) : str7;
                    } catch (Exception unused2) {
                    }
                    arrayList2.add(new in.swiggy.dls.componentkit.rdpmasthead.datamodels.c(new in.swiggy.android.dls.imageloading.e(str5, aVarA, gVarC), str7, media.getName(), media.getTag(), new in.swiggy.android.dogallery.ui.gallery.tab.a(gVar, 4), new in.swiggy.android.mvvm.viewmodels.address.e(gVar, 1)));
                    entityShortInfoStyle = entityShortInfoStyle4;
                }
                entityShortInfoStyle2 = entityShortInfoStyle;
                E0 = CollectionsKt.E0(arrayList2);
            }
        } else {
            entityShortInfoStyle2 = entityShortInfoStyle;
            E0 = entityShortInfoStyle2;
        }
        gVar.f58530f = E0;
        final EntityShortInfoData info7 = gVar.f58526a.getInfo();
        ?? B0 = (info7 == null || (cuisines = info7.getCuisines()) == null) ? entityShortInfoStyle2 : CollectionsKt.b0(cuisines, ", ", null, null, new q(18), 30);
        ?? value2 = (info7 == null || (rating4 = info7.getRating()) == null) ? entityShortInfoStyle2 : rating4.getValue();
        EntityShortInfoStyle transformedStyle = info7 != null ? info7.getTransformedStyle() : entityShortInfoStyle2;
        if (info7 == null || (timingsInfo8 = info7.getTimingsInfo()) == null || (outletTiming2 = timingsInfo8.getOutletTiming()) == null || (infoList = outletTiming2.getInfoList()) == null) {
            arrayList = entityShortInfoStyle2;
        } else {
            List<TextInfo> list = infoList;
            arrayList = new ArrayList(b0.q(list, 10));
            for (TextInfo textInfo : list) {
                arrayList.add(new OutletTextInfo(textInfo != null ? textInfo.getTitle() : entityShortInfoStyle2, textInfo != null ? textInfo.getSubtitle() : entityShortInfoStyle2, textInfo != null ? textInfo.getTitleColor() : entityShortInfoStyle2, textInfo != null ? textInfo.getSubtitleColor() : entityShortInfoStyle2));
            }
        }
        in.swiggy.android.listingkit.utils.c cVarK1 = gVar.K0(transformedStyle);
        if (info7 != null) {
            int mastHeadEntityType = info7.getMastHeadEntityType();
            if (mastHeadEntityType == 2) {
                obj = MastHeadEntityType.ENTITY_TYPE_EVENT;
            } else if (mastHeadEntityType == 4) {
                obj = MastHeadEntityType.ENTITY_TYPE_EVENT_V2;
            } else if (mastHeadEntityType != 5) {
                obj = mastHeadEntityType != 6 ? MastHeadEntityType.ENTITY_TYPE_RESTAURANT : MastHeadEntityType.ENTITY_TYPE_RESTAURANT_VOUCHER;
            } else {
                obj = MastHeadEntityType.ENTITY_TYPE_EVENT_V3;
            }
        } else {
            obj = entityShortInfoStyle2;
        }
        boolean z8 = obj == MastHeadEntityType.ENTITY_TYPE_EVENT || obj == MastHeadEntityType.ENTITY_TYPE_EVENT_V2 || obj == MastHeadEntityType.ENTITY_TYPE_EVENT_V3;
        ThemeType themeTypeE2 = gVar.R0().e(gVar.f58528d, entityShortInfoStyle2, gVar.f58529e);
        EntityShortInfoData info8 = gVar.f58526a.getInfo();
        AdditionalInfoData additionalInfo3 = (info8 == null || (locationInfo10 = info8.getLocationInfo()) == null) ? null : locationInfo10.getAdditionalInfo();
        boolean z9 = gVar.f58528d == BusinessLine.Dineout && gVar.R0().i();
        in.swiggy.android.dls.imageloading.e eVarM3 = gVar.M0((additionalInfo3 == null || (cta = additionalInfo3.getCta()) == null || (meta = cta.getMeta()) == null) ? null : meta.getCtaImage(), z9, z9 && gVar.R0().h());
        String strB = eVarM3 != null ? eVarM3.b.b(-1, -1, eVarM3.f45173a) : null;
        if (strB != null && strB.length() != 0) {
            gVar.Q0().a(gVar.X0());
        }
        CallOutData callOut3 = info7 != null ? info7.getCallOut() : null;
        BadgeData badge2 = callOut3 != null ? callOut3.getBadge() : null;
        List list2 = gVar.f58530f;
        AutoscrollConfig autoScrollConfig = gVar.f58526a.getAutoScrollConfig();
        int durationInSec = autoScrollConfig != null ? autoScrollConfig.getDurationInSec() : 0;
        String entityName = info7 != null ? info7.getEntityName() : null;
        DoTextInfoV2 doTextInfoV2C5 = g0.c(info7 != null ? info7.getTitleV2() : null);
        if (!z8) {
            if (info7 == null || (locationInfo = info7.getLocationInfo()) == null) {
                str = null;
            } else {
                distanceString = locationInfo.getDistanceString();
            }
            if (info7 != null || (locationInfo9 = info7.getLocationInfo()) == null) {
                formattedAddress = null;
            } else {
                formattedAddress = locationInfo9.getFormattedAddress();
            }
            info = gVar.f58526a.getInfo();
            if (info != null || (locationInfo8 = info.getLocationInfo()) == null) {
                navigationUrl = null;
            } else {
                navigationUrl = locationInfo8.getNavigationUrl();
            }
            if (info7 != null) {
                vegClassifier = info7.getVegClassifier();
            } else {
                vegClassifier = null;
            }
            info2 = gVar.f58526a.getInfo();
            if (info2 != null) {
                actionButtonData = info2.getActionButtonData();
            } else {
                actionButtonData = null;
            }
            if (actionButtonData != null || (info5 = gVar.f58526a.getInfo()) == null || (actionButtonData2 = info5.getActionButtonData()) == null || (actionList = actionButtonData2.getActionList()) == null || !(!actionList.isEmpty())) {
                z = false;
            } else {
                z = true;
            }
            if (info7 != null) {
                costForTwo = info7.getCostForTwo();
            } else {
                costForTwo = null;
            }
            if (info7 != null || (timingsInfo7 = info7.getTimingsInfo()) == null) {
                status = null;
            } else {
                status = timingsInfo7.getStatus();
            }
            doTextInfoV2D = in.swiggy.android.mxn.utils.a.d(status);
            if (info7 != null || (timingsInfo6 = info7.getTimingsInfo()) == null || (message = timingsInfo6.getMessage()) == null) {
                doTextInfoV2D2 = null;
            } else {
                doTextInfoV2D2 = in.swiggy.android.mxn.utils.a.d(message);
            }
            if (info7 != null || (rating3 = info7.getRating()) == null) {
                style = null;
            } else {
                style = rating3.getStyle();
            }
            r14 = gVar.f58534j;
            if (r14 != 0) {
                Intrinsics.l("configurableRatingUtil");
                throw null;
            }
            ratingAssetBracketA = r14.a(value2);
            if (info7 != null || (rating2 = info7.getRating()) == null) {
                icon = null;
            } else {
                icon = rating2.getIcon();
            }
            entityShortInfoStyle3 = transformedStyle;
            eVarM0 = gVar.M0(icon, false, false);
            if (info7 != null || (rating = info7.getRating()) == null) {
                description = null;
            } else {
                description = rating.getDescription();
            }
            if (entityShortInfoStyle3 != null || (containerCornerRadius4 = entityShortInfoStyle3.getContainerCornerRadius()) == null) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(containerCornerRadius4.getTopLeft());
            }
            if (entityShortInfoStyle3 != null || (containerCornerRadius3 = entityShortInfoStyle3.getContainerCornerRadius()) == null) {
                fValueOf2 = null;
            } else {
                fValueOf2 = Float.valueOf(containerCornerRadius3.getTopRight());
            }
            if (entityShortInfoStyle3 != null || (containerCornerRadius2 = entityShortInfoStyle3.getContainerCornerRadius()) == null) {
                fValueOf3 = null;
            } else {
                fValueOf3 = Float.valueOf(containerCornerRadius2.getBottomLeft());
            }
            if (entityShortInfoStyle3 != null || (containerCornerRadius = entityShortInfoStyle3.getContainerCornerRadius()) == null) {
                fValueOf4 = null;
            } else {
                fValueOf4 = Float.valueOf(containerCornerRadius.getBottomRight());
            }
            in.swiggy.dls.common_component_kit.model.CornerRadius cornerRadius = new in.swiggy.dls.common_component_kit.model.CornerRadius(fValueOf, fValueOf2, fValueOf3, fValueOf4);
            if (entityShortInfoStyle3 != null) {
                containerColor = entityShortInfoStyle3.getContainerColor();
            } else {
                containerColor = null;
            }
            eVar = new in.swiggy.dls.componentkit.rdpmasthead.datamodels.e(cornerRadius, containerColor, null, null, 12);
            in.swiggy.dls.common_component_kit.model.CornerRadius cornerRadius2 = new in.swiggy.dls.common_component_kit.model.CornerRadius(Float.valueOf(gVar.f58526a.getCornerRadius().getTopLeft()), Float.valueOf(gVar.f58526a.getCornerRadius().getTopRight()), Float.valueOf(gVar.f58526a.getCornerRadius().getBottomLeft()), Float.valueOf(gVar.f58526a.getCornerRadius().getBottomRight()));
            if (cVarK1.d() == -1) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(cVarK1.d());
            }
            if (cVarK1.c() == -1) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(cVarK1.c());
            }
            eVar2 = new in.swiggy.dls.componentkit.rdpmasthead.datamodels.e(cornerRadius2, null, numValueOf, numValueOf2, 2);
            if (info7 != null || (timingsInfo5 = info7.getTimingsInfo()) == null || (outletTiming = timingsInfo5.getOutletTiming()) == null) {
                outletTimingData = null;
            } else {
                outletTimingData = new OutletTimingData(outletTiming.getTitle(), gVar.R0().e(gVar.f58528d, null, gVar.f58529e), arrayList, null);
            }
            iFeatureFlags = gVar.f58532h;
            if (iFeatureFlags != null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            value = iFeatureFlags.getValue("enable_parallax_in_media_cards");
            if (value == null) {
                value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            if (com.facebook.appevents.j.O(value, false)) {
                in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                if (in.swiggy.android.commons.liteListing.g.f31891a.b) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            if (info7 != null) {
                secondaryText = info7.getSecondaryText();
            } else {
                secondaryText = null;
            }
            observableBoolean = gVar.B;
            if (info7 != null || (locationInfo7 = info7.getLocationInfo()) == null) {
                text = null;
            } else {
                text = locationInfo7.getText();
            }
            doTextInfoV2C = g0.c(text);
            if (info7 != null || (locationInfo6 = info7.getLocationInfo()) == null) {
                subText = null;
            } else {
                subText = locationInfo6.getSubText();
            }
            doTextInfoV2C2 = g0.c(subText);
            if (info7 != null || (locationInfo5 = info7.getLocationInfo()) == null) {
                iconUrl = null;
            } else {
                iconUrl = locationInfo5.getIconUrl();
            }
            eVarM1 = gVar.M0(iconUrl, false, false);
            if (info7 != null || (locationInfo4 = info7.getLocationInfo()) == null) {
                additionalInfo = null;
            } else {
                additionalInfo = locationInfo4.getAdditionalInfo();
            }
            jVar = gVar.f58531g;
            if (jVar != null) {
                Intrinsics.l(r5);
                throw null;
            }
            z3 = z;
            r43 = value2;
            final int i3 = 0;
            dVar = new in.swiggy.dls.componentkit.rdpmasthead.datamodels.d(doTextInfoV2C, doTextInfoV2C2, eVarM1, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.E(additionalInfo, jVar, new Function0(gVar) { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.c
                public final /* synthetic */ g b;

                {
                    this.b = gVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    LocationInfo locationInfo11;
                    TimingsInfoData timingsInfo9;
                    int i4 = i3;
                    AnalyticsData analytics = null;
                    EntityShortInfoData entityShortInfoData = info7;
                    g gVar2 = this.b;
                    switch (i4) {
                        case 0:
                            in.swiggy.android.analytics.interfaces.a aVarQ0 = gVar2.Q0();
                            if (entityShortInfoData != null && (locationInfo11 = entityShortInfoData.getLocationInfo()) != null) {
                                analytics = locationInfo11.getAnalytics();
                            }
                            aVarQ0.a(gVar2.P0(analytics, true));
                            break;
                        default:
                            in.swiggy.android.analytics.interfaces.a aVarQ1 = gVar2.Q0();
                            if (entityShortInfoData != null && (timingsInfo9 = entityShortInfoData.getTimingsInfo()) != null) {
                                analytics = timingsInfo9.getAnalytics();
                            }
                            aVarQ1.a(gVar2.P0(analytics, true));
                            break;
                    }
                    return Unit.f87273a;
                }
            }));
            if (info7 != null || (timingsInfo4 = info7.getTimingsInfo()) == null) {
                text2 = null;
            } else {
                text2 = timingsInfo4.getText();
            }
            doTextInfoV2C3 = g0.c(text2);
            if (info7 != null || (timingsInfo3 = info7.getTimingsInfo()) == null) {
                subText2 = null;
            } else {
                subText2 = timingsInfo3.getSubText();
            }
            doTextInfoV2C4 = g0.c(subText2);
            if (info7 != null || (timingsInfo2 = info7.getTimingsInfo()) == null) {
                iconUrl2 = null;
            } else {
                iconUrl2 = timingsInfo2.getIconUrl();
            }
            eVarM2 = gVar.M0(iconUrl2, false, false);
            if (info7 != null || (timingsInfo = info7.getTimingsInfo()) == null) {
                additionalInfo2 = null;
            } else {
                additionalInfo2 = timingsInfo.getAdditionalInfo();
            }
            jVar2 = gVar.f58531g;
            if (jVar2 != null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            final int i4 = 1;
            dVar2 = new in.swiggy.dls.componentkit.rdpmasthead.datamodels.d(doTextInfoV2C3, doTextInfoV2C4, eVarM2, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.E(additionalInfo2, jVar2, new Function0(gVar) { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.c
                public final /* synthetic */ g b;

                {
                    this.b = gVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    LocationInfo locationInfo11;
                    TimingsInfoData timingsInfo9;
                    int i5 = i4;
                    AnalyticsData analytics = null;
                    EntityShortInfoData entityShortInfoData = info7;
                    g gVar2 = this.b;
                    switch (i5) {
                        case 0:
                            in.swiggy.android.analytics.interfaces.a aVarQ0 = gVar2.Q0();
                            if (entityShortInfoData != null && (locationInfo11 = entityShortInfoData.getLocationInfo()) != null) {
                                analytics = locationInfo11.getAnalytics();
                            }
                            aVarQ0.a(gVar2.P0(analytics, true));
                            break;
                        default:
                            in.swiggy.android.analytics.interfaces.a aVarQ1 = gVar2.Q0();
                            if (entityShortInfoData != null && (timingsInfo9 = entityShortInfoData.getTimingsInfo()) != null) {
                                analytics = timingsInfo9.getAnalytics();
                            }
                            aVarQ1.a(gVar2.P0(analytics, true));
                            break;
                    }
                    return Unit.f87273a;
                }
            }));
            cVar = gVar.f58537m;
            if (cVar != null) {
                Intrinsics.l("contextService");
                throw null;
            }
            Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
            if (themeTypeE2 != ThemeType.DARK || themeTypeE2 == ThemeType.DINEOUT_DARK) {
                z4 = true;
            } else {
                z4 = false;
            }
            in.swiggy.android.dls.imageloading.e eVarM4 = gVar.M0("scenes_revamp/call_dark_upd.png", false, false);
            in.swiggy.android.dls.imageloading.e eVarM5 = gVar.M0("scenes_revamp/direction_dark_upd.png", false, false);
            if (z8) {
                if (info7 != null) {
                    distanceString2 = info7.getSecondaryText();
                } else {
                    distanceString2 = null;
                }
            } else if (info7 != null || (locationInfo2 = info7.getLocationInfo()) == null) {
                distanceString2 = null;
            } else {
                distanceString2 = locationInfo2.getDistanceString();
            }
            if (info7 != null || (locationInfo3 = info7.getLocationInfo()) == null) {
                formattedAddress2 = null;
            } else {
                formattedAddress2 = locationInfo3.getFormattedAddress();
            }
            if (!z8) {
                str2 = distanceString2;
            } else {
                if (distanceString2 == null && distanceString2.length() != 0 && formattedAddress2 != null && formattedAddress2.length() != 0) {
                    in.swiggy.android.mvvm.services.k kVar2 = gVar.u;
                    if (kVar2 == null) {
                        Intrinsics.l("resourceService");
                        throw null;
                    }
                    distanceString2 = kVar2.d(in.swiggy.dls.componentkit.l.dls_ck_distance_address, distanceString2, formattedAddress2);
                } else if (distanceString2 != null || distanceString2.length() == 0) {
                    str2 = formattedAddress2;
                }
                str2 = distanceString2;
            }
            if (callOut3 != null) {
                callOutText = callOut3.getCallOutText();
            } else {
                callOutText = null;
            }
            DoTextInfoV2 doTextInfoV2C6 = g0.c(callOutText);
            if (callOut3 != null) {
                callOutBackgroundColor = callOut3.getCallOutBackgroundColor();
            } else {
                callOutBackgroundColor = null;
            }
            info3 = gVar.f58526a.getInfo();
            if (info3 != null || (callOut2 = info3.getCallOut()) == null) {
                calloutTextAnimationType = null;
            } else {
                calloutTextAnimationType = callOut2.getCalloutTextAnimationType();
            }
            if (calloutTextAnimationType == AnimationType.ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (badge2 != null) {
                creativeId = badge2.getCreativeId();
            } else {
                creativeId = null;
            }
            in.swiggy.android.dls.imageloading.e eVarM6 = gVar.M0(creativeId, false, false);
            if (badge2 != null) {
                shapeEnum = badge2.getShapeEnum();
            } else {
                shapeEnum = null;
            }
            if (shapeEnum == null) {
                i2 = -1;
            } else {
                i2 = f.f58525a[shapeEnum.ordinal()];
            }
            if (i2 != 1) {
                shapeEnumData = ShapeEnumData.SHAPE_CIRCLE;
            } else if (i2 != 2) {
                shapeEnumData = ShapeEnumData.SHAPE_INVALID;
            } else {
                shapeEnumData = ShapeEnumData.SHAPE_HEXAGON;
            }
            ShapeEnumData shapeEnumData2 = shapeEnumData;
            info4 = gVar.f58526a.getInfo();
            if (info4 != null || (callOut = info4.getCallOut()) == null || (badge = callOut.getBadge()) == null) {
                badgeAnimationType = null;
            } else {
                badgeAnimationType = badge.getBadgeAnimationType();
            }
            if (badgeAnimationType == AnimationType.ANIMATION_TYPE_EASE_IN) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (badge2 != null) {
                borderGradient = badge2.getBorderGradient();
            } else {
                borderGradient = null;
            }
            if (badge2 != null) {
                backgroundColour = badge2.getBackgroundColour();
            } else {
                backgroundColour = null;
            }
            in.swiggy.dls.common_component_kit.model.p pVar = new in.swiggy.dls.common_component_kit.model.p(borderGradient, backgroundColour);
            if (gVar instanceof l) {
                lVar = (l) gVar;
            } else {
                lVar = null;
            }
            if (lVar != null) {
                z7 = lVar.J;
            } else {
                z7 = false;
            }
            aVar = new in.swiggy.dls.componentkit.rdpmasthead.datamodels.a(doTextInfoV2C6, callOutBackgroundColor, z5, pVar, eVarM6, shapeEnumData2, Boolean.valueOf(z6), Boolean.valueOf(z7));
            if (info7 != null) {
                boolValueOf = Boolean.valueOf(info7.getHasCallOutData());
            } else {
                boolValueOf = null;
            }
            in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar3 = new in.swiggy.dls.componentkit.rdpmasthead.datamodels.b(list2, durationInSec, entityName, doTextInfoV2C5, str, formattedAddress, navigationUrl, vegClassifier, Boolean.valueOf(z3), B0, costForTwo, doTextInfoV2D, doTextInfoV2D2, r43, description, style, ratingAssetBracketA, eVarM0, eVar, eVar2, outletTimingData, obj, secondaryText, z8, z2, new in.swiggy.android.feature.collection.compose.b(24, info7, gVar, arrayList), new d(gVar, 0), new e(gVar, 0), new e(gVar, 1), new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(7, gVar, additionalInfo3), observableBoolean, dVar, dVar2, numZ, z4, eVarM4, eVarM5, strB, str2, aVar, boolValueOf, new e(gVar, 2));
            in.swiggy.android.analytics.interfaces.a aVarQ0 = gVar.Q0();
            String str8 = gVar.f58529e;
            if (aVar.f81610f == ShapeEnumData.SHAPE_HEXAGON) {
                str3 = "dinecash_plus_callout";
            } else {
                str3 = "restaurant_icon";
            }
            String str9 = str3;
            String string = JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("restaurantid", gVar.f58526a.getEntityId())));
            str4 = aVar.f81606a.f79601a;
            if (str4 == null) {
                str4 = "";
            }
            gVar.Q0().a(aVarQ0.s(str8, "entity_info_masthead", str9, 9999, string, androidx.compose.ui.unit.a.q("callout_text", str4)));
            return bVar3;
        }
        distanceString = info7.getSecondaryText();
        str = distanceString;
        if (info7 != null) {
            formattedAddress = null;
        } else {
            formattedAddress = null;
        }
        info = gVar.f58526a.getInfo();
        if (info != null) {
            navigationUrl = null;
        } else {
            navigationUrl = null;
        }
        if (info7 != null) {
            vegClassifier = info7.getVegClassifier();
        } else {
            vegClassifier = null;
        }
        info2 = gVar.f58526a.getInfo();
        if (info2 != null) {
            actionButtonData = info2.getActionButtonData();
        } else {
            actionButtonData = null;
        }
        if (actionButtonData != null) {
            z = false;
        } else {
            z = false;
        }
        if (info7 != null) {
            costForTwo = info7.getCostForTwo();
        } else {
            costForTwo = null;
        }
        if (info7 != null) {
            status = null;
        } else {
            status = null;
        }
        doTextInfoV2D = in.swiggy.android.mxn.utils.a.d(status);
        if (info7 != null) {
            doTextInfoV2D2 = null;
        } else {
            doTextInfoV2D2 = null;
        }
        if (info7 != null) {
            style = null;
        } else {
            style = null;
        }
        r14 = gVar.f58534j;
        if (r14 != 0) {
            Intrinsics.l("configurableRatingUtil");
            throw null;
        }
        ratingAssetBracketA = r14.a(value2);
        if (info7 != null) {
            icon = null;
        } else {
            icon = null;
        }
        entityShortInfoStyle3 = transformedStyle;
        eVarM0 = gVar.M0(icon, false, false);
        if (info7 != null) {
            description = null;
        } else {
            description = null;
        }
        if (entityShortInfoStyle3 != null) {
            fValueOf = null;
        } else {
            fValueOf = null;
        }
        if (entityShortInfoStyle3 != null) {
            fValueOf2 = null;
        } else {
            fValueOf2 = null;
        }
        if (entityShortInfoStyle3 != null) {
            fValueOf3 = null;
        } else {
            fValueOf3 = null;
        }
        if (entityShortInfoStyle3 != null) {
            fValueOf4 = null;
        } else {
            fValueOf4 = null;
        }
        in.swiggy.dls.common_component_kit.model.CornerRadius cornerRadius3 = new in.swiggy.dls.common_component_kit.model.CornerRadius(fValueOf, fValueOf2, fValueOf3, fValueOf4);
        if (entityShortInfoStyle3 != null) {
            containerColor = entityShortInfoStyle3.getContainerColor();
        } else {
            containerColor = null;
        }
        eVar = new in.swiggy.dls.componentkit.rdpmasthead.datamodels.e(cornerRadius3, containerColor, null, null, 12);
        in.swiggy.dls.common_component_kit.model.CornerRadius cornerRadius4 = new in.swiggy.dls.common_component_kit.model.CornerRadius(Float.valueOf(gVar.f58526a.getCornerRadius().getTopLeft()), Float.valueOf(gVar.f58526a.getCornerRadius().getTopRight()), Float.valueOf(gVar.f58526a.getCornerRadius().getBottomLeft()), Float.valueOf(gVar.f58526a.getCornerRadius().getBottomRight()));
        if (cVarK1.d() == -1) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(cVarK1.d());
        }
        if (cVarK1.c() == -1) {
            numValueOf2 = null;
        } else {
            numValueOf2 = Integer.valueOf(cVarK1.c());
        }
        eVar2 = new in.swiggy.dls.componentkit.rdpmasthead.datamodels.e(cornerRadius4, null, numValueOf, numValueOf2, 2);
        if (info7 != null) {
            outletTimingData = null;
        } else {
            outletTimingData = null;
        }
        iFeatureFlags = gVar.f58532h;
        if (iFeatureFlags != null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        value = iFeatureFlags.getValue("enable_parallax_in_media_cards");
        if (value == null) {
            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (com.facebook.appevents.j.O(value, false)) {
            in.swiggy.android.commons.liteListing.h hVar2 = in.swiggy.android.commons.liteListing.g.f31891a;
            if (in.swiggy.android.commons.liteListing.g.f31891a.b) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (info7 != null) {
            secondaryText = info7.getSecondaryText();
        } else {
            secondaryText = null;
        }
        observableBoolean = gVar.B;
        if (info7 != null) {
            text = null;
        } else {
            text = null;
        }
        doTextInfoV2C = g0.c(text);
        if (info7 != null) {
            subText = null;
        } else {
            subText = null;
        }
        doTextInfoV2C2 = g0.c(subText);
        if (info7 != null) {
            iconUrl = null;
        } else {
            iconUrl = null;
        }
        eVarM1 = gVar.M0(iconUrl, false, false);
        if (info7 != null) {
            additionalInfo = null;
        } else {
            additionalInfo = null;
        }
        jVar = gVar.f58531g;
        if (jVar != null) {
            Intrinsics.l(r5);
            throw null;
        }
        z3 = z;
        r43 = value2;
        final int i5 = 0;
        dVar = new in.swiggy.dls.componentkit.rdpmasthead.datamodels.d(doTextInfoV2C, doTextInfoV2C2, eVarM1, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.E(additionalInfo, jVar, new Function0(gVar) { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.c
            public final /* synthetic */ g b;

            {
                this.b = gVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationInfo locationInfo11;
                TimingsInfoData timingsInfo9;
                int i6 = i5;
                AnalyticsData analytics = null;
                EntityShortInfoData entityShortInfoData = info7;
                g gVar2 = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVarQ1 = gVar2.Q0();
                        if (entityShortInfoData != null && (locationInfo11 = entityShortInfoData.getLocationInfo()) != null) {
                            analytics = locationInfo11.getAnalytics();
                        }
                        aVarQ1.a(gVar2.P0(analytics, true));
                        break;
                    default:
                        in.swiggy.android.analytics.interfaces.a aVarQ2 = gVar2.Q0();
                        if (entityShortInfoData != null && (timingsInfo9 = entityShortInfoData.getTimingsInfo()) != null) {
                            analytics = timingsInfo9.getAnalytics();
                        }
                        aVarQ2.a(gVar2.P0(analytics, true));
                        break;
                }
                return Unit.f87273a;
            }
        }));
        if (info7 != null) {
            text2 = null;
        } else {
            text2 = null;
        }
        doTextInfoV2C3 = g0.c(text2);
        if (info7 != null) {
            subText2 = null;
        } else {
            subText2 = null;
        }
        doTextInfoV2C4 = g0.c(subText2);
        if (info7 != null) {
            iconUrl2 = null;
        } else {
            iconUrl2 = null;
        }
        eVarM2 = gVar.M0(iconUrl2, false, false);
        if (info7 != null) {
            additionalInfo2 = null;
        } else {
            additionalInfo2 = null;
        }
        jVar2 = gVar.f58531g;
        if (jVar2 != null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        final int i6 = 1;
        dVar2 = new in.swiggy.dls.componentkit.rdpmasthead.datamodels.d(doTextInfoV2C3, doTextInfoV2C4, eVarM2, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.E(additionalInfo2, jVar2, new Function0(gVar) { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.c
            public final /* synthetic */ g b;

            {
                this.b = gVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationInfo locationInfo11;
                TimingsInfoData timingsInfo9;
                int i7 = i6;
                AnalyticsData analytics = null;
                EntityShortInfoData entityShortInfoData = info7;
                g gVar2 = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVarQ1 = gVar2.Q0();
                        if (entityShortInfoData != null && (locationInfo11 = entityShortInfoData.getLocationInfo()) != null) {
                            analytics = locationInfo11.getAnalytics();
                        }
                        aVarQ1.a(gVar2.P0(analytics, true));
                        break;
                    default:
                        in.swiggy.android.analytics.interfaces.a aVarQ2 = gVar2.Q0();
                        if (entityShortInfoData != null && (timingsInfo9 = entityShortInfoData.getTimingsInfo()) != null) {
                            analytics = timingsInfo9.getAnalytics();
                        }
                        aVarQ2.a(gVar2.P0(analytics, true));
                        break;
                }
                return Unit.f87273a;
            }
        }));
        cVar = gVar.f58537m;
        if (cVar != null) {
            Intrinsics.l("contextService");
            throw null;
        }
        Integer numZ2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
        if (themeTypeE2 != ThemeType.DARK) {
            z4 = true;
        } else {
            z4 = true;
        }
        in.swiggy.android.dls.imageloading.e eVarM7 = gVar.M0("scenes_revamp/call_dark_upd.png", false, false);
        in.swiggy.android.dls.imageloading.e eVarM8 = gVar.M0("scenes_revamp/direction_dark_upd.png", false, false);
        if (z8) {
            if (info7 != null) {
                distanceString2 = info7.getSecondaryText();
            } else {
                distanceString2 = null;
            }
        } else if (info7 != null) {
            distanceString2 = null;
        } else {
            distanceString2 = null;
        }
        if (info7 != null) {
            formattedAddress2 = null;
        } else {
            formattedAddress2 = null;
        }
        if (!z8) {
            str2 = distanceString2;
        } else if (distanceString2 == null) {
            if (distanceString2 != null) {
            }
            str2 = formattedAddress2;
        } else {
            if (distanceString2 != null) {
            }
            str2 = formattedAddress2;
        }
        if (callOut3 != null) {
            callOutText = callOut3.getCallOutText();
        } else {
            callOutText = null;
        }
        DoTextInfoV2 doTextInfoV2C7 = g0.c(callOutText);
        if (callOut3 != null) {
            callOutBackgroundColor = callOut3.getCallOutBackgroundColor();
        } else {
            callOutBackgroundColor = null;
        }
        info3 = gVar.f58526a.getInfo();
        if (info3 != null) {
            calloutTextAnimationType = null;
        } else {
            calloutTextAnimationType = null;
        }
        if (calloutTextAnimationType == AnimationType.ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (badge2 != null) {
            creativeId = badge2.getCreativeId();
        } else {
            creativeId = null;
        }
        in.swiggy.android.dls.imageloading.e eVarM9 = gVar.M0(creativeId, false, false);
        if (badge2 != null) {
            shapeEnum = badge2.getShapeEnum();
        } else {
            shapeEnum = null;
        }
        if (shapeEnum == null) {
            i2 = -1;
        } else {
            i2 = f.f58525a[shapeEnum.ordinal()];
        }
        if (i2 != 1) {
            shapeEnumData = ShapeEnumData.SHAPE_CIRCLE;
        } else if (i2 != 2) {
            shapeEnumData = ShapeEnumData.SHAPE_INVALID;
        } else {
            shapeEnumData = ShapeEnumData.SHAPE_HEXAGON;
        }
        ShapeEnumData shapeEnumData3 = shapeEnumData;
        info4 = gVar.f58526a.getInfo();
        if (info4 != null) {
            badgeAnimationType = null;
        } else {
            badgeAnimationType = null;
        }
        if (badgeAnimationType == AnimationType.ANIMATION_TYPE_EASE_IN) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (badge2 != null) {
            borderGradient = badge2.getBorderGradient();
        } else {
            borderGradient = null;
        }
        if (badge2 != null) {
            backgroundColour = badge2.getBackgroundColour();
        } else {
            backgroundColour = null;
        }
        in.swiggy.dls.common_component_kit.model.p pVar2 = new in.swiggy.dls.common_component_kit.model.p(borderGradient, backgroundColour);
        if (gVar instanceof l) {
            lVar = (l) gVar;
        } else {
            lVar = null;
        }
        if (lVar != null) {
            z7 = lVar.J;
        } else {
            z7 = false;
        }
        aVar = new in.swiggy.dls.componentkit.rdpmasthead.datamodels.a(doTextInfoV2C7, callOutBackgroundColor, z5, pVar2, eVarM9, shapeEnumData3, Boolean.valueOf(z6), Boolean.valueOf(z7));
        if (info7 != null) {
            boolValueOf = Boolean.valueOf(info7.getHasCallOutData());
        } else {
            boolValueOf = null;
        }
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar4 = new in.swiggy.dls.componentkit.rdpmasthead.datamodels.b(list2, durationInSec, entityName, doTextInfoV2C5, str, formattedAddress, navigationUrl, vegClassifier, Boolean.valueOf(z3), B0, costForTwo, doTextInfoV2D, doTextInfoV2D2, r43, description, style, ratingAssetBracketA, eVarM0, eVar, eVar2, outletTimingData, obj, secondaryText, z8, z2, new in.swiggy.android.feature.collection.compose.b(24, info7, gVar, arrayList), new d(gVar, 0), new e(gVar, 0), new e(gVar, 1), new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(7, gVar, additionalInfo3), observableBoolean, dVar, dVar2, numZ2, z4, eVarM7, eVarM8, strB, str2, aVar, boolValueOf, new e(gVar, 2));
        in.swiggy.android.analytics.interfaces.a aVarQ1 = gVar.Q0();
        String str10 = gVar.f58529e;
        if (aVar.f81610f == ShapeEnumData.SHAPE_HEXAGON) {
            str3 = "dinecash_plus_callout";
        } else {
            str3 = "restaurant_icon";
        }
        String str11 = str3;
        String string2 = JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("restaurantid", gVar.f58526a.getEntityId())));
        str4 = aVar.f81606a.f79601a;
        if (str4 == null) {
            str4 = "";
        }
        gVar.Q0().a(aVarQ1.s(str10, "entity_info_masthead", str11, 9999, string2, androidx.compose.ui.unit.a.q("callout_text", str4)));
        return bVar4;
    }

    public final in.swiggy.android.discovery.services.d I0() {
        in.swiggy.android.discovery.services.d dVar = this.q;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("clickNavigatorService");
        throw null;
    }

    public final in.swiggy.android.listingkit.utils.c K0(EntityShortInfoStyle entityShortInfoStyle) {
        FavouriteItemStyle dimensionItemStyle;
        FavouriteItemStyle dimensionItemStyle2;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f58537m;
        Dimension height = null;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        Dimension width = (entityShortInfoStyle == null || (dimensionItemStyle2 = entityShortInfoStyle.getDimensionItemStyle()) == null) ? null : dimensionItemStyle2.getWidth();
        if (entityShortInfoStyle != null && (dimensionItemStyle = entityShortInfoStyle.getDimensionItemStyle()) != null) {
            height = dimensionItemStyle.getHeight();
        }
        return new in.swiggy.android.listingkit.utils.c(cVar, width, height, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
    }

    public final in.swiggy.android.dls.imageloading.e M0(String str, boolean z, boolean z2) {
        in.swiggy.android.commonsui.utils.dls.j jVar = this.f58531g;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Dineout, null, null, z, z2, 190);
        in.swiggy.android.commonsui.utils.dls.i iVar = this.f58533i;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
        if (str == null) {
            return null;
        }
        try {
            if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
            }
        } catch (Exception unused) {
        }
        return new in.swiggy.android.dls.imageloading.e(str, aVarA, gVarC);
    }

    public final in.swiggy.android.analytics.gtm.c P0(AnalyticsData analyticsData, boolean z) {
        String clickObjectName;
        if (analyticsData == null) {
            return null;
        }
        in.swiggy.android.analytics.interfaces.a aVarQ0 = Q0();
        String screenName = analyticsData.getScreenName();
        if (screenName == null) {
            screenName = this.f58529e;
        }
        return aVarQ0.f(this.b, screenName, (!z ? (clickObjectName = analyticsData.getClickObjectName()) == null : (clickObjectName = analyticsData.getImpressionObjectName()) == null) ? clickObjectName : "entity_info_with_masthead_object_name", analyticsData.getValue(), analyticsData.getContext());
    }

    public final in.swiggy.android.analytics.interfaces.a Q0() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f58536l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final d0 R0() {
        d0 d0Var = this.y;
        if (d0Var != null) {
            return d0Var;
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    public final void T0() {
        in.swiggy.android.discovery.services.d dVarI0 = I0();
        EntityInfoWithMastheadData entityInfoWithMastheadData = this.f58526a;
        EntityShortInfoData info = entityInfoWithMastheadData.getInfo();
        ActionButtonData actionButtonData = info != null ? info.getActionButtonData() : null;
        String str = this.f58529e;
        str.getClass();
        BusinessLine businessLine = this.f58528d;
        businessLine.getClass();
        dVarI0.f42388a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.interfaces.i(actionButtonData, str, businessLine)));
        in.swiggy.android.analytics.interfaces.a aVarQ0 = Q0();
        AnalyticsData analyticsData = this.f58527c;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        Q0().d(aVarQ0.f(this.b, screenName, "entity_info_masthead", "call", JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("eid", entityInfoWithMastheadData.getEntityId())))));
    }

    public final void U0() {
        LocationInfo locationInfo;
        in.swiggy.android.listingkit.interfaces.k kVar = this.f58535k;
        if (kVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        EntityInfoWithMastheadData entityInfoWithMastheadData = this.f58526a;
        EntityShortInfoData info = entityInfoWithMastheadData.getInfo();
        in.swiggy.android.listingkit.interfaces.k.v(kVar, CTAData.TYPE_MAPS_DIRECTION, (info == null || (locationInfo = info.getLocationInfo()) == null) ? null : locationInfo.getNavigationUrl(), null, 4);
        in.swiggy.android.analytics.interfaces.a aVarQ0 = Q0();
        AnalyticsData analyticsData = this.f58527c;
        Q0().d(aVarQ0.f(this.b, analyticsData != null ? analyticsData.getScreenName() : null, "entity_info_masthead", "direction", JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("eid", entityInfoWithMastheadData.getEntityId())))));
    }

    public final void V0() {
        VideoCard videoCard = this.G;
        if (videoCard != null) {
            in.swiggy.android.discovery.services.d dVarI0 = I0();
            String videoId = videoCard.getVideoId();
            String thumbnail = videoCard.getThumbnail();
            String id = videoCard.getId();
            androidx.compose.ui.unit.a.u(videoId, thumbnail, id);
            dVarI0.f42388a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.interfaces.j(videoId, thumbnail, id)));
            in.swiggy.android.analytics.interfaces.a aVarQ0 = Q0();
            AnalyticsData analyticsData = this.f58527c;
            String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            String value = analyticsData != null ? analyticsData.getValue() : null;
            Pair pair = new Pair("videoId", videoCard.getVideoId());
            Pair pair2 = new Pair("state", "fullscreen");
            Pair pair3 = new Pair("volume", this.F ? "mute" : "unmute");
            Pair pair4 = new Pair("isVideo", Boolean.TRUE);
            Pair pair5 = new Pair("renderFlag", Boolean.valueOf(videoCard.getIsLoaded()));
            Media media = this.H;
            Q0().d(aVarQ0.f(1, screenName, "entity_image_full_screen", value, JSONObjectInstrumentation.toString(new JSONObject(p0.g(pair, pair2, pair3, pair4, pair5, new Pair("tag", media != null ? media.getTag() : null))))));
        }
    }

    public final in.swiggy.android.analytics.gtm.c X0() {
        String clickObjectName;
        String screenName;
        String value;
        Integer position;
        LocationInfo locationInfo;
        AdditionalInfoData additionalInfo;
        CTA cta;
        EntityShortInfoData info = this.f58526a.getInfo();
        AnalyticsData analytics = (info == null || (locationInfo = info.getLocationInfo()) == null || (additionalInfo = locationInfo.getAdditionalInfo()) == null || (cta = additionalInfo.getCta()) == null) ? null : cta.getAnalytics();
        if (analytics == null || (clickObjectName = analytics.getImpressionObjectName()) == null) {
            clickObjectName = analytics != null ? analytics.getClickObjectName() : null;
        }
        in.swiggy.android.analytics.interfaces.a aVarQ0 = Q0();
        if (analytics == null || (screenName = analytics.getScreenName()) == null) {
            screenName = this.f58529e;
        }
        String str = screenName;
        if (clickObjectName == null) {
            clickObjectName = "entity_info_masthead";
        }
        String str2 = clickObjectName;
        if (analytics == null || (value = analytics.getValue()) == null) {
            value = "outlet_switcher_dropdown";
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVarQ0.f((analytics == null || (position = analytics.getPosition()) == null) ? 9999 : position.intValue(), str, str2, value, analytics != null ? analytics.getContext() : null);
        cVarF.getClass();
        return cVarF;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        this.A = i2;
        if (i2 < 50) {
            this.F = in.swiggy.android.mxn.feature.home.video.f.W1;
            in.swiggy.android.mxn.feature.home.video.f fVar = this.E;
            if (fVar != null) {
                fVar.h();
                return;
            }
            return;
        }
        this.F = in.swiggy.android.mxn.feature.home.video.f.W1;
        in.swiggy.android.mxn.feature.home.video.f fVar2 = this.E;
        if (fVar2 != null) {
            fVar2.i();
        }
        in.swiggy.android.mxn.feature.home.video.f fVar3 = this.E;
        if (fVar3 != null) {
            fVar3.g(in.swiggy.android.mxn.feature.home.video.f.W1);
        }
    }

    @Override // in.swiggy.android.landingkit.viewmodels.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        io.reactivex.processors.b bVar = this.r;
        if (bVar != null) {
            this.z = (LambdaSubscriber) bVar.k(new in.swiggy.android.menupage.provider.c(new d(this, 1), 3));
        } else {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        Boolean boolValueOf;
        ShareData shareData;
        String shareUrl;
        FavouriteData favouriteData;
        Rating rating;
        List<String> cuisines;
        LocationInfo locationInfo;
        LocationInfo locationInfo2;
        TimingsInfoData timingsInfo;
        TextInfoV2 message;
        TimingsInfoData timingsInfo2;
        TextInfoV2 status;
        EntityInfoWithMastheadData entityInfoWithMastheadData = this.f58526a;
        EntityShortInfoData info = entityInfoWithMastheadData.getInfo();
        String title = (info == null || (timingsInfo2 = info.getTimingsInfo()) == null || (status = timingsInfo2.getStatus()) == null) ? null : status.getTitle();
        EntityShortInfoData info2 = entityInfoWithMastheadData.getInfo();
        String strM = w.m(title, " ", (info2 == null || (timingsInfo = info2.getTimingsInfo()) == null || (message = timingsInfo.getMessage()) == null) ? null : message.getTitle());
        in.swiggy.android.analytics.interfaces.a aVarQ0 = Q0();
        AnalyticsData analyticsData = this.f58527c;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        String value = analyticsData != null ? analyticsData.getValue() : null;
        EntityShortInfoData info3 = entityInfoWithMastheadData.getInfo();
        Pair pair = new Pair("entityName", info3 != null ? info3.getEntityName() : null);
        EntityShortInfoData info4 = entityInfoWithMastheadData.getInfo();
        Pair pair2 = new Pair(FeeDetail.FEE_TYPE_LONG_DISTANCE, (info4 == null || (locationInfo2 = info4.getLocationInfo()) == null) ? null : locationInfo2.getDistanceString());
        EntityShortInfoData info5 = entityInfoWithMastheadData.getInfo();
        Pair pair3 = new Pair("address", (info5 == null || (locationInfo = info5.getLocationInfo()) == null) ? null : locationInfo.getFormattedAddress());
        EntityShortInfoData info6 = entityInfoWithMastheadData.getInfo();
        Pair pair4 = new Pair("addressDropdownFlag", info6 != null ? info6.getHasMultipleOutlets() : null);
        EntityShortInfoData info7 = entityInfoWithMastheadData.getInfo();
        Pair pair5 = new Pair("vegIconFlag", info7 != null ? info7.getVegClassifier() : null);
        EntityShortInfoData info8 = entityInfoWithMastheadData.getInfo();
        Pair pair6 = new Pair("cuisine", (info8 == null || (cuisines = info8.getCuisines()) == null) ? null : CollectionsKt.b0(cuisines, ",", null, null, null, 62));
        EntityShortInfoData info9 = entityInfoWithMastheadData.getInfo();
        Pair pair7 = new Pair("cft", info9 != null ? info9.getCostForTwo() : null);
        Pair pair8 = new Pair("operationalTiming", strM);
        EntityShortInfoData info10 = entityInfoWithMastheadData.getInfo();
        Pair pair9 = new Pair("googleRating", (info10 == null || (rating = info10.getRating()) == null) ? null : rating.getValue());
        EntityShortInfoData info11 = entityInfoWithMastheadData.getInfo();
        Pair pair10 = new Pair("wishlistFlag", (info11 == null || (favouriteData = info11.getFavouriteData()) == null) ? null : Boolean.valueOf(favouriteData.isFavourite()));
        EntityShortInfoData info12 = entityInfoWithMastheadData.getInfo();
        if (info12 == null || (shareData = info12.getShareData()) == null || (shareUrl = shareData.getShareUrl()) == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(!(shareUrl.length() == 0));
        }
        aVarQ0.f(this.b, screenName, "entity_info_masthead", value, JSONObjectInstrumentation.toString(new JSONObject(p0.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, new Pair("shareFlag", boolValueOf)))));
        Q0().a(Q0().f(this.b, analyticsData != null ? analyticsData.getScreenName() : null, analyticsData != null ? analyticsData.getImpressionObjectName() : null, analyticsData != null ? analyticsData.getValue() : null, analyticsData != null ? analyticsData.getContext() : null));
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        ObservableBoolean observableBoolean;
        super.onRelease();
        LambdaSubscriber lambdaSubscriber = this.z;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        this.z = null;
        in.swiggy.android.composer.common.m mVar = this.D;
        if (mVar != null && (observableBoolean = this.C) != null) {
            observableBoolean.y3(mVar);
        }
        this.D = null;
        this.C = null;
        in.swiggy.android.mxn.feature.home.video.f fVar = this.E;
        if (fVar != null) {
            fVar.h();
        }
        in.swiggy.android.mxn.feature.home.video.f fVar2 = this.E;
        if (fVar2 != null) {
            fVar2.j();
            in.swiggy.android.apputils.interfaces.c cVar = fVar2.f59081i;
            if (cVar != null) {
                ((in.swiggy.android.utils.audio.b) cVar).b();
            }
            fVar2.A = null;
        }
        this.E = null;
    }
}
