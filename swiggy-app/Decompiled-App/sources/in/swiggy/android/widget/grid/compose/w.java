package in.swiggy.android.widget.grid.compose;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.home.model.AutoscrollType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.CollapseConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCollectionDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollBarInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.GridStoryDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderIconConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.MediaConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollBarStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.SectionIntro;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Style;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.widget.compose.kit.ComposeItemTheme;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class w extends in.swiggy.android.widget.compose.kit.o implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsData f71765a;
    public final GridEntity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f71767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.h f71768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f71769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f71770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.commons.relevance.b f71771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.perfmetrics.l f71772i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b2 f71773j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f71774k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f71775l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f71776m;
    public final Lazy n;
    public final kotlinx.coroutines.flow.q0 o;
    public final kotlinx.coroutines.flow.e0 p;

    /* JADX WARN: Code duplicated, block: B:107:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:122:0x0300  */
    /* JADX WARN: Code duplicated, block: B:132:0x031f  */
    /* JADX WARN: Code duplicated, block: B:182:0x03b2 A[Catch: all -> 0x03bc, TRY_LEAVE, TryCatch #0 {all -> 0x03bc, blocks: (B:179:0x03a4, B:180:0x03ac, B:182:0x03b2), top: B:819:0x03a4 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x03d8 A[LOOP:3: B:187:0x03d2->B:189:0x03d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:192:0x041f  */
    /* JADX WARN: Code duplicated, block: B:194:0x0437  */
    /* JADX WARN: Code duplicated, block: B:195:0x043a  */
    /* JADX WARN: Code duplicated, block: B:202:0x0484  */
    /* JADX WARN: Code duplicated, block: B:204:0x0493  */
    /* JADX WARN: Code duplicated, block: B:208:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:20:0x013c  */
    /* JADX WARN: Code duplicated, block: B:210:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:211:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:218:0x052a  */
    /* JADX WARN: Code duplicated, block: B:229:0x0542  */
    /* JADX WARN: Code duplicated, block: B:235:0x0598  */
    /* JADX WARN: Code duplicated, block: B:244:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:249:0x05da  */
    /* JADX WARN: Code duplicated, block: B:252:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:253:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:255:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:257:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:260:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:263:0x0603  */
    /* JADX WARN: Code duplicated, block: B:265:0x0606  */
    /* JADX WARN: Code duplicated, block: B:273:0x062d  */
    /* JADX WARN: Code duplicated, block: B:274:0x0632  */
    /* JADX WARN: Code duplicated, block: B:277:0x063b  */
    /* JADX WARN: Code duplicated, block: B:278:0x0640  */
    /* JADX WARN: Code duplicated, block: B:281:0x0649  */
    /* JADX WARN: Code duplicated, block: B:282:0x064e  */
    /* JADX WARN: Code duplicated, block: B:285:0x0655  */
    /* JADX WARN: Code duplicated, block: B:286:0x065a  */
    /* JADX WARN: Code duplicated, block: B:289:0x0665  */
    /* JADX WARN: Code duplicated, block: B:291:0x066b  */
    /* JADX WARN: Code duplicated, block: B:292:0x066e  */
    /* JADX WARN: Code duplicated, block: B:294:0x0671 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:295:0x0673  */
    /* JADX WARN: Code duplicated, block: B:297:0x067f  */
    /* JADX WARN: Code duplicated, block: B:300:0x068b  */
    /* JADX WARN: Code duplicated, block: B:303:0x0692  */
    /* JADX WARN: Code duplicated, block: B:305:0x0695 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:306:0x0697  */
    /* JADX WARN: Code duplicated, block: B:308:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:310:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:311:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:314:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:315:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:321:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:326:0x06de  */
    /* JADX WARN: Code duplicated, block: B:328:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:329:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:331:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:336:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:345:0x0714  */
    /* JADX WARN: Code duplicated, block: B:353:0x072f  */
    /* JADX WARN: Code duplicated, block: B:362:0x074c  */
    /* JADX WARN: Code duplicated, block: B:371:0x0765  */
    /* JADX WARN: Code duplicated, block: B:380:0x077e  */
    /* JADX WARN: Code duplicated, block: B:389:0x0797  */
    /* JADX WARN: Code duplicated, block: B:395:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:398:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:399:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:401:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:403:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:405:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:407:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:409:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:410:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:415:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:418:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:421:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:423:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:424:0x0801  */
    /* JADX WARN: Code duplicated, block: B:427:0x0809  */
    /* JADX WARN: Code duplicated, block: B:429:0x0810  */
    /* JADX WARN: Code duplicated, block: B:431:0x0816  */
    /* JADX WARN: Code duplicated, block: B:434:0x081e  */
    /* JADX WARN: Code duplicated, block: B:441:0x0833  */
    /* JADX WARN: Code duplicated, block: B:444:0x083b  */
    /* JADX WARN: Code duplicated, block: B:449:0x084a  */
    /* JADX WARN: Code duplicated, block: B:452:0x0852  */
    /* JADX WARN: Code duplicated, block: B:454:0x0859  */
    /* JADX WARN: Code duplicated, block: B:456:0x085f  */
    /* JADX WARN: Code duplicated, block: B:459:0x0867  */
    /* JADX WARN: Code duplicated, block: B:466:0x087c  */
    /* JADX WARN: Code duplicated, block: B:469:0x0884  */
    /* JADX WARN: Code duplicated, block: B:474:0x0893  */
    /* JADX WARN: Code duplicated, block: B:477:0x089b  */
    /* JADX WARN: Code duplicated, block: B:479:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:482:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:483:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:486:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:489:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:491:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:493:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:494:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:497:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:498:0x08da  */
    /* JADX WARN: Code duplicated, block: B:501:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:504:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:507:0x0901  */
    /* JADX WARN: Code duplicated, block: B:512:0x0913  */
    /* JADX WARN: Code duplicated, block: B:516:0x0920  */
    /* JADX WARN: Code duplicated, block: B:519:0x092c  */
    /* JADX WARN: Code duplicated, block: B:522:0x0939  */
    /* JADX WARN: Code duplicated, block: B:525:0x0946  */
    /* JADX WARN: Code duplicated, block: B:533:0x095c  */
    /* JADX WARN: Code duplicated, block: B:536:0x0965  */
    /* JADX WARN: Code duplicated, block: B:544:0x097b  */
    /* JADX WARN: Code duplicated, block: B:547:0x0984  */
    /* JADX WARN: Code duplicated, block: B:553:0x0994  */
    /* JADX WARN: Code duplicated, block: B:556:0x099d  */
    /* JADX WARN: Code duplicated, block: B:562:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:565:0x09b8  */
    /* JADX WARN: Code duplicated, block: B:568:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:571:0x09cb  */
    /* JADX WARN: Code duplicated, block: B:574:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:577:0x09de  */
    /* JADX WARN: Code duplicated, block: B:580:0x09e9  */
    /* JADX WARN: Code duplicated, block: B:583:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:586:0x09fc  */
    /* JADX WARN: Code duplicated, block: B:588:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:591:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:594:0x0a22  */
    /* JADX WARN: Code duplicated, block: B:595:0x0a25  */
    /* JADX WARN: Code duplicated, block: B:597:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:598:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:601:0x0a44  */
    /* JADX WARN: Code duplicated, block: B:602:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:606:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:615:0x0a70  */
    /* JADX WARN: Code duplicated, block: B:617:0x0a76  */
    /* JADX WARN: Code duplicated, block: B:618:0x0a7b  */
    /* JADX WARN: Code duplicated, block: B:620:0x0a7e  */
    /* JADX WARN: Code duplicated, block: B:621:0x0a83  */
    /* JADX WARN: Code duplicated, block: B:627:0x0a90  */
    /* JADX WARN: Code duplicated, block: B:629:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:631:0x0aa0  */
    /* JADX WARN: Code duplicated, block: B:632:0x0aa5  */
    /* JADX WARN: Code duplicated, block: B:634:0x0aa8  */
    /* JADX WARN: Code duplicated, block: B:640:0x0ab8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:641:0x0aba  */
    /* JADX WARN: Code duplicated, block: B:647:0x0acc  */
    /* JADX WARN: Code duplicated, block: B:649:0x0ad2  */
    /* JADX WARN: Code duplicated, block: B:652:0x0add  */
    /* JADX WARN: Code duplicated, block: B:660:0x0af2  */
    /* JADX WARN: Code duplicated, block: B:662:0x0af8  */
    /* JADX WARN: Code duplicated, block: B:667:0x0b09  */
    /* JADX WARN: Code duplicated, block: B:677:0x0b2d  */
    /* JADX WARN: Code duplicated, block: B:679:0x0b31  */
    /* JADX WARN: Code duplicated, block: B:681:0x0b36  */
    /* JADX WARN: Code duplicated, block: B:687:0x0b5d  */
    /* JADX WARN: Code duplicated, block: B:689:0x0b6c  */
    /* JADX WARN: Code duplicated, block: B:691:0x0b84  */
    /* JADX WARN: Code duplicated, block: B:701:0x0ba1  */
    /* JADX WARN: Code duplicated, block: B:702:0x0ba3  */
    /* JADX WARN: Code duplicated, block: B:707:0x0bb0  */
    /* JADX WARN: Code duplicated, block: B:709:0x0bb3  */
    /* JADX WARN: Code duplicated, block: B:711:0x0bb9  */
    /* JADX WARN: Code duplicated, block: B:714:0x0bc4  */
    /* JADX WARN: Code duplicated, block: B:716:0x0bc7  */
    /* JADX WARN: Code duplicated, block: B:718:0x0bce  */
    /* JADX WARN: Code duplicated, block: B:720:0x0bd4  */
    /* JADX WARN: Code duplicated, block: B:721:0x0bd6  */
    /* JADX WARN: Code duplicated, block: B:723:0x0bd9  */
    /* JADX WARN: Code duplicated, block: B:725:0x0bea  */
    /* JADX WARN: Code duplicated, block: B:727:0x0bf0  */
    /* JADX WARN: Code duplicated, block: B:734:0x0c08  */
    /* JADX WARN: Code duplicated, block: B:735:0x0c0f  */
    /* JADX WARN: Code duplicated, block: B:737:0x0c15  */
    /* JADX WARN: Code duplicated, block: B:738:0x0c18  */
    /* JADX WARN: Code duplicated, block: B:740:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:741:0x0c21  */
    /* JADX WARN: Code duplicated, block: B:743:0x0c24  */
    /* JADX WARN: Code duplicated, block: B:745:0x0c27  */
    /* JADX WARN: Code duplicated, block: B:747:0x0c32  */
    /* JADX WARN: Code duplicated, block: B:749:0x0c35  */
    /* JADX WARN: Code duplicated, block: B:751:0x0c3a  */
    /* JADX WARN: Code duplicated, block: B:752:0x0c3d  */
    /* JADX WARN: Code duplicated, block: B:754:0x0c42  */
    /* JADX WARN: Code duplicated, block: B:755:0x0c49  */
    /* JADX WARN: Code duplicated, block: B:761:0x0c5c  */
    /* JADX WARN: Code duplicated, block: B:763:0x0c5f  */
    /* JADX WARN: Code duplicated, block: B:768:0x0c6d  */
    /* JADX WARN: Code duplicated, block: B:770:0x0c73  */
    /* JADX WARN: Code duplicated, block: B:773:0x0c7f  */
    /* JADX WARN: Code duplicated, block: B:775:0x0c82  */
    /* JADX WARN: Code duplicated, block: B:776:0x0c89  */
    /* JADX WARN: Code duplicated, block: B:779:0x0c94  */
    /* JADX WARN: Code duplicated, block: B:782:0x0ca1  */
    /* JADX WARN: Code duplicated, block: B:784:0x0ca6  */
    /* JADX WARN: Code duplicated, block: B:797:0x0cce  */
    /* JADX WARN: Code duplicated, block: B:799:0x0cd2  */
    /* JADX WARN: Code duplicated, block: B:800:0x0cd6  */
    /* JADX WARN: Code duplicated, block: B:805:0x0ce4  */
    /* JADX WARN: Code duplicated, block: B:807:0x0ce7  */
    /* JADX WARN: Code duplicated, block: B:808:0x0ceb  */
    /* JADX WARN: Code duplicated, block: B:810:0x0cee  */
    /* JADX WARN: Code duplicated, block: B:811:0x0cf5  */
    /* JADX WARN: Code duplicated, block: B:814:0x0cfe  */
    /* JADX WARN: Multi-variable type inference failed */
    public w(AnalyticsData analyticsData, GridEntity gridEntity, Set set, in.swiggy.android.analytics.interfaces.a aVar, int i2, in.swiggy.android.widget.compose.kit.h hVar, in.swiggy.android.analytics.newrelic.b bVar, String str, in.swiggy.android.widget.commons.relevance.b bVar2, in.swiggy.android.perfmetrics.l lVar, b2 b2Var) {
        boolean z;
        p1 p1Var;
        List list;
        boolean z2;
        ThemeInfo defaultMode;
        String strConcat;
        String strConcat2;
        ThemeColorMode themeColorMode;
        ThemeColorMode themeColorMode2;
        ThemeInfo defaultMode2;
        Iterator it;
        ArrayList arrayList;
        Iterator it2;
        GridScrollDotIndicator scrollDotIndicator;
        b bVar3;
        ArrayList arrayList2;
        Iterator it3;
        WidgetTheme widgetTheme;
        ThemeType themeType;
        ComposeItemTheme composeItemTheme;
        String str2;
        GridScrollDotIndicator scrollDotIndicator2;
        h0 h0Var;
        p1 p1Var2;
        q1 q1Var;
        int durationInSec;
        int resetDurationInSec;
        GridHeaderData header;
        c0 c0VarU;
        SeparatorConfig separatorConfig;
        SeparatorStyle bottom;
        Style style;
        boolean z3;
        m1 m1Var;
        FooterEntity footer;
        boolean z4;
        b0 b0Var;
        GridItemOrderingUi gridItemOrderingUi;
        i0 i0Var;
        in.swiggy.android.tejas.feature.menu.offer.model.a aVar2;
        int size;
        in.swiggy.android.tejas.feature.menu.offer.model.a aVar3;
        Float fValueOf;
        List info;
        LabelEntity label;
        SearchLabel data;
        LabelSpacing padding;
        String text;
        CTA cta;
        LabelFont footerTypography;
        TextStyleV2 textStyleV2L0;
        DlsFontV2 dlsFontV2B0;
        LabelFont fontName;
        DlsFontV2 dlsFontV2B1;
        CTA cta2;
        TextColor textColorP;
        CtaMetaInfo meta;
        String ctaTextColor;
        CTA cta3;
        String str3;
        GridFooterTypeUi gridFooterTypeUi;
        FooterEntity footerEntity;
        h0 h0VarI;
        h0 h0Var2;
        String backgroundColor;
        CTA cta4;
        CtaMetaInfo meta2;
        CTA cta5;
        j jVar;
        CtaMetaInfo meta3;
        String ctaBorderColor;
        j jVar2;
        float borderRadius;
        LabelAlignment alignment;
        int i3;
        GridContentAlignmentUi gridContentAlignmentUi;
        int maxLines;
        CTA cta6;
        List<String> leadingAssetIds;
        CTA cta7;
        CtaMetaInfo meta4;
        SearchLabel searchLabel;
        LabelSpacing margin;
        CtaMetaInfo meta5;
        String ctaTextColor2;
        String textColorString;
        HeaderStyling headerStyling;
        LabelFont titleTypography;
        LabelFont subtitleTypography;
        LabelFont titleTypography2;
        boolean zD;
        LabelFont subtitleTypography2;
        boolean zD2;
        String title;
        String str4;
        String subtitle;
        String str5;
        String titleColor;
        String subtitleColor;
        String leadingText;
        String str6;
        MediaConfig mediaConfig;
        MediaConfig mediaConfig2;
        String imageId;
        String str7;
        in.swiggy.android.widget.griddishfirst.view.di.a e2Var;
        in.swiggy.android.widget.griddishfirst.view.di.a e2Var2;
        String str8;
        String str9;
        String str10;
        String str11;
        float fIntValue;
        LabelAlignment labelAlignment;
        int i4;
        GridContentAlignmentUi gridContentAlignmentUi2;
        boolean z5;
        CTA action;
        a0 a0VarG;
        CollapseConfig collapseConfig;
        boolean z6;
        CollapseConfig collapseConfig2;
        boolean z7;
        CollapseConfig collapseConfig3;
        String str12;
        CollapseConfig collapseConfig4;
        boolean z8;
        CollapseConfig collapseConfig5;
        boolean z9;
        CTA action2;
        String str13;
        CTA action3;
        String type;
        boolean z10;
        SectionIntro sectionIntro;
        k1 k1Var;
        TextInfoV2 text2;
        String title2;
        TextInfoV2 subText;
        String title3;
        ItemStyle dimension;
        in.swiggy.android.widget.griddishfirst.view.di.a aVarN0;
        in.swiggy.android.widget.griddishfirst.view.di.a aVarN1;
        ItemStyle dimension2;
        ItemStyle imageSize;
        in.swiggy.android.widget.griddishfirst.view.di.a e2Var3;
        ItemStyle imageSize2;
        in.swiggy.android.widget.griddishfirst.view.di.a e2Var4;
        PaddingInfo padding2;
        float fFloatValue;
        PaddingInfo padding3;
        float fFloatValue2;
        PaddingInfo padding4;
        float fFloatValue3;
        PaddingInfo padding5;
        float fFloatValue4;
        Float bottom2;
        Float end;
        Float top;
        Float start;
        String color;
        TextColor textColorP2;
        String color2;
        TextColor textColorP3;
        LabelFont font;
        DlsFontV2 dlsFontV2B2;
        TextStyleV2 textStyleV2L1;
        LabelFont font2;
        DlsFontV2 dlsFontV2B3;
        TextStyleV2 textStyleV2L2;
        Dimension height;
        Dimension width;
        Dimension height2;
        Dimension width2;
        String text3;
        CollapseConfig collapseConfig6;
        String collapseIcon;
        CollapseConfig collapseConfig7;
        Integer subtitleTopPadding;
        HeaderIconConfig headerIconConfig;
        String subHeadingSuffixIcon;
        HeaderIconConfig headerIconConfig2;
        String subHeadingPrefixIcon;
        HeaderIconConfig headerIconConfig3;
        String headingSuffixIcon;
        HeaderIconConfig headerIconConfig4;
        String headingPrefixIcon;
        ItemStyle imageStyle;
        Dimension height3;
        ItemStyle imageStyle2;
        Dimension width3;
        String upperCase;
        ScrollBarStyling scrollPadding;
        Padding padding6;
        ThemeInfo defaultMode3;
        final in.swiggy.android.widget.compose.kit.o oVar;
        final int i5;
        String textColor;
        String str14;
        TextColor textColorP4;
        Padding padding7;
        boolean z11 = hVar.f69879d;
        ThemeCategories themeCategories = hVar.r;
        analyticsData.getClass();
        set.getClass();
        aVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        b2Var.getClass();
        this.f71765a = analyticsData;
        this.b = gridEntity;
        this.f71766c = aVar;
        this.f71767d = i2;
        this.f71768e = hVar;
        this.f71769f = bVar;
        this.f71770g = str;
        this.f71771h = bVar2;
        this.f71772i = lVar;
        this.f71773j = b2Var;
        this.f71775l = new ArrayList();
        Lazy lazy = LazyKt.lazy(new s(this, 0));
        this.n = lazy;
        GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
        GridLayout layout = gridEntity.getData().getLayout();
        Set set2 = y.f71787a;
        boolean z12 = widgetItem instanceof in.swiggy.android.tejas.feature.menu.offer.model.a;
        if (z12 && str.equals("menu")) {
            layout = GridLayout.copy$default(layout, 0, 0, true, true, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new Padding(16.0f, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, new ContainerStyle(new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, new CornerRadius(20.0f, 20.0f, 20.0f, 20.0f), null, null, null, null, null, null, 506, null), null, false, null, new AutoscrollConfig(true, 2, 2, null, 8, null), null, new WidgetBorderStyle(new WidgetBorder("#D9D9D9", 1.0f), new WidgetBorder("#D9D9D9", 1.0f), new WidgetBorder("#D9D9D9", 1.0f), new WidgetBorder("#D9D9D9", 1.0f)), null, null, null, null, null, null, null, null, null, 16746627, null);
        }
        Padding containerPadding = layout.getContainerStyle().getContainerPadding();
        CardGrid data2 = gridEntity.getData();
        AutoscrollConfig autoscrollConfig = layout.getAutoscrollConfig();
        if (!Intrinsics.e(autoscrollConfig != null ? Boolean.valueOf(autoscrollConfig.isEnabled()) : null, Boolean.TRUE)) {
            z = false;
        } else if ((autoscrollConfig != null ? autoscrollConfig.getAutoScollType() : null) != AutoscrollType.CONTINUOUS) {
            z = true;
        } else {
            z = false;
        }
        boolean z13 = layout.getHorizontalScrollEnabled() || layout.getShouldSnap();
        GridScrollBarInfo scrollBarInfo = layout.getScrollBarInfo();
        if (scrollBarInfo == null) {
            p1Var = null;
        } else {
            scrollBarInfo = (z13 && layout.getScrollDotIndicator() == null) ? scrollBarInfo : null;
            if (scrollBarInfo != null) {
                int width4 = scrollBarInfo.getWidth();
                Integer numValueOf = width4 == 0 ? null : Integer.valueOf(width4);
                int iIntValue = numValueOf != null ? numValueOf.intValue() : 54;
                int height4 = scrollBarInfo.getHeight();
                Integer numValueOf2 = height4 == 0 ? null : Integer.valueOf(height4);
                int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 4;
                String scrollThumbColor = scrollBarInfo.getScrollThumbColor();
                String scrollTrackColor = scrollBarInfo.getScrollTrackColor();
                ScrollBarStyling scrollPadding2 = scrollBarInfo.getScrollPadding();
                p1Var = new p1(iIntValue, iIntValue2, scrollThumbColor, scrollTrackColor, (scrollPadding2 == null || (padding7 = scrollPadding2.getPadding()) == null) ? new h0(15) : new h0(padding7.getLeft(), padding7.getTop(), padding7.getRight(), padding7.getBottom()));
            } else {
                p1Var = null;
            }
        }
        boolean z14 = z;
        in.swiggy.android.widget.compose.kit.m mVar = new in.swiggy.android.widget.compose.kit.m(hVar, gridEntity, (Map) lazy.getF87262a(), hVar.t, hVar.r, null, false, 480);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : set) {
            if (((in.swiggy.android.widget.compose.kit.p) obj).a().contains(kotlin.jvm.internal.q.a(widgetItem.getClass()))) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            h(widgetItem, "no_grid_item_factory");
            list = EmptyList.f87280a;
        } else {
            Iterator it4 = arrayList3.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    list = null;
                    break;
                }
                List listB = ((in.swiggy.android.widget.compose.kit.p) it4.next()).b(widgetItem, layout, mVar);
                if (listB != null) {
                    list = listB;
                    break;
                }
            }
            if (list == null) {
                h(widgetItem, "grid_item_factory_returned_null");
                list = EmptyList.f87280a;
            }
        }
        List list2 = list;
        this.f71775l.addAll(list2);
        if ((CollectionsKt.p0(arrayList3) instanceof in.swiggy.android.widget.grid.compose.factory.b) && !list2.isEmpty() && list.size() < widgetItem.getItemsCount()) {
            h(widgetItem, "unsupported_child_variant");
        }
        BusinessLine businessLine = hVar.f69886k;
        if (businessLine == BusinessLine.Dineout || businessLine == BusinessLine.DigitalMenu) {
            z2 = true;
        } else {
            Map map = hVar.f69880e;
            if (!map.isEmpty()) {
                Iterator it5 = map.entrySet().iterator();
                while (true) {
                    if (it5.hasNext()) {
                        Map.Entry entry = (Map.Entry) it5.next();
                        kotlin.reflect.c cVar = (kotlin.reflect.c) entry.getKey();
                        String str15 = (String) entry.getValue();
                        if (Intrinsics.e(((kotlin.jvm.internal.f) cVar).f(), "NativeGridViewModelV2") && y.b.contains(str15)) {
                            z2 = true;
                        }
                    }
                }
            }
            z2 = false;
        }
        Regex regex = y.f71788c;
        themeCategories.getClass();
        WidgetTheme widgetTheme2 = layout.getWidgetTheme();
        if (z11) {
            if (widgetTheme2 != null) {
                defaultMode = widgetTheme2.getDarkMode();
            } else {
                defaultMode = null;
            }
        } else if (widgetTheme2 != null) {
            defaultMode = widgetTheme2.getDefaultMode();
        } else {
            defaultMode = null;
        }
        String backgroundColor2 = defaultMode != null ? defaultMode.getBackgroundColor() : null;
        if (backgroundColor2 == null) {
            strConcat = null;
        } else {
            String strX = StringsKt.X(backgroundColor2, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
            strX = regex.f(strX) ? strX : null;
            if (strX != null) {
                strConcat = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(strX);
            } else {
                strConcat = null;
            }
        }
        String containerColor = layout.getContainerStyle().getContainerColor();
        if (containerColor == null) {
            strConcat2 = null;
        } else {
            String strX2 = StringsKt.X(containerColor, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
            strX2 = regex.f(strX2) ? strX2 : null;
            if (strX2 != null) {
                strConcat2 = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(strX2);
            } else {
                strConcat2 = null;
            }
        }
        ThemeCategories themeCategories2 = ThemeCategories.THEME_GOURMET;
        String str16 = "#00000000";
        String str17 = themeCategories == themeCategories2 ? "#9902060C" : z2 ? "#00000000" : "#F2F3F7";
        String str18 = in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR;
        if (themeCategories == themeCategories2) {
            str16 = "#9902060C";
        } else if (!z2) {
            str16 = in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR;
        }
        str17 = strConcat != null ? strConcat : str17;
        if (strConcat2 != null) {
            strConcat = strConcat2;
        } else if (strConcat == null) {
            strConcat = str16;
        }
        h hVar2 = new h(str17, strConcat);
        if (str.equals("menu") && z12) {
            hVar2 = new h(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR, hVar2.b);
        }
        WidgetTheme widgetTheme3 = layout.getWidgetTheme();
        themeCategories.getClass();
        try {
            if (themeCategories != ThemeCategories.THEME_GOURMET) {
                ThemeType themeType2 = (widgetTheme3 == null || (defaultMode2 = widgetTheme3.getDefaultMode()) == null) ? null : defaultMode2.getThemeType();
                int i6 = themeType2 == null ? -1 : x.f71778a[themeType2.ordinal()];
                if (i6 != -1) {
                    if (i6 == 1) {
                        themeColorMode2 = z11 ? ThemeColorMode.GourmetDark : ThemeColorMode.Dark;
                    } else if (i6 == 2) {
                        themeColorMode2 = ThemeColorMode.Light;
                    } else {
                        androidx.work.impl.model.p.j();
                    }
                }
                themeColorMode = null;
                it = list.iterator();
                while (it.hasNext()) {
                    ((in.swiggy.android.widget.compose.kit.o) it.next()).init();
                }
                Iterable iterable = list;
                arrayList = new ArrayList(kotlin.collections.b0.q(iterable, 10));
                for (it2 = iterable.iterator(); it2.hasNext(); it2 = it2) {
                    c2 c2Var = (c2) ((in.swiggy.android.widget.compose.kit.o) it2.next()).b().getValue();
                    arrayList.add(new m(c2Var.k(), c2Var.m(), c2Var.j(), c2Var.getClass().getName()));
                    str18 = str18;
                }
                String str19 = str18;
                kotlinx.collections.immutable.b bVarJ0 = org.slf4j.helpers.g.j0(arrayList);
                scrollDotIndicator = layout.getScrollDotIndicator();
                if (scrollDotIndicator != null) {
                    int size2 = list.size();
                    int windowSize = scrollDotIndicator.getWindowSize();
                    float dotSpacing = scrollDotIndicator.getDotSpacing();
                    boolean showCount = scrollDotIndicator.getShowCount();
                    textColor = scrollDotIndicator.getTextColor();
                    if (textColor == null) {
                        str14 = "";
                    } else {
                        str14 = textColor;
                    }
                    a aVar4 = new a(scrollDotIndicator.getActiveHeight(), 1.0f, scrollDotIndicator.getActiveColor(), "#000000");
                    a aVar5 = new a(scrollDotIndicator.getInactiveMediumHeight(), 0.5f, scrollDotIndicator.getInactiveColor(), "#000000");
                    a aVar6 = new a(scrollDotIndicator.getInactiveSmallHeight(), 0.15f, scrollDotIndicator.getInactiveColor(), "#000000");
                    TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                    String textColor2 = scrollDotIndicator.getTextColor();
                    bVar3 = new b(size2, windowSize, dotSpacing, showCount, 10.0f, str14, aVar4, aVar5, aVar6, textStyleV2, (textColor2 != null || (textColorP4 = in.swiggy.android.instamart_widgets.di.a.P(textColor2, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : textColorP4);
                } else {
                    bVar3 = null;
                }
                String id = gridEntity.getData().getId();
                arrayList2 = new ArrayList(kotlin.collections.b0.q(iterable, 10));
                it3 = iterable.iterator();
                while (it3.hasNext()) {
                    oVar = (in.swiggy.android.widget.compose.kit.o) it3.next();
                    if (oVar instanceof in.swiggy.android.listingkit.interfaces.r) {
                        i5 = 0;
                        ((in.swiggy.android.listingkit.interfaces.r) oVar).g0(false);
                    } else {
                        i5 = 0;
                    }
                    Iterator it6 = it3;
                    final int i7 = 1;
                    final int i8 = 2;
                    arrayList2.add(new in.swiggy.android.widget.compose.kit.h0(oVar.b(), new Function1(this) { // from class: in.swiggy.android.widget.grid.compose.t
                        public final /* synthetic */ w b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i9 = i5;
                            in.swiggy.android.widget.compose.kit.o oVar2 = oVar;
                            w wVar = this.b;
                            switch (i9) {
                                case 0:
                                    in.swiggy.android.widget.compose.kit.b bVar4 = (in.swiggy.android.widget.compose.kit.b) obj2;
                                    bVar4.getClass();
                                    if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                        oVar2.c(bVar4);
                                    }
                                    break;
                                case 1:
                                    in.swiggy.android.widget.compose.kit.s0 s0Var = (in.swiggy.android.widget.compose.kit.s0) obj2;
                                    s0Var.getClass();
                                    if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                        oVar2.e(s0Var);
                                    }
                                    break;
                                default:
                                    in.swiggy.android.widget.compose.kit.w wVar2 = (in.swiggy.android.widget.compose.kit.w) obj2;
                                    wVar2.getClass();
                                    if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                        oVar2.d(wVar2);
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, new Function0(this) { // from class: in.swiggy.android.widget.grid.compose.u
                        public final /* synthetic */ w b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i9 = i5;
                            in.swiggy.android.widget.compose.kit.o oVar2 = oVar;
                            w wVar = this.b;
                            switch (i9) {
                                case 0:
                                    if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                        oVar2.n();
                                    }
                                    break;
                                default:
                                    if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                        oVar2.a();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, null, null, null, false, null, null, null, null, null, new Function0(this) { // from class: in.swiggy.android.widget.grid.compose.u
                        public final /* synthetic */ w b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i9 = i7;
                            in.swiggy.android.widget.compose.kit.o oVar2 = oVar;
                            w wVar = this.b;
                            switch (i9) {
                                case 0:
                                    if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                        oVar2.n();
                                    }
                                    break;
                                default:
                                    if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                        oVar2.a();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, new Function1(this) { // from class: in.swiggy.android.widget.grid.compose.t
                        public final /* synthetic */ w b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i9 = i7;
                            in.swiggy.android.widget.compose.kit.o oVar2 = oVar;
                            w wVar = this.b;
                            switch (i9) {
                                case 0:
                                    in.swiggy.android.widget.compose.kit.b bVar4 = (in.swiggy.android.widget.compose.kit.b) obj2;
                                    bVar4.getClass();
                                    if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                        oVar2.c(bVar4);
                                    }
                                    break;
                                case 1:
                                    in.swiggy.android.widget.compose.kit.s0 s0Var = (in.swiggy.android.widget.compose.kit.s0) obj2;
                                    s0Var.getClass();
                                    if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                        oVar2.e(s0Var);
                                    }
                                    break;
                                default:
                                    in.swiggy.android.widget.compose.kit.w wVar2 = (in.swiggy.android.widget.compose.kit.w) obj2;
                                    wVar2.getClass();
                                    if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                        oVar2.d(wVar2);
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, new Function1(this) { // from class: in.swiggy.android.widget.grid.compose.t
                        public final /* synthetic */ w b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i9 = i8;
                            in.swiggy.android.widget.compose.kit.o oVar2 = oVar;
                            w wVar = this.b;
                            switch (i9) {
                                case 0:
                                    in.swiggy.android.widget.compose.kit.b bVar4 = (in.swiggy.android.widget.compose.kit.b) obj2;
                                    bVar4.getClass();
                                    if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                        oVar2.c(bVar4);
                                    }
                                    break;
                                case 1:
                                    in.swiggy.android.widget.compose.kit.s0 s0Var = (in.swiggy.android.widget.compose.kit.s0) obj2;
                                    s0Var.getClass();
                                    if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                        oVar2.e(s0Var);
                                    }
                                    break;
                                default:
                                    in.swiggy.android.widget.compose.kit.w wVar2 = (in.swiggy.android.widget.compose.kit.w) obj2;
                                    wVar2.getClass();
                                    if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                        oVar2.d(wVar2);
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, null, 36856));
                    it3 = it6;
                }
                kotlinx.collections.immutable.b bVarJ1 = org.slf4j.helpers.g.j0(arrayList2);
                widgetTheme = layout.getWidgetTheme();
                if (widgetTheme != null || (defaultMode3 = widgetTheme.getDefaultMode()) == null) {
                    themeType = null;
                } else {
                    themeType = defaultMode3.getThemeType();
                }
                if (themeType != ThemeType.THEME_TYPE_DARK || themeCategories == ThemeCategories.THEME_GOURMET) {
                    composeItemTheme = ComposeItemTheme.Dark;
                } else {
                    composeItemTheme = hVar.f69886k == BusinessLine.Instamart ? ComposeItemTheme.InstamartLight : ComposeItemTheme.Light;
                }
                ComposeItemTheme composeItemTheme2 = composeItemTheme;
                int rows = layout.getRows();
                int columns = layout.getColumns();
                float itemSpacing = layout.getItemSpacing();
                float lineSpacing = layout.getLineSpacing();
                float left = layout.getWidgetPadding().getLeft();
                float top2 = layout.getWidgetPadding().getTop();
                float right = layout.getWidgetPadding().getRight();
                float bottom3 = layout.getWidgetPadding().getBottom();
                float left2 = containerPadding.getLeft();
                float top3 = containerPadding.getTop();
                float right2 = containerPadding.getRight();
                float bottom4 = containerPadding.getBottom();
                boolean horizontalScrollEnabled = layout.getHorizontalScrollEnabled();
                boolean shouldSnap = layout.getShouldSnap();
                if (z12 || !Intrinsics.e(str, "menu")) {
                    str2 = hVar2.f71606a;
                } else {
                    str2 = str19;
                }
                scrollDotIndicator2 = layout.getScrollDotIndicator();
                if (scrollDotIndicator2 != null || (scrollPadding = scrollDotIndicator2.getScrollPadding()) == null || (padding6 = scrollPadding.getPadding()) == null) {
                    h0Var = new h0(15);
                } else {
                    h0Var = new h0(padding6.getLeft(), padding6.getTop(), padding6.getRight(), padding6.getBottom());
                }
                h0 h0Var3 = h0Var;
                if (p1Var != null || list.size() <= 1) {
                    p1Var2 = null;
                } else {
                    p1Var2 = p1Var;
                }
                if (autoscrollConfig != null) {
                    durationInSec = autoscrollConfig.getDurationInSec();
                } else {
                    durationInSec = 0;
                }
                if (autoscrollConfig != null) {
                    resetDurationInSec = autoscrollConfig.getResetDurationInSec();
                } else {
                    resetDurationInSec = 0;
                }
                q1Var = new q1(durationInSec, resetDurationInSec, z14, z14);
                header = data2.getHeader();
                if (header == null) {
                    c0VarU = com.payu.crashlogger.e.U(data2.getHeader());
                } else {
                    header = y.e(header, widgetItem) ? header : null;
                    if (header != null) {
                        headerStyling = header.getHeaderStyling();
                        if ((headerStyling != null || (padding = headerStyling.getPadding()) == null) && (padding = header.getPadding()) == null) {
                        }
                        if (headerStyling != null) {
                            titleTypography = headerStyling.getTitleTypography();
                        } else {
                            titleTypography = null;
                        }
                        TextStyleV2 textStyleV2H = y.h(titleTypography, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD);
                        if (headerStyling != null) {
                            subtitleTypography = headerStyling.getSubtitleTypography();
                        } else {
                            subtitleTypography = null;
                        }
                        TextStyleV2 textStyleV2H2 = y.h(subtitleTypography, TextStyleV2.BODY1_NEUTRAL_REGULAR);
                        if (headerStyling != null) {
                            titleTypography2 = headerStyling.getTitleTypography();
                        } else {
                            titleTypography2 = null;
                        }
                        zD = y.d(titleTypography2);
                        if (headerStyling != null) {
                            subtitleTypography2 = headerStyling.getSubtitleTypography();
                        } else {
                            subtitleTypography2 = null;
                        }
                        zD2 = y.d(subtitleTypography2);
                        title = header.getTitle();
                        if (title == null) {
                            str4 = null;
                        } else {
                            if (StringsKt.T(title)) {
                                upperCase = null;
                            } else {
                                upperCase = title;
                            }
                            if (upperCase != null) {
                                if (zD) {
                                    upperCase = upperCase.toUpperCase(Locale.ROOT);
                                    upperCase.getClass();
                                }
                                str4 = upperCase;
                            } else {
                                str4 = null;
                            }
                        }
                        String title4 = header.getTitle();
                        subtitle = header.getSubtitle();
                        if (subtitle == null) {
                            str5 = null;
                        } else {
                            subtitle = StringsKt.T(subtitle) ? null : subtitle;
                            if (subtitle != null) {
                                if (zD2) {
                                    subtitle = subtitle.toUpperCase(Locale.ROOT);
                                    subtitle.getClass();
                                }
                                str5 = subtitle;
                            } else {
                                str5 = null;
                            }
                        }
                        if (headerStyling != null) {
                            titleColor = headerStyling.getTitleColor();
                        } else {
                            titleColor = null;
                        }
                        TextColor textColorC = in.swiggy.android.dlsutils.e.c(titleColor, "text_color_highest_emphasis");
                        if (headerStyling != null) {
                            subtitleColor = headerStyling.getSubtitleColor();
                        } else {
                            subtitleColor = null;
                        }
                        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(subtitleColor, "text_color_med_emphasis");
                        leadingText = header.getLeadingText();
                        if (leadingText != null || StringsKt.T(leadingText)) {
                            str6 = null;
                        } else {
                            str6 = leadingText;
                        }
                        mediaConfig = header.getMediaConfig();
                        if (mediaConfig != null || (imageId = mediaConfig.getCreativeId()) == null) {
                            mediaConfig2 = header.getMediaConfig();
                            if (mediaConfig2 != null) {
                                imageId = mediaConfig2.getThumbnailId();
                            } else {
                                imageId = null;
                            }
                            if (imageId == null) {
                                imageId = header.getImageId();
                            }
                        }
                        if (imageId != null || StringsKt.T(imageId)) {
                            str7 = null;
                        } else {
                            str7 = imageId;
                        }
                        if (headerStyling != null || (imageStyle2 = headerStyling.getImageStyle()) == null || (width3 = imageStyle2.getWidth()) == null) {
                            e2Var = new e2(40.0f);
                        } else {
                            e2Var = in.swiggy.android.orderdetails.utils.b.n0(width3);
                        }
                        in.swiggy.android.widget.griddishfirst.view.di.a aVar7 = e2Var;
                        if (headerStyling != null || (imageStyle = headerStyling.getImageStyle()) == null || (height3 = imageStyle.getHeight()) == null) {
                            e2Var2 = new e2(40.0f);
                        } else {
                            e2Var2 = in.swiggy.android.orderdetails.utils.b.n0(height3);
                        }
                        in.swiggy.android.widget.griddishfirst.view.di.a aVar8 = e2Var2;
                        if (headerStyling != null || (headerIconConfig4 = headerStyling.getHeaderIconConfig()) == null || (headingPrefixIcon = headerIconConfig4.getHeadingPrefixIcon()) == null || StringsKt.T(headingPrefixIcon)) {
                            str8 = null;
                        } else {
                            str8 = headingPrefixIcon;
                        }
                        if (headerStyling != null || (headerIconConfig3 = headerStyling.getHeaderIconConfig()) == null || (headingSuffixIcon = headerIconConfig3.getHeadingSuffixIcon()) == null || StringsKt.T(headingSuffixIcon)) {
                            str9 = null;
                        } else {
                            str9 = headingSuffixIcon;
                        }
                        if (headerStyling != null || (headerIconConfig2 = headerStyling.getHeaderIconConfig()) == null || (subHeadingPrefixIcon = headerIconConfig2.getSubHeadingPrefixIcon()) == null || StringsKt.T(subHeadingPrefixIcon)) {
                            str10 = null;
                        } else {
                            str10 = subHeadingPrefixIcon;
                        }
                        if (headerStyling != null || (headerIconConfig = headerStyling.getHeaderIconConfig()) == null || (subHeadingSuffixIcon = headerIconConfig.getSubHeadingSuffixIcon()) == null || StringsKt.T(subHeadingSuffixIcon)) {
                            str11 = null;
                        } else {
                            str11 = subHeadingSuffixIcon;
                        }
                        h0 h0VarI2 = y.i(padding);
                        if (headerStyling != null || (subtitleTopPadding = headerStyling.getSubtitleTopPadding()) == null) {
                            fIntValue = 0.0f;
                        } else {
                            fIntValue = subtitleTopPadding.intValue();
                        }
                        String backgroundColor3 = header.getBackgroundColor();
                        if (headerStyling != null) {
                            labelAlignment = headerStyling.getLabelAlignment();
                        } else {
                            labelAlignment = null;
                        }
                        if (labelAlignment == null) {
                            i4 = -1;
                        } else {
                            i4 = v.f71763a[labelAlignment.ordinal()];
                        }
                        if (i4 != 1) {
                            gridContentAlignmentUi2 = GridContentAlignmentUi.Center;
                        } else if (i4 != 2) {
                            gridContentAlignmentUi2 = GridContentAlignmentUi.Start;
                        } else {
                            gridContentAlignmentUi2 = GridContentAlignmentUi.End;
                        }
                        GridContentAlignmentUi gridContentAlignmentUi3 = gridContentAlignmentUi2;
                        if (headerStyling == null && headerStyling.getShowSeparator()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        action = header.getAction();
                        if (action == null) {
                            a0VarG = null;
                        } else {
                            action = kotlin.text.x.q(action.getType(), CTAData.TYPE_TRANSITION, true) ? null : action;
                            if (action != null) {
                                a0VarG = y.g(action);
                            } else {
                                a0VarG = null;
                            }
                        }
                        collapseConfig = header.getCollapseConfig();
                        if (collapseConfig != null) {
                            z6 = true;
                            boolean z15 = collapseConfig.getEnabled();
                            collapseConfig2 = header.getCollapseConfig();
                            if (collapseConfig2 == null && collapseConfig2.getEnabled() == z6 && (collapseConfig7 = header.getCollapseConfig()) != null && collapseConfig7.isCollapsed() == z6) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            collapseConfig3 = header.getCollapseConfig();
                            if (collapseConfig3 != null || (collapseIcon = collapseConfig3.getCollapseIcon()) == null || StringsKt.T(collapseIcon)) {
                                str12 = null;
                            } else {
                                str12 = collapseIcon;
                            }
                            collapseConfig4 = header.getCollapseConfig();
                            if (collapseConfig4 != null) {
                                z8 = true;
                                boolean z16 = collapseConfig4.getEnabled();
                                collapseConfig5 = header.getCollapseConfig();
                                if (collapseConfig5 == null && collapseConfig5.getEnabled() == z8 && (collapseConfig6 = header.getCollapseConfig()) != null && collapseConfig6.isCollapsed() == z8) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                action2 = header.getAction();
                                if (action2 != null || (text3 = action2.getText()) == null || StringsKt.T(text3)) {
                                    str13 = null;
                                } else {
                                    str13 = text3;
                                }
                                action3 = header.getAction();
                                if (action3 != null) {
                                    type = action3.getType();
                                } else {
                                    type = null;
                                }
                                if (!kotlin.text.x.q(type, CTAData.TYPE_TRANSITION, true)) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                sectionIntro = header.getSectionIntro();
                                if (sectionIntro == null) {
                                    k1Var = null;
                                } else {
                                    sectionIntro = widgetItem instanceof DineoutRestaurantSection ? sectionIntro : null;
                                    if (sectionIntro != null) {
                                        text2 = sectionIntro.getText();
                                        if (text2 != null) {
                                            title2 = text2.getTitle();
                                        } else {
                                            title2 = null;
                                        }
                                        subText = sectionIntro.getSubText();
                                        if (subText != null) {
                                            title3 = subText.getTitle();
                                        } else {
                                            title3 = null;
                                        }
                                        String imageId2 = sectionIntro.getImageId();
                                        String backgroundImageId = sectionIntro.getBackgroundImageId();
                                        dimension = sectionIntro.getDimension();
                                        aVarN0 = l2.b;
                                        if (dimension != null || (width2 = dimension.getWidth()) == null) {
                                            aVarN1 = aVarN0;
                                        } else {
                                            aVarN1 = in.swiggy.android.orderdetails.utils.b.n0(width2);
                                        }
                                        dimension2 = sectionIntro.getDimension();
                                        if (dimension2 != null && (height2 = dimension2.getHeight()) != null) {
                                            aVarN0 = in.swiggy.android.orderdetails.utils.b.n0(height2);
                                        }
                                        in.swiggy.android.widget.griddishfirst.view.di.a aVar9 = aVarN0;
                                        imageSize = sectionIntro.getImageSize();
                                        if (imageSize != null || (width = imageSize.getWidth()) == null) {
                                            e2Var3 = new e2(40.0f);
                                        } else {
                                            e2Var3 = in.swiggy.android.orderdetails.utils.b.n0(width);
                                        }
                                        in.swiggy.android.widget.griddishfirst.view.di.a aVar10 = e2Var3;
                                        imageSize2 = sectionIntro.getImageSize();
                                        if (imageSize2 != null || (height = imageSize2.getHeight()) == null) {
                                            e2Var4 = new e2(40.0f);
                                        } else {
                                            e2Var4 = in.swiggy.android.orderdetails.utils.b.n0(height);
                                        }
                                        TextInfoV2 text4 = sectionIntro.getText();
                                        TextStyleV2 textStyleV3 = (text4 != null || (font2 = text4.getFont()) == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(font2, null)) == null || (textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3)) == null) ? TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM : textStyleV2L2;
                                        TextInfoV2 subText2 = sectionIntro.getSubText();
                                        TextStyleV2 textStyleV4 = (subText2 != null || (font = subText2.getFont()) == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : textStyleV2L1;
                                        TextInfoV2 text5 = sectionIntro.getText();
                                        TextColor textColor3 = (text5 != null || (color2 = text5.getColor()) == null || (textColorP3 = in.swiggy.android.instamart_widgets.di.a.P(color2, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP3;
                                        TextInfoV2 subText3 = sectionIntro.getSubText();
                                        TextColor textColor4 = (subText3 != null || (color = subText3.getColor()) == null || (textColorP2 = in.swiggy.android.instamart_widgets.di.a.P(color, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP2;
                                        padding2 = sectionIntro.getPadding();
                                        if (padding2 != null || (start = padding2.getStart()) == null) {
                                            fFloatValue = 16.0f;
                                        } else {
                                            fFloatValue = start.floatValue();
                                        }
                                        padding3 = sectionIntro.getPadding();
                                        if (padding3 != null || (top = padding3.getTop()) == null) {
                                            fFloatValue2 = 0.0f;
                                        } else {
                                            fFloatValue2 = top.floatValue();
                                        }
                                        padding4 = sectionIntro.getPadding();
                                        if (padding4 != null || (end = padding4.getEnd()) == null) {
                                            fFloatValue3 = 12.0f;
                                        } else {
                                            fFloatValue3 = end.floatValue();
                                        }
                                        padding5 = sectionIntro.getPadding();
                                        if (padding5 != null || (bottom2 = padding5.getBottom()) == null) {
                                            fFloatValue4 = 0.0f;
                                        } else {
                                            fFloatValue4 = bottom2.floatValue();
                                        }
                                        k1Var = new k1(title2, title3, imageId2, backgroundImageId, aVarN1, aVar9, aVar10, e2Var4, textStyleV3, textStyleV4, textColor3, textColor4, new h0(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4));
                                    } else {
                                        k1Var = null;
                                    }
                                }
                                c0VarU = new c0(str4, title4, str5, str6, str7, aVar7, aVar8, str8, str9, str10, str11, textStyleV2H, textStyleV2H2, textColorC, textColorC2, h0VarI2, fIntValue, backgroundColor3, gridContentAlignmentUi3, z5, a0VarG, z15, z7, str12, k1Var, z16, z9, str13, z10);
                            } else {
                                z8 = true;
                            }
                            collapseConfig5 = header.getCollapseConfig();
                            if (collapseConfig5 == null) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            action2 = header.getAction();
                            if (action2 != null) {
                                str13 = null;
                            } else {
                                str13 = null;
                            }
                            action3 = header.getAction();
                            if (action3 != null) {
                                type = action3.getType();
                            } else {
                                type = null;
                            }
                            if (!kotlin.text.x.q(type, CTAData.TYPE_TRANSITION, true)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            sectionIntro = header.getSectionIntro();
                            if (sectionIntro == null) {
                                k1Var = null;
                            } else {
                                if (widgetItem instanceof DineoutRestaurantSection) {
                                }
                                if (sectionIntro != null) {
                                    text2 = sectionIntro.getText();
                                    if (text2 != null) {
                                        title2 = text2.getTitle();
                                    } else {
                                        title2 = null;
                                    }
                                    subText = sectionIntro.getSubText();
                                    if (subText != null) {
                                        title3 = subText.getTitle();
                                    } else {
                                        title3 = null;
                                    }
                                    String imageId3 = sectionIntro.getImageId();
                                    String backgroundImageId2 = sectionIntro.getBackgroundImageId();
                                    dimension = sectionIntro.getDimension();
                                    aVarN0 = l2.b;
                                    if (dimension != null) {
                                        aVarN1 = aVarN0;
                                    } else {
                                        aVarN1 = aVarN0;
                                    }
                                    dimension2 = sectionIntro.getDimension();
                                    if (dimension2 != null) {
                                        aVarN0 = in.swiggy.android.orderdetails.utils.b.n0(height2);
                                    }
                                    in.swiggy.android.widget.griddishfirst.view.di.a aVar11 = aVarN0;
                                    imageSize = sectionIntro.getImageSize();
                                    if (imageSize != null) {
                                        e2Var3 = new e2(40.0f);
                                    } else {
                                        e2Var3 = new e2(40.0f);
                                    }
                                    in.swiggy.android.widget.griddishfirst.view.di.a aVar12 = e2Var3;
                                    imageSize2 = sectionIntro.getImageSize();
                                    if (imageSize2 != null) {
                                        e2Var4 = new e2(40.0f);
                                    } else {
                                        e2Var4 = new e2(40.0f);
                                    }
                                    TextInfoV2 text6 = sectionIntro.getText();
                                    TextStyleV2 textStyleV5 = (text6 != null || (font2 = text6.getFont()) == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(font2, null)) == null || (textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3)) == null) ? TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM : textStyleV2L2;
                                    TextInfoV2 subText4 = sectionIntro.getSubText();
                                    TextStyleV2 textStyleV6 = (subText4 != null || (font = subText4.getFont()) == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : textStyleV2L1;
                                    TextInfoV2 text7 = sectionIntro.getText();
                                    TextColor textColor5 = (text7 != null || (color2 = text7.getColor()) == null || (textColorP3 = in.swiggy.android.instamart_widgets.di.a.P(color2, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP3;
                                    TextInfoV2 subText5 = sectionIntro.getSubText();
                                    TextColor textColor6 = (subText5 != null || (color = subText5.getColor()) == null || (textColorP2 = in.swiggy.android.instamart_widgets.di.a.P(color, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP2;
                                    padding2 = sectionIntro.getPadding();
                                    if (padding2 != null) {
                                        fFloatValue = 16.0f;
                                    } else {
                                        fFloatValue = 16.0f;
                                    }
                                    padding3 = sectionIntro.getPadding();
                                    if (padding3 != null) {
                                        fFloatValue2 = 0.0f;
                                    } else {
                                        fFloatValue2 = 0.0f;
                                    }
                                    padding4 = sectionIntro.getPadding();
                                    if (padding4 != null) {
                                        fFloatValue3 = 12.0f;
                                    } else {
                                        fFloatValue3 = 12.0f;
                                    }
                                    padding5 = sectionIntro.getPadding();
                                    if (padding5 != null) {
                                        fFloatValue4 = 0.0f;
                                    } else {
                                        fFloatValue4 = 0.0f;
                                    }
                                    k1Var = new k1(title2, title3, imageId3, backgroundImageId2, aVarN1, aVar11, aVar12, e2Var4, textStyleV5, textStyleV6, textColor5, textColor6, new h0(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4));
                                } else {
                                    k1Var = null;
                                }
                            }
                            c0VarU = new c0(str4, title4, str5, str6, str7, aVar7, aVar8, str8, str9, str10, str11, textStyleV2H, textStyleV2H2, textColorC, textColorC2, h0VarI2, fIntValue, backgroundColor3, gridContentAlignmentUi3, z5, a0VarG, z15, z7, str12, k1Var, z16, z9, str13, z10);
                        } else {
                            z6 = true;
                        }
                        collapseConfig2 = header.getCollapseConfig();
                        if (collapseConfig2 == null) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        collapseConfig3 = header.getCollapseConfig();
                        if (collapseConfig3 != null) {
                            str12 = null;
                        } else {
                            str12 = null;
                        }
                        collapseConfig4 = header.getCollapseConfig();
                        if (collapseConfig4 != null) {
                            z8 = true;
                            if (collapseConfig4.getEnabled()) {
                            }
                            collapseConfig5 = header.getCollapseConfig();
                            if (collapseConfig5 == null) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            action2 = header.getAction();
                            if (action2 != null) {
                                str13 = null;
                            } else {
                                str13 = null;
                            }
                            action3 = header.getAction();
                            if (action3 != null) {
                                type = action3.getType();
                            } else {
                                type = null;
                            }
                            if (!kotlin.text.x.q(type, CTAData.TYPE_TRANSITION, true)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            sectionIntro = header.getSectionIntro();
                            if (sectionIntro == null) {
                                k1Var = null;
                            } else {
                                if (widgetItem instanceof DineoutRestaurantSection) {
                                }
                                if (sectionIntro != null) {
                                    text2 = sectionIntro.getText();
                                    if (text2 != null) {
                                        title2 = text2.getTitle();
                                    } else {
                                        title2 = null;
                                    }
                                    subText = sectionIntro.getSubText();
                                    if (subText != null) {
                                        title3 = subText.getTitle();
                                    } else {
                                        title3 = null;
                                    }
                                    String imageId4 = sectionIntro.getImageId();
                                    String backgroundImageId3 = sectionIntro.getBackgroundImageId();
                                    dimension = sectionIntro.getDimension();
                                    aVarN0 = l2.b;
                                    if (dimension != null) {
                                        aVarN1 = aVarN0;
                                    } else {
                                        aVarN1 = aVarN0;
                                    }
                                    dimension2 = sectionIntro.getDimension();
                                    if (dimension2 != null) {
                                        aVarN0 = in.swiggy.android.orderdetails.utils.b.n0(height2);
                                    }
                                    in.swiggy.android.widget.griddishfirst.view.di.a aVar13 = aVarN0;
                                    imageSize = sectionIntro.getImageSize();
                                    if (imageSize != null) {
                                        e2Var3 = new e2(40.0f);
                                    } else {
                                        e2Var3 = new e2(40.0f);
                                    }
                                    in.swiggy.android.widget.griddishfirst.view.di.a aVar14 = e2Var3;
                                    imageSize2 = sectionIntro.getImageSize();
                                    if (imageSize2 != null) {
                                        e2Var4 = new e2(40.0f);
                                    } else {
                                        e2Var4 = new e2(40.0f);
                                    }
                                    TextInfoV2 text8 = sectionIntro.getText();
                                    TextStyleV2 textStyleV7 = (text8 != null || (font2 = text8.getFont()) == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(font2, null)) == null || (textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3)) == null) ? TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM : textStyleV2L2;
                                    TextInfoV2 subText6 = sectionIntro.getSubText();
                                    TextStyleV2 textStyleV8 = (subText6 != null || (font = subText6.getFont()) == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : textStyleV2L1;
                                    TextInfoV2 text9 = sectionIntro.getText();
                                    TextColor textColor7 = (text9 != null || (color2 = text9.getColor()) == null || (textColorP3 = in.swiggy.android.instamart_widgets.di.a.P(color2, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP3;
                                    TextInfoV2 subText7 = sectionIntro.getSubText();
                                    TextColor textColor8 = (subText7 != null || (color = subText7.getColor()) == null || (textColorP2 = in.swiggy.android.instamart_widgets.di.a.P(color, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP2;
                                    padding2 = sectionIntro.getPadding();
                                    if (padding2 != null) {
                                        fFloatValue = 16.0f;
                                    } else {
                                        fFloatValue = 16.0f;
                                    }
                                    padding3 = sectionIntro.getPadding();
                                    if (padding3 != null) {
                                        fFloatValue2 = 0.0f;
                                    } else {
                                        fFloatValue2 = 0.0f;
                                    }
                                    padding4 = sectionIntro.getPadding();
                                    if (padding4 != null) {
                                        fFloatValue3 = 12.0f;
                                    } else {
                                        fFloatValue3 = 12.0f;
                                    }
                                    padding5 = sectionIntro.getPadding();
                                    if (padding5 != null) {
                                        fFloatValue4 = 0.0f;
                                    } else {
                                        fFloatValue4 = 0.0f;
                                    }
                                    k1Var = new k1(title2, title3, imageId4, backgroundImageId3, aVarN1, aVar13, aVar14, e2Var4, textStyleV7, textStyleV8, textColor7, textColor8, new h0(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4));
                                } else {
                                    k1Var = null;
                                }
                            }
                            c0VarU = new c0(str4, title4, str5, str6, str7, aVar7, aVar8, str8, str9, str10, str11, textStyleV2H, textStyleV2H2, textColorC, textColorC2, h0VarI2, fIntValue, backgroundColor3, gridContentAlignmentUi3, z5, a0VarG, z15, z7, str12, k1Var, z16, z9, str13, z10);
                        } else {
                            z8 = true;
                        }
                        collapseConfig5 = header.getCollapseConfig();
                        if (collapseConfig5 == null) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        action2 = header.getAction();
                        if (action2 != null) {
                            str13 = null;
                        } else {
                            str13 = null;
                        }
                        action3 = header.getAction();
                        if (action3 != null) {
                            type = action3.getType();
                        } else {
                            type = null;
                        }
                        if (!kotlin.text.x.q(type, CTAData.TYPE_TRANSITION, true)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        sectionIntro = header.getSectionIntro();
                        if (sectionIntro == null) {
                            k1Var = null;
                        } else {
                            if (widgetItem instanceof DineoutRestaurantSection) {
                            }
                            if (sectionIntro != null) {
                                text2 = sectionIntro.getText();
                                if (text2 != null) {
                                    title2 = text2.getTitle();
                                } else {
                                    title2 = null;
                                }
                                subText = sectionIntro.getSubText();
                                if (subText != null) {
                                    title3 = subText.getTitle();
                                } else {
                                    title3 = null;
                                }
                                String imageId5 = sectionIntro.getImageId();
                                String backgroundImageId4 = sectionIntro.getBackgroundImageId();
                                dimension = sectionIntro.getDimension();
                                aVarN0 = l2.b;
                                if (dimension != null) {
                                    aVarN1 = aVarN0;
                                } else {
                                    aVarN1 = aVarN0;
                                }
                                dimension2 = sectionIntro.getDimension();
                                if (dimension2 != null) {
                                    aVarN0 = in.swiggy.android.orderdetails.utils.b.n0(height2);
                                }
                                in.swiggy.android.widget.griddishfirst.view.di.a aVar15 = aVarN0;
                                imageSize = sectionIntro.getImageSize();
                                if (imageSize != null) {
                                    e2Var3 = new e2(40.0f);
                                } else {
                                    e2Var3 = new e2(40.0f);
                                }
                                in.swiggy.android.widget.griddishfirst.view.di.a aVar16 = e2Var3;
                                imageSize2 = sectionIntro.getImageSize();
                                if (imageSize2 != null) {
                                    e2Var4 = new e2(40.0f);
                                } else {
                                    e2Var4 = new e2(40.0f);
                                }
                                TextInfoV2 text10 = sectionIntro.getText();
                                TextStyleV2 textStyleV9 = (text10 != null || (font2 = text10.getFont()) == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(font2, null)) == null || (textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3)) == null) ? TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM : textStyleV2L2;
                                TextInfoV2 subText8 = sectionIntro.getSubText();
                                TextStyleV2 textStyleV10 = (subText8 != null || (font = subText8.getFont()) == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : textStyleV2L1;
                                TextInfoV2 text11 = sectionIntro.getText();
                                TextColor textColor9 = (text11 != null || (color2 = text11.getColor()) == null || (textColorP3 = in.swiggy.android.instamart_widgets.di.a.P(color2, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP3;
                                TextInfoV2 subText9 = sectionIntro.getSubText();
                                TextColor textColor10 = (subText9 != null || (color = subText9.getColor()) == null || (textColorP2 = in.swiggy.android.instamart_widgets.di.a.P(color, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP2;
                                padding2 = sectionIntro.getPadding();
                                if (padding2 != null) {
                                    fFloatValue = 16.0f;
                                } else {
                                    fFloatValue = 16.0f;
                                }
                                padding3 = sectionIntro.getPadding();
                                if (padding3 != null) {
                                    fFloatValue2 = 0.0f;
                                } else {
                                    fFloatValue2 = 0.0f;
                                }
                                padding4 = sectionIntro.getPadding();
                                if (padding4 != null) {
                                    fFloatValue3 = 12.0f;
                                } else {
                                    fFloatValue3 = 12.0f;
                                }
                                padding5 = sectionIntro.getPadding();
                                if (padding5 != null) {
                                    fFloatValue4 = 0.0f;
                                } else {
                                    fFloatValue4 = 0.0f;
                                }
                                k1Var = new k1(title2, title3, imageId5, backgroundImageId4, aVarN1, aVar15, aVar16, e2Var4, textStyleV9, textStyleV10, textColor9, textColor10, new h0(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4));
                            } else {
                                k1Var = null;
                            }
                        }
                        c0VarU = new c0(str4, title4, str5, str6, str7, aVar7, aVar8, str8, str9, str10, str11, textStyleV2H, textStyleV2H2, textColorC, textColorC2, h0VarI2, fIntValue, backgroundColor3, gridContentAlignmentUi3, z5, a0VarG, z15, z7, str12, k1Var, z16, z9, str13, z10);
                    } else {
                        c0VarU = com.payu.crashlogger.e.U(data2.getHeader());
                    }
                }
                c0 c0Var = c0VarU;
                separatorConfig = layout.getSeparatorConfig();
                if (separatorConfig == null) {
                    m1Var = null;
                } else {
                    l1 l1VarV = in.swiggy.android.discovery.b.V(separatorConfig.getTop(), false);
                    SeparatorStyle bottom5 = separatorConfig.getBottom();
                    bottom = separatorConfig.getBottom();
                    if (bottom != null) {
                        style = bottom.getStyle();
                    } else {
                        style = null;
                    }
                    if (style == Style.DASHED) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    m1Var = new m1(l1VarV, in.swiggy.android.discovery.b.V(bottom5, z3));
                }
                footer = data2.getFooter();
                if (footer == null) {
                    q1Var = q1Var;
                    z4 = true;
                    b0Var = null;
                } else {
                    if (footer.getLabel() == null && StringsKt.T(footer.getText()) && footer.getCta() == null) {
                        footer = null;
                    }
                    if (footer != null) {
                        label = footer.getLabel();
                        if (label != null) {
                            data = label.getData();
                        } else {
                            data = null;
                        }
                        if (data != null) {
                            padding = data.getPadding();
                        } else {
                            padding = null;
                        }
                        if (data != null || (text = data.getText()) == null) {
                            text = footer.getText();
                            if (StringsKt.T(text)) {
                                cta = footer.getCta();
                                if (cta != null) {
                                    text = cta.getText();
                                } else {
                                    text = null;
                                }
                                if (text == null) {
                                    text = "";
                                }
                            }
                        }
                        String str20 = text;
                        if (data != null && footer.getCta() != null) {
                            textStyleV2L0 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                        } else if (data != null || (fontName = data.getFontName()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(fontName, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                            footerTypography = footer.getFooterTypography();
                            if (footerTypography != null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(footerTypography, null)) == null) {
                                textStyleV2L0 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                            } else {
                                textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0);
                            }
                        }
                        TextStyleV2 textStyleV11 = textStyleV2L0;
                        if (data != null || (textColorString = data.getTextColorString()) == null || (textColorP = in.swiggy.android.instamart_widgets.di.a.P(textColorString, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) {
                            cta2 = footer.getCta();
                            if (cta2 != null || (meta = cta2.getMeta()) == null || (ctaTextColor = meta.getCtaTextColor()) == null) {
                                textColorP = in.swiggy.android.instamart_widgets.di.a.P(footer.getFooterTextColor(), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                            } else {
                                textColorP = in.swiggy.android.instamart_widgets.di.a.P(ctaTextColor, TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                            }
                        }
                        TextColor textColor11 = textColorP;
                        cta3 = footer.getCta();
                        if (cta3 != null || (meta5 = cta3.getMeta()) == null || (ctaTextColor2 = meta5.getCtaTextColor()) == null || StringsKt.T(ctaTextColor2)) {
                            str3 = null;
                        } else {
                            str3 = ctaTextColor2;
                        }
                        if (data != null) {
                            gridFooterTypeUi = GridFooterTypeUi.Label;
                        } else {
                            gridFooterTypeUi = GridFooterTypeUi.Cta;
                        }
                        GridFooterTypeUi gridFooterTypeUi2 = gridFooterTypeUi;
                        if (data != null || (margin = data.getMargin()) == null) {
                            footerEntity = footer;
                            h0VarI = y.i(footerEntity.getPadding());
                        } else {
                            footerEntity = footer;
                            h0VarI = new h0(margin.getLeft(), margin.getTop(), margin.getRight(), margin.getBottom());
                        }
                        h0 h0Var4 = h0VarI;
                        if (padding != null) {
                            h0Var2 = new h0(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom());
                        } else {
                            h0Var2 = new h0(10);
                        }
                        h0 h0Var5 = h0Var2;
                        if (data != null || (backgroundColor = data.getBackgroundColorString()) == null) {
                            backgroundColor = (data != null || (backgroundColor = data.getContainerBackgroundColorString()) == null || StringsKt.T(backgroundColor)) ? null : backgroundColor;
                            if (backgroundColor == null) {
                                cta4 = footerEntity.getCta();
                                if (cta4 != null || (meta2 = cta4.getMeta()) == null) {
                                    backgroundColor = null;
                                } else {
                                    backgroundColor = meta2.getCtaBgColor();
                                }
                                if (backgroundColor == null) {
                                    backgroundColor = footerEntity.getBackgroundColor();
                                }
                            }
                        } else {
                            backgroundColor = StringsKt.T(backgroundColor) ? null : backgroundColor;
                            if (backgroundColor == null) {
                                if (data != null) {
                                }
                                if (backgroundColor == null) {
                                    cta4 = footerEntity.getCta();
                                    if (cta4 != null) {
                                        backgroundColor = null;
                                    } else {
                                        backgroundColor = null;
                                    }
                                    if (backgroundColor == null) {
                                        backgroundColor = footerEntity.getBackgroundColor();
                                    }
                                }
                            }
                        }
                        String str21 = backgroundColor;
                        if (data == null) {
                            cta5 = footerEntity.getCta();
                            if (cta5 != null || (meta3 = cta5.getMeta()) == null || (ctaBorderColor = meta3.getCtaBorderColor()) == null) {
                                jVar = null;
                            } else {
                                jVar2 = new j(ctaBorderColor, 1.0f);
                                jVar = jVar2;
                            }
                        } else {
                            if (data.getBorderWidth() > 0) {
                                searchLabel = data;
                            } else {
                                searchLabel = null;
                            }
                            if (searchLabel != null) {
                                jVar2 = new j(searchLabel.getBorderColorString(), searchLabel.getBorderWidth());
                            } else {
                                cta5 = footerEntity.getCta();
                                if (cta5 != null) {
                                }
                                jVar = null;
                            }
                            jVar = jVar2;
                        }
                        if (data != null) {
                            borderRadius = data.getBorderRadius();
                        } else if (footerEntity.getCta() != null) {
                            borderRadius = 12.0f;
                        } else {
                            borderRadius = 0.0f;
                        }
                        if (data != null) {
                            alignment = data.getAlignment();
                        } else {
                            alignment = null;
                        }
                        if (alignment == null) {
                            i3 = -1;
                        } else {
                            i3 = v.f71763a[alignment.ordinal()];
                        }
                        if (i3 != 1) {
                            gridContentAlignmentUi = GridContentAlignmentUi.Center;
                        } else if (i3 != 2) {
                            gridContentAlignmentUi = GridContentAlignmentUi.Start;
                        } else {
                            gridContentAlignmentUi = GridContentAlignmentUi.End;
                        }
                        GridContentAlignmentUi gridContentAlignmentUi4 = gridContentAlignmentUi;
                        if (data != null) {
                            maxLines = data.getMaxLines();
                        } else {
                            maxLines = 1;
                        }
                        cta6 = footerEntity.getCta();
                        if (cta6 != null || (meta4 = cta6.getMeta()) == null) {
                            leadingAssetIds = null;
                        } else {
                            leadingAssetIds = meta4.getLeadingAssetIds();
                        }
                        List<String> listG = leadingAssetIds == null ? kotlin.collections.a0.g() : leadingAssetIds;
                        cta7 = (data != null || (cta7 = data.getCta()) == null) ? footerEntity.getCta() : cta7;
                        if (cta7 != null) {
                            z4 = true;
                            cta7 = kotlin.text.x.q(cta7.getType(), CTAData.TYPE_TRANSITION, true) ? null : cta7;
                            a0 a0VarG2 = cta7 != null ? y.g(cta7) : null;
                            b0Var = new b0(str20, textStyleV11, textColor11, gridFooterTypeUi2, h0Var4, h0Var5, str21, jVar, borderRadius, gridContentAlignmentUi4, maxLines, listG, a0VarG2, str3);
                        } else {
                            z4 = true;
                        }
                        b0Var = new b0(str20, textStyleV11, textColor11, gridFooterTypeUi2, h0Var4, h0Var5, str21, jVar, borderRadius, gridContentAlignmentUi4, maxLines, listG, a0VarG2, str3);
                    } else {
                        q1Var = q1Var;
                        z4 = true;
                        b0Var = null;
                    }
                }
                if (layout.getItemOrdering() == GridItemOrdering.ROW_WISE) {
                    gridItemOrderingUi = GridItemOrderingUi.RowWise;
                } else {
                    gridItemOrderingUi = GridItemOrderingUi.ColumnWise;
                }
                GridItemOrderingUi gridItemOrderingUi2 = gridItemOrderingUi;
                j1 j1VarC = y.c(layout);
                ListBuilder listBuilderB = y.b(layout, bVar3, ((layout.getHorizontalScrollEnabled() && !layout.getShouldSnap()) || (widgetItem instanceof GridCollectionDiscoveryCardSection) || (widgetItem instanceof GridStoryDiscoveryCardSection)) ? false : z4);
                if (Intrinsics.e(str, "menu")) {
                    GridPresentationVariant gridPresentationVariant = GridPresentationVariant.MenuNative;
                    if (z12) {
                        aVar2 = (in.swiggy.android.tejas.feature.menu.offer.model.a) widgetItem;
                    } else {
                        aVar2 = null;
                    }
                    if (aVar2 != null || (info = aVar2.getInfo()) == null) {
                        size = 0;
                    } else {
                        size = info.size();
                    }
                    if (z12) {
                        aVar3 = (in.swiggy.android.tejas.feature.menu.offer.model.a) widgetItem;
                    } else {
                        aVar3 = null;
                    }
                    if (aVar3 != null) {
                        fValueOf = Float.valueOf(60.0f);
                    } else {
                        fValueOf = null;
                    }
                    i0Var = new i0(gridPresentationVariant, size, fValueOf);
                } else {
                    i0Var = new i0(GridPresentationVariant.Default, 0, null);
                }
                kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(new i1(id, bVarJ1, composeItemTheme2, themeColorMode, bVarJ0, rows, columns, itemSpacing, lineSpacing, left, top2, right, bottom3, left2, top3, right2, bottom4, horizontalScrollEnabled, shouldSnap, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, str2, h0Var3, bVar3, p1Var2, q1Var, gridItemOrderingUi2, j1VarC, listBuilderB, i0Var, y.a(layout, hVar2), new GridComposeViewModel$mapToUiItem$gridRowUiItem$9(this), new GridComposeViewModel$mapToUiItem$gridRowUiItem$10(this), c0Var, b0Var, m1Var, hVar.v));
                this.o = q0VarA;
                this.p = kotlinx.coroutines.flow.i.d(q0VarA);
                return;
            }
            themeColorMode2 = ThemeColorMode.GourmetDark;
            it = list.iterator();
            while (it.hasNext()) {
                ((in.swiggy.android.widget.compose.kit.o) it.next()).init();
            }
            Iterable iterable2 = list;
            arrayList = new ArrayList(kotlin.collections.b0.q(iterable2, 10));
            while (it2.hasNext()) {
                c2 c2Var2 = (c2) ((in.swiggy.android.widget.compose.kit.o) it2.next()).b().getValue();
                arrayList.add(new m(c2Var2.k(), c2Var2.m(), c2Var2.j(), c2Var2.getClass().getName()));
                str18 = str18;
            }
            String str110 = str18;
            kotlinx.collections.immutable.b bVarJ2 = org.slf4j.helpers.g.j0(arrayList);
            scrollDotIndicator = layout.getScrollDotIndicator();
            if (scrollDotIndicator != null) {
                int size3 = list.size();
                int windowSize2 = scrollDotIndicator.getWindowSize();
                float dotSpacing2 = scrollDotIndicator.getDotSpacing();
                boolean showCount2 = scrollDotIndicator.getShowCount();
                textColor = scrollDotIndicator.getTextColor();
                if (textColor == null) {
                    str14 = "";
                } else {
                    str14 = textColor;
                }
                a aVar17 = new a(scrollDotIndicator.getActiveHeight(), 1.0f, scrollDotIndicator.getActiveColor(), "#000000");
                a aVar18 = new a(scrollDotIndicator.getInactiveMediumHeight(), 0.5f, scrollDotIndicator.getInactiveColor(), "#000000");
                a aVar19 = new a(scrollDotIndicator.getInactiveSmallHeight(), 0.15f, scrollDotIndicator.getInactiveColor(), "#000000");
                TextStyleV2 textStyleV12 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                String textColor12 = scrollDotIndicator.getTextColor();
                bVar3 = new b(size3, windowSize2, dotSpacing2, showCount2, 10.0f, str14, aVar17, aVar18, aVar19, textStyleV12, (textColor12 != null || (textColorP4 = in.swiggy.android.instamart_widgets.di.a.P(textColor12, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : textColorP4);
            } else {
                bVar3 = null;
            }
            String id2 = gridEntity.getData().getId();
            arrayList2 = new ArrayList(kotlin.collections.b0.q(iterable2, 10));
            it3 = iterable2.iterator();
            while (it3.hasNext()) {
                oVar = (in.swiggy.android.widget.compose.kit.o) it3.next();
                if (oVar instanceof in.swiggy.android.listingkit.interfaces.r) {
                    i5 = 0;
                    ((in.swiggy.android.listingkit.interfaces.r) oVar).g0(false);
                } else {
                    i5 = 0;
                }
                Iterator it7 = it3;
                final int i9 = 1;
                final int i10 = 2;
                arrayList2.add(new in.swiggy.android.widget.compose.kit.h0(oVar.b(), new Function1(this) { // from class: in.swiggy.android.widget.grid.compose.t
                    public final /* synthetic */ w b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i11 = i5;
                        in.swiggy.android.widget.compose.kit.o oVar2 = oVar;
                        w wVar = this.b;
                        switch (i11) {
                            case 0:
                                in.swiggy.android.widget.compose.kit.b bVar4 = (in.swiggy.android.widget.compose.kit.b) obj2;
                                bVar4.getClass();
                                if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                    oVar2.c(bVar4);
                                }
                                break;
                            case 1:
                                in.swiggy.android.widget.compose.kit.s0 s0Var = (in.swiggy.android.widget.compose.kit.s0) obj2;
                                s0Var.getClass();
                                if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                    oVar2.e(s0Var);
                                }
                                break;
                            default:
                                in.swiggy.android.widget.compose.kit.w wVar2 = (in.swiggy.android.widget.compose.kit.w) obj2;
                                wVar2.getClass();
                                if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                    oVar2.d(wVar2);
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, new Function0(this) { // from class: in.swiggy.android.widget.grid.compose.u
                    public final /* synthetic */ w b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i11 = i5;
                        in.swiggy.android.widget.compose.kit.o oVar2 = oVar;
                        w wVar = this.b;
                        switch (i11) {
                            case 0:
                                if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                    oVar2.n();
                                }
                                break;
                            default:
                                if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                    oVar2.a();
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, null, null, null, false, null, null, null, null, null, new Function0(this) { // from class: in.swiggy.android.widget.grid.compose.u
                    public final /* synthetic */ w b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i11 = i9;
                        in.swiggy.android.widget.compose.kit.o oVar2 = oVar;
                        w wVar = this.b;
                        switch (i11) {
                            case 0:
                                if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                    oVar2.n();
                                }
                                break;
                            default:
                                if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                    oVar2.a();
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, new Function1(this) { // from class: in.swiggy.android.widget.grid.compose.t
                    public final /* synthetic */ w b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i11 = i9;
                        in.swiggy.android.widget.compose.kit.o oVar2 = oVar;
                        w wVar = this.b;
                        switch (i11) {
                            case 0:
                                in.swiggy.android.widget.compose.kit.b bVar4 = (in.swiggy.android.widget.compose.kit.b) obj2;
                                bVar4.getClass();
                                if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                    oVar2.c(bVar4);
                                }
                                break;
                            case 1:
                                in.swiggy.android.widget.compose.kit.s0 s0Var = (in.swiggy.android.widget.compose.kit.s0) obj2;
                                s0Var.getClass();
                                if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                    oVar2.e(s0Var);
                                }
                                break;
                            default:
                                in.swiggy.android.widget.compose.kit.w wVar2 = (in.swiggy.android.widget.compose.kit.w) obj2;
                                wVar2.getClass();
                                if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                    oVar2.d(wVar2);
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, new Function1(this) { // from class: in.swiggy.android.widget.grid.compose.t
                    public final /* synthetic */ w b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i11 = i10;
                        in.swiggy.android.widget.compose.kit.o oVar2 = oVar;
                        w wVar = this.b;
                        switch (i11) {
                            case 0:
                                in.swiggy.android.widget.compose.kit.b bVar4 = (in.swiggy.android.widget.compose.kit.b) obj2;
                                bVar4.getClass();
                                if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                    oVar2.c(bVar4);
                                }
                                break;
                            case 1:
                                in.swiggy.android.widget.compose.kit.s0 s0Var = (in.swiggy.android.widget.compose.kit.s0) obj2;
                                s0Var.getClass();
                                if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                    oVar2.e(s0Var);
                                }
                                break;
                            default:
                                in.swiggy.android.widget.compose.kit.w wVar2 = (in.swiggy.android.widget.compose.kit.w) obj2;
                                wVar2.getClass();
                                if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
                                    oVar2.d(wVar2);
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, null, 36856));
                it3 = it7;
            }
            kotlinx.collections.immutable.b bVarJ3 = org.slf4j.helpers.g.j0(arrayList2);
            widgetTheme = layout.getWidgetTheme();
            if (widgetTheme != null) {
                themeType = null;
            } else {
                themeType = null;
            }
            if (themeType != ThemeType.THEME_TYPE_DARK) {
                composeItemTheme = ComposeItemTheme.Dark;
            } else {
                composeItemTheme = ComposeItemTheme.Dark;
            }
            ComposeItemTheme composeItemTheme3 = composeItemTheme;
            int rows2 = layout.getRows();
            int columns2 = layout.getColumns();
            float itemSpacing2 = layout.getItemSpacing();
            float lineSpacing2 = layout.getLineSpacing();
            float left3 = layout.getWidgetPadding().getLeft();
            float top4 = layout.getWidgetPadding().getTop();
            float right3 = layout.getWidgetPadding().getRight();
            float bottom6 = layout.getWidgetPadding().getBottom();
            float left4 = containerPadding.getLeft();
            float top5 = containerPadding.getTop();
            float right4 = containerPadding.getRight();
            float bottom7 = containerPadding.getBottom();
            boolean horizontalScrollEnabled2 = layout.getHorizontalScrollEnabled();
            boolean shouldSnap2 = layout.getShouldSnap();
            if (z12) {
                str2 = hVar2.f71606a;
            } else {
                str2 = hVar2.f71606a;
            }
            scrollDotIndicator2 = layout.getScrollDotIndicator();
            if (scrollDotIndicator2 != null) {
                h0Var = new h0(15);
            } else {
                h0Var = new h0(15);
            }
            h0 h0Var6 = h0Var;
            if (p1Var != null) {
                p1Var2 = null;
            } else {
                p1Var2 = null;
            }
            if (autoscrollConfig != null) {
                durationInSec = autoscrollConfig.getDurationInSec();
            } else {
                durationInSec = 0;
            }
            if (autoscrollConfig != null) {
                resetDurationInSec = autoscrollConfig.getResetDurationInSec();
            } else {
                resetDurationInSec = 0;
            }
            q1Var = new q1(durationInSec, resetDurationInSec, z14, z14);
            header = data2.getHeader();
            if (header == null) {
                c0VarU = com.payu.crashlogger.e.U(data2.getHeader());
            } else {
                if (y.e(header, widgetItem)) {
                }
                if (header != null) {
                    headerStyling = header.getHeaderStyling();
                    Padding padding8 = headerStyling != null ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null) : new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null);
                    if (headerStyling != null) {
                        titleTypography = headerStyling.getTitleTypography();
                    } else {
                        titleTypography = null;
                    }
                    TextStyleV2 textStyleV2H3 = y.h(titleTypography, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD);
                    if (headerStyling != null) {
                        subtitleTypography = headerStyling.getSubtitleTypography();
                    } else {
                        subtitleTypography = null;
                    }
                    TextStyleV2 textStyleV2H4 = y.h(subtitleTypography, TextStyleV2.BODY1_NEUTRAL_REGULAR);
                    if (headerStyling != null) {
                        titleTypography2 = headerStyling.getTitleTypography();
                    } else {
                        titleTypography2 = null;
                    }
                    zD = y.d(titleTypography2);
                    if (headerStyling != null) {
                        subtitleTypography2 = headerStyling.getSubtitleTypography();
                    } else {
                        subtitleTypography2 = null;
                    }
                    zD2 = y.d(subtitleTypography2);
                    title = header.getTitle();
                    if (title == null) {
                        str4 = null;
                    } else {
                        if (StringsKt.T(title)) {
                            upperCase = title;
                        } else {
                            upperCase = null;
                        }
                        if (upperCase != null) {
                            if (zD) {
                                upperCase = upperCase.toUpperCase(Locale.ROOT);
                                upperCase.getClass();
                            }
                            str4 = upperCase;
                        } else {
                            str4 = null;
                        }
                    }
                    String title5 = header.getTitle();
                    subtitle = header.getSubtitle();
                    if (subtitle == null) {
                        str5 = null;
                    } else {
                        if (StringsKt.T(subtitle)) {
                        }
                        if (subtitle != null) {
                            if (zD2) {
                                subtitle = subtitle.toUpperCase(Locale.ROOT);
                                subtitle.getClass();
                            }
                            str5 = subtitle;
                        } else {
                            str5 = null;
                        }
                    }
                    if (headerStyling != null) {
                        titleColor = headerStyling.getTitleColor();
                    } else {
                        titleColor = null;
                    }
                    TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(titleColor, "text_color_highest_emphasis");
                    if (headerStyling != null) {
                        subtitleColor = headerStyling.getSubtitleColor();
                    } else {
                        subtitleColor = null;
                    }
                    TextColor textColorC4 = in.swiggy.android.dlsutils.e.c(subtitleColor, "text_color_med_emphasis");
                    leadingText = header.getLeadingText();
                    if (leadingText != null) {
                        str6 = null;
                    } else {
                        str6 = null;
                    }
                    mediaConfig = header.getMediaConfig();
                    if (mediaConfig != null) {
                        mediaConfig2 = header.getMediaConfig();
                        if (mediaConfig2 != null) {
                            imageId = mediaConfig2.getThumbnailId();
                        } else {
                            imageId = null;
                        }
                        if (imageId == null) {
                            imageId = header.getImageId();
                        }
                    } else {
                        mediaConfig2 = header.getMediaConfig();
                        if (mediaConfig2 != null) {
                            imageId = mediaConfig2.getThumbnailId();
                        } else {
                            imageId = null;
                        }
                        if (imageId == null) {
                            imageId = header.getImageId();
                        }
                    }
                    if (imageId != null) {
                        str7 = null;
                    } else {
                        str7 = null;
                    }
                    if (headerStyling != null) {
                        e2Var = new e2(40.0f);
                    } else {
                        e2Var = new e2(40.0f);
                    }
                    in.swiggy.android.widget.griddishfirst.view.di.a aVar20 = e2Var;
                    if (headerStyling != null) {
                        e2Var2 = new e2(40.0f);
                    } else {
                        e2Var2 = new e2(40.0f);
                    }
                    in.swiggy.android.widget.griddishfirst.view.di.a aVar21 = e2Var2;
                    if (headerStyling != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                    if (headerStyling != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    if (headerStyling != null) {
                        str10 = null;
                    } else {
                        str10 = null;
                    }
                    if (headerStyling != null) {
                        str11 = null;
                    } else {
                        str11 = null;
                    }
                    h0 h0VarI3 = y.i(padding8);
                    if (headerStyling != null) {
                        fIntValue = 0.0f;
                    } else {
                        fIntValue = 0.0f;
                    }
                    String backgroundColor4 = header.getBackgroundColor();
                    if (headerStyling != null) {
                        labelAlignment = headerStyling.getLabelAlignment();
                    } else {
                        labelAlignment = null;
                    }
                    if (labelAlignment == null) {
                        i4 = -1;
                    } else {
                        i4 = v.f71763a[labelAlignment.ordinal()];
                    }
                    if (i4 != 1) {
                        gridContentAlignmentUi2 = GridContentAlignmentUi.Center;
                    } else if (i4 != 2) {
                        gridContentAlignmentUi2 = GridContentAlignmentUi.Start;
                    } else {
                        gridContentAlignmentUi2 = GridContentAlignmentUi.End;
                    }
                    GridContentAlignmentUi gridContentAlignmentUi5 = gridContentAlignmentUi2;
                    if (headerStyling == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    action = header.getAction();
                    if (action == null) {
                        a0VarG = null;
                    } else {
                        if (kotlin.text.x.q(action.getType(), CTAData.TYPE_TRANSITION, true)) {
                        }
                        if (action != null) {
                            a0VarG = y.g(action);
                        } else {
                            a0VarG = null;
                        }
                    }
                    collapseConfig = header.getCollapseConfig();
                    if (collapseConfig != null) {
                        z6 = true;
                        if (collapseConfig.getEnabled()) {
                        }
                        collapseConfig2 = header.getCollapseConfig();
                        if (collapseConfig2 == null) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        collapseConfig3 = header.getCollapseConfig();
                        if (collapseConfig3 != null) {
                            str12 = null;
                        } else {
                            str12 = null;
                        }
                        collapseConfig4 = header.getCollapseConfig();
                        if (collapseConfig4 != null) {
                            z8 = true;
                            if (collapseConfig4.getEnabled()) {
                            }
                            collapseConfig5 = header.getCollapseConfig();
                            if (collapseConfig5 == null) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            action2 = header.getAction();
                            if (action2 != null) {
                                str13 = null;
                            } else {
                                str13 = null;
                            }
                            action3 = header.getAction();
                            if (action3 != null) {
                                type = action3.getType();
                            } else {
                                type = null;
                            }
                            if (!kotlin.text.x.q(type, CTAData.TYPE_TRANSITION, true)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            sectionIntro = header.getSectionIntro();
                            if (sectionIntro == null) {
                                k1Var = null;
                            } else {
                                if (widgetItem instanceof DineoutRestaurantSection) {
                                }
                                if (sectionIntro != null) {
                                    text2 = sectionIntro.getText();
                                    if (text2 != null) {
                                        title2 = text2.getTitle();
                                    } else {
                                        title2 = null;
                                    }
                                    subText = sectionIntro.getSubText();
                                    if (subText != null) {
                                        title3 = subText.getTitle();
                                    } else {
                                        title3 = null;
                                    }
                                    String imageId6 = sectionIntro.getImageId();
                                    String backgroundImageId5 = sectionIntro.getBackgroundImageId();
                                    dimension = sectionIntro.getDimension();
                                    aVarN0 = l2.b;
                                    if (dimension != null) {
                                        aVarN1 = aVarN0;
                                    } else {
                                        aVarN1 = aVarN0;
                                    }
                                    dimension2 = sectionIntro.getDimension();
                                    if (dimension2 != null) {
                                        aVarN0 = in.swiggy.android.orderdetails.utils.b.n0(height2);
                                    }
                                    in.swiggy.android.widget.griddishfirst.view.di.a aVar110 = aVarN0;
                                    imageSize = sectionIntro.getImageSize();
                                    if (imageSize != null) {
                                        e2Var3 = new e2(40.0f);
                                    } else {
                                        e2Var3 = new e2(40.0f);
                                    }
                                    in.swiggy.android.widget.griddishfirst.view.di.a aVar111 = e2Var3;
                                    imageSize2 = sectionIntro.getImageSize();
                                    if (imageSize2 != null) {
                                        e2Var4 = new e2(40.0f);
                                    } else {
                                        e2Var4 = new e2(40.0f);
                                    }
                                    TextInfoV2 text12 = sectionIntro.getText();
                                    TextStyleV2 textStyleV13 = (text12 != null || (font2 = text12.getFont()) == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(font2, null)) == null || (textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3)) == null) ? TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM : textStyleV2L2;
                                    TextInfoV2 subText10 = sectionIntro.getSubText();
                                    TextStyleV2 textStyleV14 = (subText10 != null || (font = subText10.getFont()) == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : textStyleV2L1;
                                    TextInfoV2 text13 = sectionIntro.getText();
                                    TextColor textColor13 = (text13 != null || (color2 = text13.getColor()) == null || (textColorP3 = in.swiggy.android.instamart_widgets.di.a.P(color2, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP3;
                                    TextInfoV2 subText11 = sectionIntro.getSubText();
                                    TextColor textColor14 = (subText11 != null || (color = subText11.getColor()) == null || (textColorP2 = in.swiggy.android.instamart_widgets.di.a.P(color, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP2;
                                    padding2 = sectionIntro.getPadding();
                                    if (padding2 != null) {
                                        fFloatValue = 16.0f;
                                    } else {
                                        fFloatValue = 16.0f;
                                    }
                                    padding3 = sectionIntro.getPadding();
                                    if (padding3 != null) {
                                        fFloatValue2 = 0.0f;
                                    } else {
                                        fFloatValue2 = 0.0f;
                                    }
                                    padding4 = sectionIntro.getPadding();
                                    if (padding4 != null) {
                                        fFloatValue3 = 12.0f;
                                    } else {
                                        fFloatValue3 = 12.0f;
                                    }
                                    padding5 = sectionIntro.getPadding();
                                    if (padding5 != null) {
                                        fFloatValue4 = 0.0f;
                                    } else {
                                        fFloatValue4 = 0.0f;
                                    }
                                    k1Var = new k1(title2, title3, imageId6, backgroundImageId5, aVarN1, aVar110, aVar111, e2Var4, textStyleV13, textStyleV14, textColor13, textColor14, new h0(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4));
                                } else {
                                    k1Var = null;
                                }
                            }
                            c0VarU = new c0(str4, title5, str5, str6, str7, aVar20, aVar21, str8, str9, str10, str11, textStyleV2H3, textStyleV2H4, textColorC3, textColorC4, h0VarI3, fIntValue, backgroundColor4, gridContentAlignmentUi5, z5, a0VarG, z15, z7, str12, k1Var, z16, z9, str13, z10);
                        } else {
                            z8 = true;
                        }
                        collapseConfig5 = header.getCollapseConfig();
                        if (collapseConfig5 == null) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        action2 = header.getAction();
                        if (action2 != null) {
                            str13 = null;
                        } else {
                            str13 = null;
                        }
                        action3 = header.getAction();
                        if (action3 != null) {
                            type = action3.getType();
                        } else {
                            type = null;
                        }
                        if (!kotlin.text.x.q(type, CTAData.TYPE_TRANSITION, true)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        sectionIntro = header.getSectionIntro();
                        if (sectionIntro == null) {
                            k1Var = null;
                        } else {
                            if (widgetItem instanceof DineoutRestaurantSection) {
                            }
                            if (sectionIntro != null) {
                                text2 = sectionIntro.getText();
                                if (text2 != null) {
                                    title2 = text2.getTitle();
                                } else {
                                    title2 = null;
                                }
                                subText = sectionIntro.getSubText();
                                if (subText != null) {
                                    title3 = subText.getTitle();
                                } else {
                                    title3 = null;
                                }
                                String imageId7 = sectionIntro.getImageId();
                                String backgroundImageId6 = sectionIntro.getBackgroundImageId();
                                dimension = sectionIntro.getDimension();
                                aVarN0 = l2.b;
                                if (dimension != null) {
                                    aVarN1 = aVarN0;
                                } else {
                                    aVarN1 = aVarN0;
                                }
                                dimension2 = sectionIntro.getDimension();
                                if (dimension2 != null) {
                                    aVarN0 = in.swiggy.android.orderdetails.utils.b.n0(height2);
                                }
                                in.swiggy.android.widget.griddishfirst.view.di.a aVar112 = aVarN0;
                                imageSize = sectionIntro.getImageSize();
                                if (imageSize != null) {
                                    e2Var3 = new e2(40.0f);
                                } else {
                                    e2Var3 = new e2(40.0f);
                                }
                                in.swiggy.android.widget.griddishfirst.view.di.a aVar113 = e2Var3;
                                imageSize2 = sectionIntro.getImageSize();
                                if (imageSize2 != null) {
                                    e2Var4 = new e2(40.0f);
                                } else {
                                    e2Var4 = new e2(40.0f);
                                }
                                TextInfoV2 text14 = sectionIntro.getText();
                                TextStyleV2 textStyleV15 = (text14 != null || (font2 = text14.getFont()) == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(font2, null)) == null || (textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3)) == null) ? TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM : textStyleV2L2;
                                TextInfoV2 subText12 = sectionIntro.getSubText();
                                TextStyleV2 textStyleV16 = (subText12 != null || (font = subText12.getFont()) == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : textStyleV2L1;
                                TextInfoV2 text15 = sectionIntro.getText();
                                TextColor textColor15 = (text15 != null || (color2 = text15.getColor()) == null || (textColorP3 = in.swiggy.android.instamart_widgets.di.a.P(color2, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP3;
                                TextInfoV2 subText13 = sectionIntro.getSubText();
                                TextColor textColor16 = (subText13 != null || (color = subText13.getColor()) == null || (textColorP2 = in.swiggy.android.instamart_widgets.di.a.P(color, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP2;
                                padding2 = sectionIntro.getPadding();
                                if (padding2 != null) {
                                    fFloatValue = 16.0f;
                                } else {
                                    fFloatValue = 16.0f;
                                }
                                padding3 = sectionIntro.getPadding();
                                if (padding3 != null) {
                                    fFloatValue2 = 0.0f;
                                } else {
                                    fFloatValue2 = 0.0f;
                                }
                                padding4 = sectionIntro.getPadding();
                                if (padding4 != null) {
                                    fFloatValue3 = 12.0f;
                                } else {
                                    fFloatValue3 = 12.0f;
                                }
                                padding5 = sectionIntro.getPadding();
                                if (padding5 != null) {
                                    fFloatValue4 = 0.0f;
                                } else {
                                    fFloatValue4 = 0.0f;
                                }
                                k1Var = new k1(title2, title3, imageId7, backgroundImageId6, aVarN1, aVar112, aVar113, e2Var4, textStyleV15, textStyleV16, textColor15, textColor16, new h0(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4));
                            } else {
                                k1Var = null;
                            }
                        }
                        c0VarU = new c0(str4, title5, str5, str6, str7, aVar20, aVar21, str8, str9, str10, str11, textStyleV2H3, textStyleV2H4, textColorC3, textColorC4, h0VarI3, fIntValue, backgroundColor4, gridContentAlignmentUi5, z5, a0VarG, z15, z7, str12, k1Var, z16, z9, str13, z10);
                    } else {
                        z6 = true;
                    }
                    collapseConfig2 = header.getCollapseConfig();
                    if (collapseConfig2 == null) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    collapseConfig3 = header.getCollapseConfig();
                    if (collapseConfig3 != null) {
                        str12 = null;
                    } else {
                        str12 = null;
                    }
                    collapseConfig4 = header.getCollapseConfig();
                    if (collapseConfig4 != null) {
                        z8 = true;
                        if (collapseConfig4.getEnabled()) {
                        }
                        collapseConfig5 = header.getCollapseConfig();
                        if (collapseConfig5 == null) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        action2 = header.getAction();
                        if (action2 != null) {
                            str13 = null;
                        } else {
                            str13 = null;
                        }
                        action3 = header.getAction();
                        if (action3 != null) {
                            type = action3.getType();
                        } else {
                            type = null;
                        }
                        if (!kotlin.text.x.q(type, CTAData.TYPE_TRANSITION, true)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        sectionIntro = header.getSectionIntro();
                        if (sectionIntro == null) {
                            k1Var = null;
                        } else {
                            if (widgetItem instanceof DineoutRestaurantSection) {
                            }
                            if (sectionIntro != null) {
                                text2 = sectionIntro.getText();
                                if (text2 != null) {
                                    title2 = text2.getTitle();
                                } else {
                                    title2 = null;
                                }
                                subText = sectionIntro.getSubText();
                                if (subText != null) {
                                    title3 = subText.getTitle();
                                } else {
                                    title3 = null;
                                }
                                String imageId8 = sectionIntro.getImageId();
                                String backgroundImageId7 = sectionIntro.getBackgroundImageId();
                                dimension = sectionIntro.getDimension();
                                aVarN0 = l2.b;
                                if (dimension != null) {
                                    aVarN1 = aVarN0;
                                } else {
                                    aVarN1 = aVarN0;
                                }
                                dimension2 = sectionIntro.getDimension();
                                if (dimension2 != null) {
                                    aVarN0 = in.swiggy.android.orderdetails.utils.b.n0(height2);
                                }
                                in.swiggy.android.widget.griddishfirst.view.di.a aVar114 = aVarN0;
                                imageSize = sectionIntro.getImageSize();
                                if (imageSize != null) {
                                    e2Var3 = new e2(40.0f);
                                } else {
                                    e2Var3 = new e2(40.0f);
                                }
                                in.swiggy.android.widget.griddishfirst.view.di.a aVar115 = e2Var3;
                                imageSize2 = sectionIntro.getImageSize();
                                if (imageSize2 != null) {
                                    e2Var4 = new e2(40.0f);
                                } else {
                                    e2Var4 = new e2(40.0f);
                                }
                                TextInfoV2 text16 = sectionIntro.getText();
                                TextStyleV2 textStyleV17 = (text16 != null || (font2 = text16.getFont()) == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(font2, null)) == null || (textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3)) == null) ? TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM : textStyleV2L2;
                                TextInfoV2 subText14 = sectionIntro.getSubText();
                                TextStyleV2 textStyleV18 = (subText14 != null || (font = subText14.getFont()) == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : textStyleV2L1;
                                TextInfoV2 text17 = sectionIntro.getText();
                                TextColor textColor17 = (text17 != null || (color2 = text17.getColor()) == null || (textColorP3 = in.swiggy.android.instamart_widgets.di.a.P(color2, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP3;
                                TextInfoV2 subText15 = sectionIntro.getSubText();
                                TextColor textColor18 = (subText15 != null || (color = subText15.getColor()) == null || (textColorP2 = in.swiggy.android.instamart_widgets.di.a.P(color, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP2;
                                padding2 = sectionIntro.getPadding();
                                if (padding2 != null) {
                                    fFloatValue = 16.0f;
                                } else {
                                    fFloatValue = 16.0f;
                                }
                                padding3 = sectionIntro.getPadding();
                                if (padding3 != null) {
                                    fFloatValue2 = 0.0f;
                                } else {
                                    fFloatValue2 = 0.0f;
                                }
                                padding4 = sectionIntro.getPadding();
                                if (padding4 != null) {
                                    fFloatValue3 = 12.0f;
                                } else {
                                    fFloatValue3 = 12.0f;
                                }
                                padding5 = sectionIntro.getPadding();
                                if (padding5 != null) {
                                    fFloatValue4 = 0.0f;
                                } else {
                                    fFloatValue4 = 0.0f;
                                }
                                k1Var = new k1(title2, title3, imageId8, backgroundImageId7, aVarN1, aVar114, aVar115, e2Var4, textStyleV17, textStyleV18, textColor17, textColor18, new h0(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4));
                            } else {
                                k1Var = null;
                            }
                        }
                        c0VarU = new c0(str4, title5, str5, str6, str7, aVar20, aVar21, str8, str9, str10, str11, textStyleV2H3, textStyleV2H4, textColorC3, textColorC4, h0VarI3, fIntValue, backgroundColor4, gridContentAlignmentUi5, z5, a0VarG, z15, z7, str12, k1Var, z16, z9, str13, z10);
                    } else {
                        z8 = true;
                    }
                    collapseConfig5 = header.getCollapseConfig();
                    if (collapseConfig5 == null) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    action2 = header.getAction();
                    if (action2 != null) {
                        str13 = null;
                    } else {
                        str13 = null;
                    }
                    action3 = header.getAction();
                    if (action3 != null) {
                        type = action3.getType();
                    } else {
                        type = null;
                    }
                    if (!kotlin.text.x.q(type, CTAData.TYPE_TRANSITION, true)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    sectionIntro = header.getSectionIntro();
                    if (sectionIntro == null) {
                        k1Var = null;
                    } else {
                        if (widgetItem instanceof DineoutRestaurantSection) {
                        }
                        if (sectionIntro != null) {
                            text2 = sectionIntro.getText();
                            if (text2 != null) {
                                title2 = text2.getTitle();
                            } else {
                                title2 = null;
                            }
                            subText = sectionIntro.getSubText();
                            if (subText != null) {
                                title3 = subText.getTitle();
                            } else {
                                title3 = null;
                            }
                            String imageId9 = sectionIntro.getImageId();
                            String backgroundImageId8 = sectionIntro.getBackgroundImageId();
                            dimension = sectionIntro.getDimension();
                            aVarN0 = l2.b;
                            if (dimension != null) {
                                aVarN1 = aVarN0;
                            } else {
                                aVarN1 = aVarN0;
                            }
                            dimension2 = sectionIntro.getDimension();
                            if (dimension2 != null) {
                                aVarN0 = in.swiggy.android.orderdetails.utils.b.n0(height2);
                            }
                            in.swiggy.android.widget.griddishfirst.view.di.a aVar116 = aVarN0;
                            imageSize = sectionIntro.getImageSize();
                            if (imageSize != null) {
                                e2Var3 = new e2(40.0f);
                            } else {
                                e2Var3 = new e2(40.0f);
                            }
                            in.swiggy.android.widget.griddishfirst.view.di.a aVar117 = e2Var3;
                            imageSize2 = sectionIntro.getImageSize();
                            if (imageSize2 != null) {
                                e2Var4 = new e2(40.0f);
                            } else {
                                e2Var4 = new e2(40.0f);
                            }
                            TextInfoV2 text18 = sectionIntro.getText();
                            TextStyleV2 textStyleV19 = (text18 != null || (font2 = text18.getFont()) == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(font2, null)) == null || (textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3)) == null) ? TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM : textStyleV2L2;
                            TextInfoV2 subText16 = sectionIntro.getSubText();
                            TextStyleV2 textStyleV110 = (subText16 != null || (font = subText16.getFont()) == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : textStyleV2L1;
                            TextInfoV2 text19 = sectionIntro.getText();
                            TextColor textColor19 = (text19 != null || (color2 = text19.getColor()) == null || (textColorP3 = in.swiggy.android.instamart_widgets.di.a.P(color2, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP3;
                            TextInfoV2 subText17 = sectionIntro.getSubText();
                            TextColor textColor110 = (subText17 != null || (color = subText17.getColor()) == null || (textColorP2 = in.swiggy.android.instamart_widgets.di.a.P(color, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColorP2;
                            padding2 = sectionIntro.getPadding();
                            if (padding2 != null) {
                                fFloatValue = 16.0f;
                            } else {
                                fFloatValue = 16.0f;
                            }
                            padding3 = sectionIntro.getPadding();
                            if (padding3 != null) {
                                fFloatValue2 = 0.0f;
                            } else {
                                fFloatValue2 = 0.0f;
                            }
                            padding4 = sectionIntro.getPadding();
                            if (padding4 != null) {
                                fFloatValue3 = 12.0f;
                            } else {
                                fFloatValue3 = 12.0f;
                            }
                            padding5 = sectionIntro.getPadding();
                            if (padding5 != null) {
                                fFloatValue4 = 0.0f;
                            } else {
                                fFloatValue4 = 0.0f;
                            }
                            k1Var = new k1(title2, title3, imageId9, backgroundImageId8, aVarN1, aVar116, aVar117, e2Var4, textStyleV19, textStyleV110, textColor19, textColor110, new h0(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4));
                        } else {
                            k1Var = null;
                        }
                    }
                    c0VarU = new c0(str4, title5, str5, str6, str7, aVar20, aVar21, str8, str9, str10, str11, textStyleV2H3, textStyleV2H4, textColorC3, textColorC4, h0VarI3, fIntValue, backgroundColor4, gridContentAlignmentUi5, z5, a0VarG, z15, z7, str12, k1Var, z16, z9, str13, z10);
                } else {
                    c0VarU = com.payu.crashlogger.e.U(data2.getHeader());
                }
            }
            c0 c0Var2 = c0VarU;
            separatorConfig = layout.getSeparatorConfig();
            if (separatorConfig == null) {
                m1Var = null;
            } else {
                l1 l1VarV2 = in.swiggy.android.discovery.b.V(separatorConfig.getTop(), false);
                SeparatorStyle bottom8 = separatorConfig.getBottom();
                bottom = separatorConfig.getBottom();
                if (bottom != null) {
                    style = bottom.getStyle();
                } else {
                    style = null;
                }
                if (style == Style.DASHED) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                m1Var = new m1(l1VarV2, in.swiggy.android.discovery.b.V(bottom8, z3));
            }
            footer = data2.getFooter();
            if (footer == null) {
                q1Var = q1Var;
                z4 = true;
                b0Var = null;
            } else {
                if (footer.getLabel() == null) {
                    footer = null;
                }
                if (footer != null) {
                    label = footer.getLabel();
                    if (label != null) {
                        data = label.getData();
                    } else {
                        data = null;
                    }
                    if (data != null) {
                        padding = data.getPadding();
                    } else {
                        padding = null;
                    }
                    if (data != null) {
                        text = footer.getText();
                        if (StringsKt.T(text)) {
                            cta = footer.getCta();
                            if (cta != null) {
                                text = cta.getText();
                            } else {
                                text = null;
                            }
                            if (text == null) {
                                text = "";
                            }
                        }
                    } else {
                        text = footer.getText();
                        if (StringsKt.T(text)) {
                            cta = footer.getCta();
                            if (cta != null) {
                                text = cta.getText();
                            } else {
                                text = null;
                            }
                            if (text == null) {
                                text = "";
                            }
                        }
                    }
                    String str22 = text;
                    if (data != null) {
                        if (data != null) {
                            footerTypography = footer.getFooterTypography();
                            if (footerTypography != null) {
                                textStyleV2L0 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                            } else {
                                textStyleV2L0 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                            }
                        } else {
                            footerTypography = footer.getFooterTypography();
                            if (footerTypography != null) {
                                textStyleV2L0 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                            } else {
                                textStyleV2L0 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                            }
                        }
                    } else if (data != null) {
                        footerTypography = footer.getFooterTypography();
                        if (footerTypography != null) {
                            textStyleV2L0 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                        } else {
                            textStyleV2L0 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                        }
                    } else {
                        footerTypography = footer.getFooterTypography();
                        if (footerTypography != null) {
                            textStyleV2L0 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                        } else {
                            textStyleV2L0 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                        }
                    }
                    TextStyleV2 textStyleV111 = textStyleV2L0;
                    if (data != null) {
                        cta2 = footer.getCta();
                        if (cta2 != null) {
                            textColorP = in.swiggy.android.instamart_widgets.di.a.P(footer.getFooterTextColor(), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                        } else {
                            textColorP = in.swiggy.android.instamart_widgets.di.a.P(footer.getFooterTextColor(), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                        }
                    } else {
                        cta2 = footer.getCta();
                        if (cta2 != null) {
                            textColorP = in.swiggy.android.instamart_widgets.di.a.P(footer.getFooterTextColor(), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                        } else {
                            textColorP = in.swiggy.android.instamart_widgets.di.a.P(footer.getFooterTextColor(), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                        }
                    }
                    TextColor textColor111 = textColorP;
                    cta3 = footer.getCta();
                    if (cta3 != null) {
                        str3 = null;
                    } else {
                        str3 = null;
                    }
                    if (data != null) {
                        gridFooterTypeUi = GridFooterTypeUi.Label;
                    } else {
                        gridFooterTypeUi = GridFooterTypeUi.Cta;
                    }
                    GridFooterTypeUi gridFooterTypeUi3 = gridFooterTypeUi;
                    if (data != null) {
                        footerEntity = footer;
                        h0VarI = y.i(footerEntity.getPadding());
                    } else {
                        footerEntity = footer;
                        h0VarI = y.i(footerEntity.getPadding());
                    }
                    h0 h0Var7 = h0VarI;
                    if (padding != null) {
                        h0Var2 = new h0(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom());
                    } else {
                        h0Var2 = new h0(10);
                    }
                    h0 h0Var8 = h0Var2;
                    if (data != null) {
                        if (data != null) {
                        }
                        if (backgroundColor == null) {
                            cta4 = footerEntity.getCta();
                            if (cta4 != null) {
                                backgroundColor = null;
                            } else {
                                backgroundColor = null;
                            }
                            if (backgroundColor == null) {
                                backgroundColor = footerEntity.getBackgroundColor();
                            }
                        }
                    } else {
                        if (data != null) {
                        }
                        if (backgroundColor == null) {
                            cta4 = footerEntity.getCta();
                            if (cta4 != null) {
                                backgroundColor = null;
                            } else {
                                backgroundColor = null;
                            }
                            if (backgroundColor == null) {
                                backgroundColor = footerEntity.getBackgroundColor();
                            }
                        }
                    }
                    String str23 = backgroundColor;
                    if (data == null) {
                        cta5 = footerEntity.getCta();
                        if (cta5 != null) {
                        }
                        jVar = null;
                    } else {
                        if (data.getBorderWidth() > 0) {
                            searchLabel = data;
                        } else {
                            searchLabel = null;
                        }
                        if (searchLabel != null) {
                            jVar2 = new j(searchLabel.getBorderColorString(), searchLabel.getBorderWidth());
                        } else {
                            cta5 = footerEntity.getCta();
                            if (cta5 != null) {
                            }
                            jVar = null;
                        }
                        jVar = jVar2;
                    }
                    if (data != null) {
                        borderRadius = data.getBorderRadius();
                    } else if (footerEntity.getCta() != null) {
                        borderRadius = 12.0f;
                    } else {
                        borderRadius = 0.0f;
                    }
                    if (data != null) {
                        alignment = data.getAlignment();
                    } else {
                        alignment = null;
                    }
                    if (alignment == null) {
                        i3 = -1;
                    } else {
                        i3 = v.f71763a[alignment.ordinal()];
                    }
                    if (i3 != 1) {
                        gridContentAlignmentUi = GridContentAlignmentUi.Center;
                    } else if (i3 != 2) {
                        gridContentAlignmentUi = GridContentAlignmentUi.Start;
                    } else {
                        gridContentAlignmentUi = GridContentAlignmentUi.End;
                    }
                    GridContentAlignmentUi gridContentAlignmentUi6 = gridContentAlignmentUi;
                    if (data != null) {
                        maxLines = data.getMaxLines();
                    } else {
                        maxLines = 1;
                    }
                    cta6 = footerEntity.getCta();
                    if (cta6 != null) {
                        leadingAssetIds = null;
                    } else {
                        leadingAssetIds = null;
                    }
                    List<String> listG2 = leadingAssetIds == null ? kotlin.collections.a0.g() : leadingAssetIds;
                    if (data != null) {
                    }
                    if (cta7 != null) {
                        z4 = true;
                        if (kotlin.text.x.q(cta7.getType(), CTAData.TYPE_TRANSITION, true)) {
                        }
                        if (cta7 != null) {
                        }
                        b0Var = new b0(str22, textStyleV111, textColor111, gridFooterTypeUi3, h0Var7, h0Var8, str23, jVar, borderRadius, gridContentAlignmentUi6, maxLines, listG2, a0VarG2, str3);
                    } else {
                        z4 = true;
                    }
                    b0Var = new b0(str22, textStyleV111, textColor111, gridFooterTypeUi3, h0Var7, h0Var8, str23, jVar, borderRadius, gridContentAlignmentUi6, maxLines, listG2, a0VarG2, str3);
                } else {
                    q1Var = q1Var;
                    z4 = true;
                    b0Var = null;
                }
            }
            if (layout.getItemOrdering() == GridItemOrdering.ROW_WISE) {
                gridItemOrderingUi = GridItemOrderingUi.RowWise;
            } else {
                gridItemOrderingUi = GridItemOrderingUi.ColumnWise;
            }
            GridItemOrderingUi gridItemOrderingUi3 = gridItemOrderingUi;
            j1 j1VarC2 = y.c(layout);
            ListBuilder listBuilderB2 = y.b(layout, bVar3, ((layout.getHorizontalScrollEnabled() && !layout.getShouldSnap()) || (widgetItem instanceof GridCollectionDiscoveryCardSection) || (widgetItem instanceof GridStoryDiscoveryCardSection)) ? false : z4);
            if (Intrinsics.e(str, "menu")) {
                GridPresentationVariant gridPresentationVariant2 = GridPresentationVariant.MenuNative;
                if (z12) {
                    aVar2 = (in.swiggy.android.tejas.feature.menu.offer.model.a) widgetItem;
                } else {
                    aVar2 = null;
                }
                if (aVar2 != null) {
                    size = 0;
                } else {
                    size = 0;
                }
                if (z12) {
                    aVar3 = (in.swiggy.android.tejas.feature.menu.offer.model.a) widgetItem;
                } else {
                    aVar3 = null;
                }
                if (aVar3 != null) {
                    fValueOf = Float.valueOf(60.0f);
                } else {
                    fValueOf = null;
                }
                i0Var = new i0(gridPresentationVariant2, size, fValueOf);
            } else {
                i0Var = new i0(GridPresentationVariant.Default, 0, null);
            }
            kotlinx.coroutines.flow.q0 q0VarA2 = kotlinx.coroutines.flow.i.a(new i1(id2, bVarJ3, composeItemTheme3, themeColorMode, bVarJ2, rows2, columns2, itemSpacing2, lineSpacing2, left3, top4, right3, bottom6, left4, top5, right4, bottom7, horizontalScrollEnabled2, shouldSnap2, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, str2, h0Var6, bVar3, p1Var2, q1Var, gridItemOrderingUi3, j1VarC2, listBuilderB2, i0Var, y.a(layout, hVar2), new GridComposeViewModel$mapToUiItem$gridRowUiItem$9(this), new GridComposeViewModel$mapToUiItem$gridRowUiItem$10(this), c0Var2, b0Var, m1Var, hVar.v));
            this.o = q0VarA2;
            this.p = kotlinx.coroutines.flow.i.d(q0VarA2);
            return;
        } catch (Throwable th) {
            a();
            throw th;
        }
        themeColorMode = themeColorMode2;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        if (this.f71776m) {
            return;
        }
        this.f71776m = true;
        ArrayList arrayList = this.f71775l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.widget.compose.kit.o) it.next()).a();
        }
        arrayList.clear();
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final kotlinx.coroutines.flow.p0 b() {
        return this.p;
    }

    public final void g(a0 a0Var) {
        String str = a0Var.f71480a;
        String str2 = a0Var.b;
        HashMap map = new HashMap();
        in.swiggy.android.widget.compose.kit.h hVar = this.f71768e;
        this.f71773j.f69854a.a(new in.swiggy.android.widget.compose.kit.h1(str, str2, map, (ArrayList) hVar.f69882g.invoke(), hVar.f69881f, null, null, new s(this, 1), 96));
    }

    public final void h(GridWidgetItem gridWidgetItem, String str) {
        String requestId;
        HashMap mapS = com.airbnb.lottie.compose.a.s("unsupported_scope", "grid_widget_item", "unsupported_reason", str);
        String name = StringsKt.T("GridEntity") ? null : "GridEntity";
        if (name == null) {
            name = GridEntity.class.getName();
        }
        mapS.put("entity_type", name);
        mapS.put("screen_name", this.f71770g);
        mapS.put("position", Integer.valueOf(this.f71767d));
        GridEntity gridEntity = this.b;
        mapS.put("grid_id", gridEntity.getData().getId());
        mapS.put("grid_widget_id", gridEntity.getWidgetId());
        RequestContextMetadata contextMetadata = gridEntity.getContextMetadata();
        if (contextMetadata != null && (requestId = contextMetadata.getRequestId()) != null) {
            mapS.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId);
        }
        String simpleName = gridWidgetItem.getClass().getSimpleName();
        String name2 = StringsKt.T(simpleName) ? null : simpleName;
        if (name2 == null) {
            name2 = gridWidgetItem.getClass().getName();
        }
        mapS.put("grid_widget_item_type", name2);
        mapS.put("grid_items_count", Integer.valueOf(gridWidgetItem.getItemsCount()));
        this.f71769f.a("compose_screen_unsupported_entity", mapS);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f71766c;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f71765a;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        if (this.f71776m) {
            return;
        }
        in.swiggy.android.widget.compose.kit.h hVar = this.f71768e;
        if (((Boolean) hVar.f69887l.invoke()).booleanValue()) {
            if (hVar.f69885j.isEmpty()) {
                super.n();
                return;
            }
            AnalyticsData analyticsData = this.f71765a;
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData == null) {
                extraData = kotlin.collections.p0.c();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(extraData);
            linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION);
            AnalyticsData analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, linkedHashMap, 127, null);
            String impressionObjectName = analyticsDataCopy$default.getImpressionObjectName();
            if (impressionObjectName == null) {
                return;
            }
            String screenName = analyticsDataCopy$default.getScreenName();
            String value = analyticsDataCopy$default.getValue();
            Integer position = analyticsDataCopy$default.getPosition();
            int iIntValue = position != null ? position.intValue() : 9999;
            String context = analyticsDataCopy$default.getContext();
            Map<String, String> extraData2 = analyticsDataCopy$default.getExtraData();
            if (extraData2 == null) {
                extraData2 = kotlin.collections.p0.c();
            }
            in.swiggy.android.analytics.gtm.c cVarS = this.f71766c.s(screenName, impressionObjectName, value, iIntValue, context, extraData2);
            cVarS.getClass();
            this.f71766c.a(cVarS);
        }
    }
}
