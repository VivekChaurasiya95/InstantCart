package in.swiggy.android.widget.list.unserviceable.restaurant.di;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.grid.o;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.o1;
import androidx.compose.foundation.lazy.layout.t0;
import androidx.compose.foundation.lazy.staggeredgrid.e;
import androidx.compose.foundation.lazy.staggeredgrid.i;
import androidx.compose.foundation.lazy.staggeredgrid.k;
import androidx.compose.foundation.lazy.staggeredgrid.l;
import androidx.compose.foundation.lazy.staggeredgrid.q;
import androidx.compose.foundation.lazy.staggeredgrid.s;
import androidx.compose.foundation.lazy.staggeredgrid.w;
import androidx.compose.foundation.shape.g;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.draw.n;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.unit.c;
import androidx.compose.ui.unit.m;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.e0;
import androidx.work.multiprocess.p;
import androidx.work.t;
import androidx.work.u;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.appevents.j;
import com.google.android.gms.common.Feature;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.h0;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.w0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.glide.d;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.notificationkit.chatnotification.worker.ChatNotificationReplyWorker;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive.RiveEventAction;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.TabType;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.f;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.InstamartStoresInfo;
import in.swiggy.android.tejas.oldapi.models.usercomms.ChatSmartChoice;
import in.swiggy.android.widget.stacked.widget.compose.kit.StackedTabsLayout;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.r;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f74714a;
    public static in.swiggy.android.dls.icon.compose.b b;

    public static final boolean A(IFeatureFlags iFeatureFlags, String str) {
        iFeatureFlags.getClass();
        str.getClass();
        return j.O(iFeatureFlags.getValue("enable_perc_impression_tracker_on_landing_collection"), true) && StringsKt.K(str, "landing-page-", false);
    }

    public static final boolean B(ViewGroup viewGroup) {
        Resources resources = viewGroup.getResources();
        resources.getClass();
        Configuration configuration = resources.getConfiguration();
        configuration.getClass();
        return configuration.getLayoutDirection() == 1;
    }

    public static final boolean C(View view) {
        view.getClass();
        if (!(view instanceof Button)) {
            return view.getVisibility() == 0;
        }
        Button button = (Button) view;
        if (button.getVisibility() == 0) {
            CharSequence text = button.getText();
            text.getClass();
            if (!StringsKt.T(StringsKt.u0(text))) {
                return true;
            }
        }
        return false;
    }

    public static void D(in.swiggy.android.analytics.newrelic.b bVar, String str) {
        bVar.getClass();
        bVar.h("BUREAU_COHORTING_API_EVENT", p0.e(new Pair("BUREAU_COHORTING_API_RESPONSE", str)));
    }

    public static final int E(int[] iArr, long j2) {
        int i2 = (int) (j2 & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i3 = (int) (j2 >> 32); i3 < i2; i3++) {
            iMax = Math.max(iMax, iArr[i3]);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:273:0x053e  */
    /* JADX WARN: Code duplicated, block: B:282:0x055b A[LOOP:23: B:281:0x0559->B:282:0x055b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:285:0x0567  */
    /* JADX WARN: Code duplicated, block: B:287:0x056a  */
    /* JADX WARN: Code duplicated, block: B:289:0x0575  */
    /* JADX WARN: Code duplicated, block: B:291:0x058b  */
    /* JADX WARN: Code duplicated, block: B:292:0x058d  */
    /* JADX WARN: Code duplicated, block: B:303:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:305:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:307:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:309:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:311:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:312:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:315:0x0613  */
    /* JADX WARN: Code duplicated, block: B:327:0x0649  */
    /* JADX WARN: Code duplicated, block: B:329:0x064c  */
    /* JADX WARN: Code duplicated, block: B:331:0x0656  */
    /* JADX WARN: Code duplicated, block: B:332:0x0659  */
    /* JADX WARN: Code duplicated, block: B:334:0x065c  */
    /* JADX WARN: Code duplicated, block: B:335:0x065e  */
    /* JADX WARN: Code duplicated, block: B:338:0x0662 A[LOOP:43: B:328:0x064a->B:338:0x0662, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:341:0x0669  */
    /* JADX WARN: Code duplicated, block: B:343:0x0672  */
    /* JADX WARN: Code duplicated, block: B:345:0x068c  */
    /* JADX WARN: Code duplicated, block: B:348:0x0693 A[LOOP:26: B:316:0x0617->B:348:0x0693, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:349:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:351:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:354:0x06b7 A[LOOP:27: B:353:0x06b5->B:354:0x06b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:358:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:362:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:364:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:365:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:367:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:378:0x073b A[LOOP:31: B:377:0x0739->B:378:0x073b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:380:0x074d A[LOOP:29: B:357:0x06c7->B:380:0x074d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:383:0x076d  */
    /* JADX WARN: Code duplicated, block: B:384:0x0770  */
    /* JADX WARN: Code duplicated, block: B:423:0x0803 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:424:0x0805  */
    /* JADX WARN: Code duplicated, block: B:427:0x0815  */
    /* JADX WARN: Code duplicated, block: B:429:0x0823  */
    /* JADX WARN: Code duplicated, block: B:430:0x0825  */
    /* JADX WARN: Code duplicated, block: B:433:0x0829 A[LOOP:35: B:426:0x0813->B:433:0x0829, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:437:0x0836  */
    /* JADX WARN: Code duplicated, block: B:439:0x083d  */
    /* JADX WARN: Code duplicated, block: B:442:0x0851  */
    /* JADX WARN: Code duplicated, block: B:443:0x0854  */
    /* JADX WARN: Code duplicated, block: B:445:0x085d  */
    /* JADX WARN: Code duplicated, block: B:447:0x0863 A[LOOP:33: B:406:0x07ce->B:447:0x0863, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:448:0x086f  */
    /* JADX WARN: Code duplicated, block: B:451:0x0885  */
    /* JADX WARN: Code duplicated, block: B:453:0x0893  */
    /* JADX WARN: Code duplicated, block: B:455:0x089c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:456:0x089e  */
    /* JADX WARN: Code duplicated, block: B:458:0x08a5  */
    /* JADX WARN: Code duplicated, block: B:460:0x08af  */
    /* JADX WARN: Code duplicated, block: B:461:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:465:0x08b7 A[LOOP:37: B:457:0x08a3->B:465:0x08b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:468:0x08be  */
    /* JADX WARN: Code duplicated, block: B:469:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:472:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:481:0x08df  */
    /* JADX WARN: Code duplicated, block: B:483:0x08e7  */
    /* JADX WARN: Code duplicated, block: B:485:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:486:0x08ef  */
    /* JADX WARN: Code duplicated, block: B:489:0x08f3 A[LOOP:38: B:482:0x08e5->B:489:0x08f3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:492:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:494:0x0902  */
    /* JADX WARN: Code duplicated, block: B:499:0x0925  */
    /* JADX WARN: Code duplicated, block: B:502:0x093a  */
    /* JADX WARN: Code duplicated, block: B:505:0x095e  */
    /* JADX WARN: Code duplicated, block: B:507:0x096e  */
    /* JADX WARN: Code duplicated, block: B:510:0x0979  */
    /* JADX WARN: Code duplicated, block: B:512:0x097c A[LOOP:39: B:508:0x0975->B:512:0x097c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:514:0x0982  */
    /* JADX WARN: Code duplicated, block: B:517:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:519:0x09bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:520:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:521:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:524:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:525:0x09df  */
    /* JADX WARN: Code duplicated, block: B:527:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:529:0x09ea A[LOOP:40: B:528:0x09e8->B:529:0x09ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:531:0x09ff  */
    /* JADX WARN: Code duplicated, block: B:535:0x0a08  */
    /* JADX WARN: Code duplicated, block: B:537:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:538:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:541:0x0a15 A[LOOP:41: B:534:0x0a06->B:541:0x0a15, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:544:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:546:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:548:0x0a27  */
    /* JADX WARN: Code duplicated, block: B:549:0x0a29  */
    /* JADX WARN: Code duplicated, block: B:552:0x0a2e A[LOOP:42: B:545:0x0a1f->B:552:0x0a2e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:556:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:557:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:560:0x0a8e  */
    /* JADX WARN: Code duplicated, block: B:603:0x0beb  */
    /* JADX WARN: Code duplicated, block: B:669:0x05b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x06af A[EDGE_INSN: B:670:0x06af->B:350:0x06af BREAK  A[LOOP:26: B:316:0x0617->B:348:0x0693], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:0x075b A[EDGE_INSN: B:672:0x075b->B:381:0x075b BREAK  A[LOOP:28: B:356:0x06c6->B:674:0x06c6, LOOP_LABEL: LOOP:28: B:356:0x06c6->B:674:0x06c6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:0x06ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:0x06c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:680:0x06ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:687:0x0879 A[EDGE_INSN: B:687:0x0879->B:449:0x0879 BREAK  A[LOOP:33: B:406:0x07ce->B:447:0x0863], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:0x082e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:0x0830 A[EDGE_INSN: B:691:0x0830->B:435:0x0830 BREAK  A[LOOP:35: B:426:0x0813->B:433:0x0829], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x0915 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:0x08ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:696:0x08b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:697:0x08d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x0899 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:0x097f A[EDGE_INSN: B:699:0x097f->B:513:0x097f BREAK  A[LOOP:39: B:508:0x0975->B:512:0x097c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:0x0a1a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x0a13 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:0x0a31 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:704:0x0a2c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:705:0x0647 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:0x0645 A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final q F(l lVar, int i2, int[] iArr, int[] iArr2, boolean z) {
        long j2;
        boolean z2;
        r[] rVarArr;
        int iW;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr3;
        int i10;
        int[] iArr4;
        boolean z3;
        int i11;
        l lVar2;
        int[] iArr5;
        int i12;
        int i13;
        int i14;
        e eVar;
        int i15;
        boolean z4;
        boolean z5;
        w wVar;
        float fFloatValue;
        float f2;
        float f3;
        boolean zM;
        float f4;
        int[] iArrCopyOf;
        int length;
        int i16;
        int i17;
        int[] iArr6;
        int i18;
        long j3;
        int iG;
        int i19;
        int iH;
        int i20;
        int i21;
        int iMin;
        int i22;
        int size;
        int i23;
        int[] iArr7;
        List list;
        e eVar2;
        List arrayList;
        int i24;
        int size2;
        ArrayList arrayList2;
        int i25;
        w wVar2;
        int i26;
        s sVar;
        int i27;
        int[] iArr8;
        int i28;
        ArrayList arrayList3;
        int size3;
        List arrayList4;
        int i29;
        int[] iArr9;
        int i30;
        ArrayList arrayList5;
        ArrayList arrayList6;
        k0 k0Var;
        int i31;
        k kVar;
        o1 o1Var;
        boolean z6;
        int i32;
        boolean zM2;
        boolean z7;
        int[] iArr10;
        int i33;
        int length2;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        boolean z8;
        boolean z9;
        int length3;
        int i40;
        boolean z10;
        boolean z11;
        int i41;
        boolean z12;
        long jB;
        int i42;
        int iG2;
        int iF;
        int i43;
        int size4;
        int i44;
        int i45;
        int i46;
        int i47;
        int iIntValue;
        int i48;
        boolean z13;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar;
        int iV;
        int[] iArr11;
        int length4;
        int i49;
        int i50;
        int i51;
        boolean z14;
        boolean z15;
        int size5;
        int i52;
        boolean z16;
        boolean z17;
        List list2;
        s sVar2;
        int i53;
        int iMin2;
        boolean z18;
        int size6;
        int i54;
        Object obj;
        s sVar3;
        int i55;
        int[] iArr12;
        int i56;
        int i57;
        boolean z19;
        boolean z20;
        int i58;
        int i59;
        int i60;
        s sVar4;
        int i61;
        int iE;
        int[] iArr13;
        int i62;
        int i63;
        int i64;
        int i65;
        int i66;
        s sVar5;
        int i67;
        int i68;
        int i69;
        int iIntValue2;
        int i70;
        int iV2;
        int i71;
        s sVar6;
        int i72;
        boolean z21;
        boolean z22;
        int i73;
        int i74;
        r rVar;
        int size7;
        int i75;
        int i76;
        int[] iArr14;
        int i77;
        int[] iArrT;
        int i78;
        int i79;
        int i80;
        int i81;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar2;
        int i82;
        int i83;
        int[] iArrT2;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar3;
        lVar = lVar;
        com.google.net.cronet.okhttptransport.b bVar = lVar.f4182d;
        List list3 = lVar.b;
        int i84 = lVar.f4189k;
        List list4 = lVar.o;
        int i85 = lVar.f4190l;
        boolean z23 = lVar.f4184f;
        w wVar3 = lVar.f4180a;
        int i86 = lVar.s;
        int i87 = lVar.f4186h;
        k kVar2 = lVar.q;
        int i88 = lVar.f4188j;
        List list5 = list4;
        long j4 = lVar.f4183e;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar4 = lVar.r;
        t0 t0Var = lVar.f4185g;
        com.google.net.cronet.okhttptransport.b bVar2 = bVar;
        b2 b2Var = t0Var.b;
        t0 t0Var2 = t0Var;
        e eVar3 = lVar.f4181c;
        int iB = eVar3.b();
        List list6 = list3;
        long j5 = j4;
        long j6 = 4294967295L;
        if (iB <= 0 || i86 == 0) {
            int iK = androidx.compose.ui.unit.b.k(j5);
            int iJ = androidx.compose.ui.unit.b.j(j5);
            k0 k0Var2 = wVar3.t;
            ArrayList arrayList7 = new ArrayList();
            k kVar3 = lVar.q;
            k0Var2.d(0, iK, iJ, arrayList7, kVar3.f4176d.f4158c, kVar3, lVar.f4184f, b2Var.M(), lVar.s, lVar.n, 0, 0, lVar.f4191m, lVar.p);
            if (b2Var.M()) {
                j2 = j5;
            } else {
                long jB2 = wVar3.t.b();
                if (m.b(jB2, 0L)) {
                    j2 = j5;
                } else {
                    j2 = j5;
                    iK = c.g((int) (jB2 >> 32), j2);
                    iJ = c.f((int) (jB2 & 4294967295L), j2);
                }
            }
            a1 a1VarC0 = t0Var2.c0(iK, iJ, p0.c(), new o(4));
            long j7 = j2;
            boolean z24 = lVar.f4184f;
            EmptyList emptyList = EmptyList.f87280a;
            long jK = (((long) androidx.compose.ui.unit.b.k(j7)) << 32) | (((long) androidx.compose.ui.unit.b.j(j7)) & 4294967295L);
            int i89 = lVar.f4188j;
            int i90 = lVar.f4189k;
            return new q(iArr, iArr2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a1VarC0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, z24, false, lVar.f4182d, eVar3.b.b, t0Var2, iB, emptyList, jK, -i89, i90 + i87, i89, i90, lVar.f4190l, lVar.f4191m);
        }
        int[] iArrCopyOf2 = Arrays.copyOf(iArr, iArr.length);
        int[] iArrCopyOf3 = Arrays.copyOf(iArr2, iArr2.length);
        int length5 = iArrCopyOf2.length - 1;
        if (length5 >= 0) {
            while (true) {
                int i91 = length5 - 1;
                while (true) {
                    int i92 = iArrCopyOf2[length5];
                    if (i92 < iB && jVar4.f(i92, length5)) {
                        break;
                    }
                    w wVar4 = wVar3;
                    iArrCopyOf2[length5] = jVar4.o(iArrCopyOf2[length5], length5);
                    wVar3 = wVar4;
                }
                int i93 = iArrCopyOf2[length5];
                if (i93 >= 0) {
                    eVar3.b.b.G(i93);
                    if (jVar4.v(i93) == -2) {
                        int length6 = iArrCopyOf2.length;
                        int i94 = 0;
                        while (true) {
                            if (i94 >= length6) {
                                i94 = -1;
                                break;
                            }
                            int i95 = length6;
                            if (iArrCopyOf2[i94] == i93) {
                                break;
                            }
                            i94++;
                            length6 = i95;
                        }
                        int i96 = i94 + 1;
                        int i97 = i94;
                        if (i96 <= length5) {
                            while (true) {
                                if (iArrCopyOf2[i96] == i93) {
                                    iArrCopyOf2[i96] = jVar4.o(i93, i96);
                                }
                                if (i96 == length5) {
                                    break;
                                }
                                i96++;
                            }
                        }
                        length5 = i97;
                    }
                    jVar4.O(i93, length5);
                }
                if (i91 < 0) {
                    break;
                }
                length5 = i91;
                wVar3 = wVar3;
            }
        } else {
            wVar3 = wVar3;
        }
        H(-i2, iArrCopyOf3);
        r[] rVarArr2 = new r[i86];
        for (int i98 = 0; i98 < i86; i98++) {
            rVarArr2[i98] = new r(16);
        }
        H(-i88, iArrCopyOf3);
        boolean z25 = false;
        loop5: while (true) {
            int length7 = iArrCopyOf2.length;
            int i99 = 0;
            while (true) {
                if (i99 >= length7) {
                    z2 = z25;
                    rVarArr = rVarArr2;
                    iW = -1;
                    break loop5;
                }
                int i100 = iArrCopyOf2[i99];
                z2 = z25;
                rVarArr = rVarArr2;
                if (iArrCopyOf3[i99] >= Math.max(-i85, 0) || i100 <= 0) {
                    i99++;
                    z25 = z2;
                    i86 = i86;
                    i87 = i87;
                    rVarArr2 = rVarArr;
                }
            }
            iW = w(iArrCopyOf2);
            int i101 = iArrCopyOf2[iW];
            int length8 = iArrCopyOf3.length;
            int i102 = 0;
            while (i102 < length8) {
                int i103 = length8;
                if (iArrCopyOf2[i102] != iArrCopyOf2[iW]) {
                    int i104 = iArrCopyOf3[i102];
                    int i105 = iArrCopyOf3[iW];
                    if (i104 < i105) {
                        iArrCopyOf3[i102] = i105;
                    }
                }
                i102++;
                length8 = i103;
            }
            int iO = jVar4.o(i101, iW);
            if (iO < 0) {
                break;
            }
            long jA = lVar.a(eVar3, iO, iW);
            int i106 = i86;
            int i107 = (int) (jA & 4294967295L);
            int i108 = i87;
            int i109 = (int) (jA >> 32);
            int i110 = i107 - i109;
            jVar4.O(iO, i110 != 1 ? -2 : i109);
            s sVarJ = kVar2.J(iO, jA);
            int iE2 = E(iArrCopyOf3, jA);
            int[] iArrT3 = i110 != 1 ? jVar4.t(iO) : null;
            boolean z26 = z2;
            while (i109 < i107) {
                iArrCopyOf2[i109] = iO;
                int i111 = iO;
                int i112 = sVarJ.n + iE2 + (iArrT3 == null ? 0 : iArrT3[i109]);
                iArrCopyOf3[i109] = i112;
                if (i108 + i112 <= 0) {
                    z26 = true;
                }
                i109++;
                iO = i111;
            }
            i86 = i106;
            z25 = z26;
            i87 = i108;
            rVarArr2 = rVarArr;
        }
        int i113 = i86;
        int i114 = i87;
        int i115 = -i88;
        int i116 = iArrCopyOf3[0];
        if (i116 < i115) {
            int i117 = i115 - i116;
            H(i117, iArrCopyOf3);
            i3 = i2 - i117;
        } else {
            i3 = i2;
        }
        H(i88, iArrCopyOf3);
        int i118 = -1;
        if (iW == -1) {
            int length9 = iArrCopyOf2.length;
            int i119 = 0;
            while (true) {
                if (i119 >= length9) {
                    i119 = -1;
                    break;
                }
                if (iArrCopyOf2[i119] == 0) {
                    break;
                }
                i119++;
            }
            iW = i119;
            i118 = -1;
        }
        if (iW != i118 && G(iArrCopyOf2, lVar, iArrCopyOf3, iW) && z) {
            jVar4.H();
            int length10 = iArrCopyOf2.length;
            int[] iArr15 = new int[length10];
            int i120 = 0;
            while (i120 < length10) {
                iArr15[i120] = i118;
                i120++;
                i118 = -1;
            }
            int length11 = iArrCopyOf3.length;
            int[] iArr16 = new int[length11];
            for (int i121 = 0; i121 < length11; i121++) {
                iArr16[i121] = iArrCopyOf3[iW];
            }
            return F(lVar, i3, iArr15, iArr16, false);
        }
        int[] iArrCopyOf4 = Arrays.copyOf(iArrCopyOf2, iArrCopyOf2.length);
        int length12 = iArrCopyOf3.length;
        int[] iArr17 = new int[length12];
        for (int i122 = 0; i122 < length12; i122++) {
            iArr17[i122] = -iArrCopyOf3[i122];
        }
        int i123 = i85 + i115;
        int i124 = i84 + i114;
        if (i124 < 0) {
            i124 = 0;
        }
        int i125 = i3;
        int i126 = i115;
        int iX = x(iArrCopyOf4);
        int i127 = 0;
        boolean z27 = z2;
        while (true) {
            iArrCopyOf2 = iArrCopyOf2;
            if (iX == -1) {
                i4 = i113;
                break;
            }
            int i128 = i113;
            if (i127 >= i128) {
                i4 = i128;
                break;
            }
            int i129 = i127;
            int i130 = iArrCopyOf4[iX];
            i88 = i88;
            int length13 = iArrCopyOf4.length;
            iArrCopyOf3 = iArrCopyOf3;
            i85 = i85;
            int i131 = Integer.MAX_VALUE;
            int i132 = 0;
            iX = -1;
            while (i132 < length13) {
                int i133 = i132;
                int i134 = i130 + 1;
                int i135 = length13;
                int i136 = iArrCopyOf4[i133];
                if (i134 <= i136 && i136 < i131) {
                    i131 = i136;
                    iX = i133;
                }
                i132 = i133 + 1;
                length13 = i135;
            }
            int i137 = i129 + 1;
            if (i130 >= 0) {
                int i138 = iB;
                long jA2 = lVar.a(eVar3, i130, iX);
                s sVarJ2 = kVar2.J(i130, jA2);
                int i139 = (int) (jA2 & 4294967295L);
                int i140 = (int) (jA2 >> 32);
                int i141 = i139 - i140;
                jVar4.O(i130, i141 != 1 ? -2 : i140);
                int iE3 = E(iArr17, jA2);
                for (int i142 = i140; i142 < i139; i142++) {
                    iArr17[i142] = sVarJ2.n + iE3;
                    iArrCopyOf4[i142] = i130;
                    rVarArr[i142].addLast(sVarJ2);
                }
                if (iE3 < i123 && iArr17[i140] <= i123) {
                    sVarJ2.f4231l = false;
                    z27 = true;
                }
                if (i141 != 1) {
                    i113 = i128;
                    i127 = i113;
                } else {
                    i127 = i137;
                    i113 = i128;
                }
                iB = i138;
            } else {
                lVar = lVar;
                i127 = i137;
                i113 = i128;
                iX = iX;
                i88 = i88;
                iArrCopyOf3 = iArrCopyOf3;
                i85 = i85;
                iArrCopyOf2 = iArrCopyOf2;
            }
        }
        int[] iArr18 = iArrCopyOf3;
        int i143 = iB;
        int i144 = i85;
        int i145 = i88;
        loop16: while (true) {
            int i146 = 0;
            while (true) {
                if (i146 >= length12) {
                    i5 = i4;
                    for (int i147 = 0; i147 < i5; i147++) {
                        if (!rVarArr[i147].isEmpty()) {
                            i6 = i143;
                            i7 = 1;
                            break loop16;
                        }
                    }
                    break;
                }
                int i148 = iArr17[i146];
                if (i148 < i124 || i148 <= 0) {
                    i5 = i4;
                    break;
                }
                i146++;
            }
            int iX2 = x(iArr17);
            i7 = 1;
            int iK2 = x.K(iArrCopyOf4) + 1;
            i6 = i143;
            if (iK2 >= i6) {
                break;
            }
            int[] iArr19 = iArrCopyOf2;
            i143 = i6;
            androidx.compose.foundation.lazy.staggeredgrid.j jVar5 = jVar4;
            e eVar4 = eVar3;
            List list7 = list6;
            w wVar5 = wVar3;
            int i149 = i114;
            int i150 = i144;
            int[] iArr20 = iArrCopyOf4;
            int i151 = i124;
            long j8 = j5;
            int i152 = i5;
            int[] iArr21 = iArr17;
            List list8 = list5;
            t0 t0Var3 = t0Var2;
            int[] iArr22 = iArr18;
            long j9 = j6;
            long jA3 = lVar.a(eVar4, iK2, iX2);
            int i153 = (int) (jA3 & j9);
            int i154 = length12;
            int i155 = (int) (jA3 >> 32);
            int i156 = i153 - i155;
            if (i156 != 1) {
                i82 = i155;
                jVar2 = jVar5;
                i81 = -2;
            } else {
                i81 = i155;
                jVar2 = jVar5;
                i82 = i81;
            }
            jVar2.O(iK2, i81);
            s sVarJ3 = kVar2.J(iK2, jA3);
            int iE4 = E(iArr21, jA3);
            if (i156 != 1) {
                iArrT2 = jVar2.t(iK2);
                i83 = i152;
                if (iArrT2 == null) {
                    iArrT2 = new int[i83];
                }
            } else {
                i83 = i152;
                iArrT2 = null;
            }
            int i157 = i83;
            int i158 = i82;
            while (i158 < i153) {
                if (iArrT2 != null) {
                    iArrT2[i158] = iE4 - iArr21[i158];
                }
                iArr20[i158] = iK2;
                int i159 = i158;
                iArr21[i159] = sVarJ3.n + iE4;
                rVarArr[i159].addLast(sVarJ3);
                i158 = i159 + 1;
            }
            r rVar2 = (r) jVar2.f4174c;
            int iJ2 = androidx.compose.foundation.lazy.staggeredgrid.j.J(iK2, rVar2);
            if (iJ2 >= 0) {
                jVar3 = jVar2;
                if (iArrT2 == null) {
                    rVar2.remove(iJ2);
                } else {
                    ((i) rVar2.get(iJ2)).b = iArrT2;
                }
            } else if (iArrT2 == null) {
                jVar3 = jVar2;
            } else {
                jVar3 = jVar2;
                rVar2.add(-(iJ2 + 1), new i(iK2, iArrT2));
            }
            if (iE4 < i123 && iArr21[i82] <= i123) {
                sVarJ3.f4231l = false;
            }
            iArrCopyOf2 = iArr19;
            iArrCopyOf4 = iArr20;
            length12 = i154;
            i124 = i151;
            i114 = i149;
            wVar3 = wVar5;
            list6 = list7;
            eVar3 = eVar4;
            jVar4 = jVar3;
            iArr17 = iArr21;
            t0Var2 = t0Var3;
            iArr18 = iArr22;
            i144 = i150;
            list5 = list8;
            i4 = i157;
            j5 = j8;
            j6 = j9;
        }
        int i160 = 0;
        while (i160 < i5) {
            r rVar3 = rVarArr[i160];
            while (rVar3.size() > i7 && !((s) rVar3.first()).f4231l) {
                s sVar7 = (s) rVar3.removeFirst();
                int[] iArrT4 = sVar7.f4225f != i7 ? jVar4.t(sVar7.f4221a) : null;
                iArr18[i160] = iArr18[i160] - (sVar7.n + (iArrT4 == null ? 0 : iArrT4[i160]));
                i7 = 1;
            }
            s sVar8 = (s) rVar3.c();
            iArrCopyOf2[i160] = sVar8 != null ? sVar8.f4221a : -1;
            i160++;
            i7 = 1;
        }
        int length14 = iArrCopyOf4.length;
        int i161 = 0;
        while (true) {
            if (i161 >= length14) {
                i8 = i144;
                break;
            }
            if (iArrCopyOf4[i161] == i6 - 1) {
                i8 = i144;
                H(-i8, iArr17);
                break;
            }
            i161++;
        }
        int i162 = 0;
        while (true) {
            if (i162 >= length12) {
                i9 = i114;
                int i163 = i9 - iArr17[w(iArr17)];
                iArr3 = iArr18;
                H(-i163, iArr3);
                H(i163, iArr17);
                boolean z28 = false;
                loop44: while (true) {
                    int length15 = iArr3.length;
                    int i164 = 0;
                    while (true) {
                        if (i164 >= length15) {
                            int[] iArr23 = iArrCopyOf4;
                            i10 = i125;
                            iArr4 = iArr23;
                            z3 = z28;
                            i11 = i145;
                            lVar2 = lVar;
                            iArr5 = iArrCopyOf2;
                            i12 = i163;
                            break loop44;
                        }
                        z4 = z28;
                        int i165 = length15;
                        i11 = i145;
                        if (iArr3[i164] < i11) {
                            break;
                        }
                        i164++;
                        iArrCopyOf4 = iArrCopyOf4;
                        i125 = i125;
                        z28 = z4;
                        iArrCopyOf2 = iArrCopyOf2;
                        length12 = length12;
                        i145 = i11;
                        length15 = i165;
                    }
                    int iX3 = x(iArr3);
                    int iW2 = w(iArrCopyOf2);
                    if (iX3 != iW2) {
                        i12 = i163;
                        if (iArr3[iX3] == iArr3[iW2]) {
                            z5 = z4;
                            iX3 = iW2;
                        } else {
                            iX3 = iX3;
                            z5 = true;
                        }
                    } else {
                        i12 = i163;
                        z5 = z4;
                    }
                    int i166 = iArrCopyOf2[iX3];
                    z3 = z5;
                    if (i166 == -1) {
                        i166 = i6;
                    }
                    int iO2 = jVar4.o(i166, iX3);
                    if (iO2 < 0) {
                        int[] iArr24 = iArrCopyOf2;
                        if ((!z3 && !G(iArr24, lVar, iArr3, iX3)) || !z) {
                            int i167 = i125;
                            iArr4 = iArrCopyOf4;
                            i10 = i167;
                            iArr5 = iArr24;
                            lVar2 = lVar;
                            break;
                        }
                        jVar4.H();
                        int length16 = iArr24.length;
                        int[] iArr25 = new int[length16];
                        for (int i168 = 0; i168 < length16; i168++) {
                            iArr25[i168] = -1;
                        }
                        int length17 = iArr3.length;
                        int[] iArr26 = new int[length17];
                        for (int i169 = 0; i169 < length17; i169++) {
                            iArr26[i169] = iArr3[iX3];
                        }
                        return F(lVar, i125, iArr25, iArr26, false);
                    }
                    int[] iArr27 = iArrCopyOf4;
                    int i170 = i125;
                    int i171 = length12;
                    int i172 = i5;
                    int i173 = i6;
                    int[] iArr28 = iArrCopyOf2;
                    long jA4 = lVar.a(eVar3, iO2, iX3);
                    e eVar5 = eVar3;
                    int i174 = (int) (jA4 & j6);
                    int i175 = (int) (jA4 >> 32);
                    int i176 = i174 - i175;
                    jVar4.O(iO2, i176 != 1 ? -2 : i175);
                    s sVarJ4 = kVar2.J(iO2, jA4);
                    int iE5 = E(iArr3, jA4);
                    int[] iArrT5 = i176 != 1 ? jVar4.t(iO2) : null;
                    boolean z29 = z3;
                    int[] iArr29 = iArrT5;
                    int i177 = i175;
                    while (i177 < i174) {
                        int i178 = i174;
                        if (iArr3[i177] != iE5) {
                            z29 = true;
                        }
                        rVarArr[i177].addFirst(sVarJ4);
                        iArr28[i177] = iO2;
                        iArr3[i177] = sVarJ4.n + iE5 + (iArr29 == null ? 0 : iArr29[i177]);
                        i177++;
                        i174 = i178;
                    }
                    iArrCopyOf4 = iArr27;
                    i125 = i170;
                    iArrCopyOf2 = iArr28;
                    z28 = z29;
                    i163 = i12;
                    length12 = i171;
                    eVar3 = eVar5;
                    i5 = i172;
                    i6 = i173;
                    i145 = i11;
                }
                i13 = i5;
                i14 = i6;
                eVar = eVar3;
                if (!z3 || !z) {
                    i15 = i10 + i12;
                    int i179 = iArr3[x(iArr3)];
                    if (i179 >= 0) {
                        break;
                    }
                    i15 += i179;
                    H(i179, iArr17);
                    H(-i179, iArr3);
                    break;
                }
                jVar4.H();
                return F(lVar2, i10, iArr5, iArr3, false);
            }
            i9 = i114;
            if (iArr17[i162] >= i9) {
                lVar2 = lVar;
                i13 = i5;
                i14 = i6;
                eVar = eVar3;
                i11 = i145;
                iArr3 = iArr18;
                i15 = i125;
                length12 = length12;
                iArr5 = iArrCopyOf2;
                iArr4 = iArrCopyOf4;
                i10 = i15;
                break;
            }
            i162++;
            i114 = i9;
        }
        if (!b2Var.M()) {
            wVar = wVar3;
            if (wVar.f4244a) {
                fFloatValue = ((Number) ((w2) ((androidx.compose.animation.core.j) wVar.w.b).b).getValue()).floatValue();
            }
            if (Integer.signum(Math.round(fFloatValue)) == Integer.signum(i15) || Math.abs(Math.round(fFloatValue)) < Math.abs(i15)) {
                f2 = fFloatValue;
            } else {
                f2 = i15;
            }
            f3 = fFloatValue - f2;
            zM = b2Var.M();
            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (zM && i15 > i10 && f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f4 = (i15 - i10) + f3;
            }
            iArrCopyOf = Arrays.copyOf(iArr3, iArr3.length);
            length = iArrCopyOf.length;
            for (i16 = 0; i16 < length; i16++) {
                iArrCopyOf[i16] = -iArrCopyOf[i16];
            }
            i17 = i13;
            if (i11 > i8) {
                i74 = 0;
                while (i74 < i17) {
                    rVar = rVarArr[i74];
                    size7 = rVar.size();
                    i75 = i74;
                    i76 = 0;
                    while (true) {
                        if (i76 < size7) {
                            iArr14 = iArr5;
                            i77 = i11;
                            break;
                        }
                        iArr14 = iArr5;
                        s sVar9 = (s) rVar.get(i76);
                        i77 = i11;
                        iArrT = jVar4.t(sVar9.f4221a);
                        int i180 = sVar9.n;
                        if (iArrT == null) {
                            i78 = 0;
                        } else {
                            i78 = iArrT[i75];
                        }
                        i79 = i180 + i78;
                        if (i76 == rVar.size() - 1 || (i80 = iArr3[i75]) == 0 || i80 < i79) {
                            break;
                        }
                        iArr3[i75] = i80 - i79;
                        i76++;
                        iArr14[i75] = ((s) rVar.get(i76)).f4221a;
                        iArr5 = iArr14;
                        i11 = i77;
                    }
                    i74 = i75 + 1;
                    iArr5 = iArr14;
                    i11 = i77;
                }
            }
            iArr6 = iArr5;
            int i181 = i11;
            i18 = i84 + i181;
            if (z23) {
                iG = androidx.compose.ui.unit.b.i(j5);
                j3 = j5;
            } else {
                j3 = j5;
                iG = c.g(x.K(iArr17) + i18, j3);
            }
            i19 = iG;
            if (z23) {
                iH = c.f(x.K(iArr17) + i18, j3);
            } else {
                iH = androidx.compose.ui.unit.b.h(j3);
            }
            i20 = iH;
            if (z23) {
                i21 = i20;
            } else {
                i21 = i19;
            }
            iMin = i84 + (Math.min(i21, i9) - i181);
            i22 = iArrCopyOf[0];
            size = list6.size() - 1;
            if (size >= 0) {
                i68 = size;
                arrayList = null;
                while (true) {
                    i69 = i68 - 1;
                    iArr7 = iArr17;
                    list = list6;
                    iIntValue2 = ((Number) list.get(i68)).intValue();
                    i70 = i22;
                    iV2 = jVar4.v(iIntValue2);
                    i23 = i9;
                    if (iV2 != -2 || iV2 == -1) {
                        i71 = 0;
                        while (true) {
                            if (i71 < i17) {
                                sVar6 = (s) rVarArr[i71].c();
                                if (sVar6 != null) {
                                    i72 = sVar6.f4221a;
                                } else {
                                    i72 = -1;
                                }
                                if (i72 > iIntValue2) {
                                    z21 = true;
                                } else {
                                    z21 = false;
                                }
                                if (z21) {
                                    i71++;
                                }
                            }
                        }
                    } else {
                        s sVar10 = (s) rVarArr[iV2].c();
                        z22 = (sVar10 != null ? sVar10.f4221a : -1) > iIntValue2;
                    }
                    eVar2 = eVar;
                    if (z22) {
                        long jA5 = lVar2.a(eVar2, iIntValue2, 0);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        List list9 = arrayList;
                        s sVarJ5 = kVar2.J(iIntValue2, jA5);
                        i73 = i70 - sVarJ5.n;
                        sVarJ5.m(i73, 0, iMin);
                        list9.add(sVarJ5);
                        arrayList = list9;
                    } else {
                        i73 = i70;
                    }
                    if (i69 < 0) {
                        break;
                    }
                    i22 = i73;
                    j3 = j3;
                    eVar = eVar2;
                    list6 = list;
                    i68 = i69;
                    iArr17 = iArr7;
                    i9 = i23;
                }
            } else {
                i23 = i9;
                iArr7 = iArr17;
                list = list6;
                eVar2 = eVar;
                j3 = j3;
                arrayList = null;
            }
            if (arrayList == null) {
                arrayList = EmptyList.f87280a;
            }
            size2 = 0;
            for (i24 = 0; i24 < i17; i24++) {
                size2 += rVarArr[i24].size();
            }
            arrayList2 = new ArrayList(size2);
            loop28: while (true) {
                i25 = 0;
                while (true) {
                    if (i25 < i17) {
                        break loop28;
                    }
                    if (!rVarArr[i25].isEmpty()) {
                        break;
                    }
                    i25++;
                    bVar2 = bVar2;
                }
                i58 = Integer.MAX_VALUE;
                i59 = -1;
                i60 = 0;
                while (i60 < i17) {
                    i66 = i60;
                    sVar5 = (s) rVarArr[i60].c();
                    if (sVar5 != null) {
                        i67 = sVar5.f4221a;
                    } else {
                        i67 = Integer.MAX_VALUE;
                    }
                    if (i58 > i67) {
                        i58 = i67;
                        i59 = i66;
                    }
                    i60 = i66 + 1;
                }
                sVar4 = (s) rVarArr[i59].removeFirst();
                i61 = sVar4.f4224e;
                if (i61 != i59) {
                    int i182 = i59;
                    int i183 = i17;
                    w wVar6 = wVar;
                    long j10 = (((long) i61) << 32) | (((long) (sVar4.f4225f + i61)) & j6);
                    iE = E(iArrCopyOf, j10);
                    com.google.net.cronet.okhttptransport.b bVar3 = bVar2;
                    iArr13 = iArrCopyOf;
                    i62 = ((int[]) bVar3.f23455a)[i182];
                    i63 = i126;
                    if (sVar4.f4232m + iE >= i63 && iE <= i124) {
                        sVar4.m(iE, i62, iMin);
                        arrayList2.add(sVar4);
                    }
                    i126 = i63;
                    i65 = (int) (j10 & j6);
                    for (i64 = (int) (j10 >> 32); i64 < i65; i64++) {
                        iArr13[i64] = sVar4.n + iE;
                    }
                    iArrCopyOf = iArr13;
                    wVar = wVar6;
                    i17 = i183;
                    bVar2 = bVar3;
                }
            }
            wVar2 = wVar;
            com.google.net.cronet.okhttptransport.b bVar4 = bVar2;
            i26 = iArrCopyOf[0];
            sVar = (s) CollectionsKt.d0(arrayList2);
            if (sVar != null) {
                i27 = sVar.f4221a;
            } else {
                i27 = -1;
            }
            if (b2Var.M() || list5 == null || list5.isEmpty()) {
                iArr8 = iArr3;
                i28 = i124;
                jVar4 = jVar4;
                arrayList2 = arrayList2;
                arrayList3 = null;
            } else {
                int size8 = list5.size() - 1;
                while (true) {
                    if (-1 >= size8) {
                        list2 = list5;
                        sVar2 = null;
                        break;
                    }
                    list2 = list5;
                    if (((s) list2.get(size8)).f4221a > i27 && (size8 == 0 || ((s) list2.get(size8 - 1)).f4221a <= i27)) {
                        sVar2 = (s) list2.get(size8);
                        break;
                    }
                    size8--;
                    list5 = list2;
                }
                s sVar11 = (s) CollectionsKt.c0(list2);
                if (sVar2 != null && (i53 = sVar2.f4221a) <= (iMin2 = Math.min(sVar11.f4221a, i14 - 1))) {
                    arrayList3 = null;
                    while (true) {
                        if (arrayList3 != null) {
                            i28 = i124;
                            int size9 = arrayList3.size();
                            iArr8 = iArr3;
                            int i184 = 0;
                            while (true) {
                                if (i184 >= size9) {
                                    z20 = false;
                                    break;
                                }
                                int i185 = i184;
                                if (((s) arrayList3.get(i184)).f4221a == i53) {
                                    z20 = true;
                                    break;
                                }
                                i184 = i185 + 1;
                            }
                            z18 = z20;
                            if (z18) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                size6 = list2.size();
                                i54 = 0;
                                while (true) {
                                    if (i54 < size6) {
                                        obj = null;
                                        break;
                                    }
                                    obj = list2.get(i54);
                                    i57 = size6;
                                    if (((s) obj).f4221a == i53) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    if (z19) {
                                        break;
                                    }
                                    i54++;
                                    size6 = i57;
                                }
                                sVar3 = (s) obj;
                                if (sVar3 != null) {
                                    i55 = sVar3.f4224e;
                                } else {
                                    i55 = 0;
                                }
                                s sVarJ6 = kVar2.J(i53, lVar2.a(eVar2, i53, i55));
                                arrayList3.add(sVarJ6);
                                iArr12 = (int[]) bVar4.f23455a;
                                if (iArr12.length > i55) {
                                    i56 = iArr12[i55];
                                } else {
                                    i56 = 0;
                                }
                                sVarJ6.m(i26, i56, iMin);
                                i26 = sVarJ6.n + i26;
                            }
                            if (i53 != iMin2) {
                                break;
                            }
                            i53++;
                            arrayList2 = arrayList2;
                            i124 = i28;
                            iArr3 = iArr8;
                            jVar4 = jVar4;
                        } else {
                            iArr8 = iArr3;
                            i28 = i124;
                        }
                        if (z18) {
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            size6 = list2.size();
                            i54 = 0;
                            while (true) {
                                if (i54 < size6) {
                                    obj = null;
                                    break;
                                }
                                obj = list2.get(i54);
                                i57 = size6;
                                if (((s) obj).f4221a == i53) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                if (z19) {
                                    break;
                                    break;
                                }
                                i54++;
                                size6 = i57;
                            }
                            sVar3 = (s) obj;
                            if (sVar3 != null) {
                                i55 = sVar3.f4224e;
                            } else {
                                i55 = 0;
                            }
                            s sVarJ7 = kVar2.J(i53, lVar2.a(eVar2, i53, i55));
                            arrayList3.add(sVarJ7);
                            iArr12 = (int[]) bVar4.f23455a;
                            if (iArr12.length > i55) {
                                i56 = iArr12[i55];
                            } else {
                                i56 = 0;
                            }
                            sVarJ7.m(i26, i56, iMin);
                            i26 = sVarJ7.n + i26;
                        }
                        if (i53 != iMin2) {
                            break;
                            break;
                        }
                        i53++;
                        arrayList2 = arrayList2;
                        i124 = i28;
                        iArr3 = iArr8;
                        jVar4 = jVar4;
                    }
                } else {
                    iArr8 = iArr3;
                    i28 = i124;
                    jVar4 = jVar4;
                    arrayList2 = arrayList2;
                    arrayList3 = null;
                }
            }
            size3 = list.size();
            arrayList4 = null;
            i29 = 0;
            while (i29 < size3) {
                iIntValue = ((Number) list.get(i29)).intValue();
                i48 = i14;
                if (iIntValue < i48) {
                    if (arrayList3 != null) {
                        size5 = arrayList3.size();
                        i52 = 0;
                        while (true) {
                            if (i52 < size5) {
                                z16 = false;
                                break;
                            }
                            if (((s) arrayList3.get(i52)).f4221a == iIntValue) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            if (z17) {
                                z16 = true;
                                break;
                            }
                            i52++;
                        }
                        if (z16) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        iArr11 = iArr4;
                        i49 = size3;
                        jVar = jVar4;
                    } else {
                        jVar = jVar4;
                        iV = jVar.v(iIntValue);
                        if (iV != -2 || iV == -1) {
                            iArr11 = iArr4;
                            length4 = iArr11.length;
                            i49 = size3;
                            i50 = 0;
                            while (true) {
                                if (i50 < length4) {
                                    i51 = i50;
                                    if (iArr11[i51] < iIntValue) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        i50 = i51 + 1;
                                    }
                                } else {
                                    z15 = true;
                                }
                            }
                        } else if (iArr4[iV] < iIntValue) {
                            iArr11 = iArr4;
                            i49 = size3;
                            z15 = true;
                        } else {
                            iArr11 = iArr4;
                            i49 = size3;
                        }
                    }
                    z15 = false;
                } else {
                    iArr11 = iArr4;
                    i49 = size3;
                    jVar = jVar4;
                    z15 = false;
                }
                jVar4 = jVar;
                int[] iArr30 = iArr11;
                if (z15) {
                    long jA6 = lVar2.a(eVar2, iIntValue, 0);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    s sVarJ8 = kVar2.J(iIntValue, jA6);
                    sVarJ8.m(i26, 0, iMin);
                    int i186 = sVarJ8.n + i26;
                    arrayList4.add(sVarJ8);
                    i26 = i186;
                }
                i29++;
                size3 = i49;
                i14 = i48;
                iArr4 = iArr30;
            }
            iArr9 = iArr4;
            i30 = i14;
            if (arrayList4 == null) {
                arrayList4 = EmptyList.f87280a;
            }
            arrayList5 = new ArrayList();
            arrayList5.addAll(arrayList);
            arrayList6 = arrayList2;
            arrayList5.addAll(arrayList6);
            if (arrayList3 != null) {
                arrayList5.addAll(arrayList3);
            }
            arrayList5.addAll(arrayList4);
            k0Var = wVar2.t;
            i31 = (int) f2;
            kVar = lVar2.q;
            o1Var = kVar.f4176d.f4158c;
            z6 = lVar2.f4184f;
            i32 = lVar2.s;
            zM2 = b2Var.M();
            z7 = lVar2.n;
            iArr10 = iArr8;
            if (iArr10.length != 0) {
                retrofit2.b.a();
                return null;
            }
            i33 = iArr10[0];
            length2 = iArr10.length - 1;
            if (1 <= length2) {
                i45 = 1;
                i46 = i33;
                while (true) {
                    i47 = iArr10[i45];
                    if (i46 > i47) {
                        i46 = i47;
                    }
                    if (i45 != length2) {
                        break;
                    }
                    i45++;
                }
                i34 = i46;
            } else {
                i34 = i33;
            }
            k0Var.d(i31, i19, i20, arrayList5, o1Var, kVar, z6, zM2, i32, z7, i34, x.K(iArr7) + i18, lVar2.f4191m, lVar2.p);
            if (!b2Var.M()) {
                jB = wVar2.t.b();
                i35 = i30;
                if (!m.b(jB, 0L)) {
                    if (z23) {
                        i42 = i20;
                    } else {
                        i42 = i19;
                    }
                    long j11 = j3;
                    iG2 = c.g(Math.max(i19, (int) (jB >> 32)), j11);
                    iF = c.f(Math.max(i20, (int) (jB & j6)), j11);
                    if (z23) {
                        i43 = iF;
                    } else {
                        i43 = iG2;
                    }
                    if (i43 != i42) {
                        size4 = arrayList5.size();
                        for (i44 = 0; i44 < size4; i44++) {
                            s sVar12 = (s) arrayList5.get(i44);
                            sVar12.o = i43;
                            sVar12.q = sVar12.f4227h + i43;
                        }
                    }
                    i37 = iG2;
                    i36 = iF;
                }
                i38 = length12;
                i39 = 0;
                while (true) {
                    if (i39 >= i38) {
                        z8 = false;
                        break;
                    }
                    i41 = i23;
                    if (iArr7[i39] > i41) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        z8 = true;
                        break;
                    }
                    i39++;
                    i23 = i41;
                }
                if (z8) {
                    z9 = true;
                } else {
                    length3 = iArr9.length;
                    i40 = 0;
                    while (true) {
                        if (i40 < length3) {
                            z10 = true;
                            break;
                        }
                        if (iArr9[i40] < i35 - 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!z11) {
                            z10 = false;
                            break;
                        }
                        i40++;
                    }
                    if (z10) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
                t0 t0Var4 = t0Var2;
                l lVar3 = lVar2;
                return new q(iArr6, iArr10, f2, t0Var4.c0(i37, i36, p0.c(), new androidx.compose.foundation.lazy.staggeredgrid.m(lVar2, arrayList5, false, lVar2.f4187i, t0Var4)), f4, z9, lVar3.f4184f, z27, lVar3.f4182d, eVar2.b.b, t0Var4, i35, arrayList6, (((long) i37) << 32) | (((long) i36) & j6), i126, i28, lVar3.f4188j, lVar3.f4189k, lVar3.f4190l, lVar3.f4191m);
            }
            i35 = i30;
            i36 = i20;
            i37 = i19;
            i38 = length12;
            i39 = 0;
            while (true) {
                if (i39 >= i38) {
                    z8 = false;
                    break;
                }
                i41 = i23;
                if (iArr7[i39] > i41) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    z8 = true;
                    break;
                }
                i39++;
                i23 = i41;
            }
            if (z8) {
                length3 = iArr9.length;
                i40 = 0;
                while (true) {
                    if (i40 < length3) {
                        z10 = true;
                        break;
                    }
                    if (iArr9[i40] < i35 - 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        z10 = false;
                        break;
                    }
                    i40++;
                }
                if (z10) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            } else {
                z9 = true;
            }
            t0 t0Var5 = t0Var2;
            l lVar4 = lVar2;
            return new q(iArr6, iArr10, f2, t0Var5.c0(i37, i36, p0.c(), new androidx.compose.foundation.lazy.staggeredgrid.m(lVar2, arrayList5, false, lVar2.f4187i, t0Var5)), f4, z9, lVar4.f4184f, z27, lVar4.f4182d, eVar2.b.b, t0Var5, i35, arrayList6, (((long) i37) << 32) | (((long) i36) & j6), i126, i28, lVar4.f4188j, lVar4.f4189k, lVar4.f4190l, lVar4.f4191m);
        }
        wVar = wVar3;
        fFloatValue = wVar.o;
        if (Integer.signum(Math.round(fFloatValue)) == Integer.signum(i15)) {
            f2 = fFloatValue;
        } else {
            f2 = fFloatValue;
        }
        f3 = fFloatValue - f2;
        zM = b2Var.M();
        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (zM) {
            f4 = (i15 - i10) + f3;
        }
        iArrCopyOf = Arrays.copyOf(iArr3, iArr3.length);
        length = iArrCopyOf.length;
        while (i16 < length) {
            iArrCopyOf[i16] = -iArrCopyOf[i16];
        }
        i17 = i13;
        if (i11 > i8) {
            i74 = 0;
            while (i74 < i17) {
                rVar = rVarArr[i74];
                size7 = rVar.size();
                i75 = i74;
                i76 = 0;
                while (true) {
                    if (i76 < size7) {
                        iArr14 = iArr5;
                        i77 = i11;
                        break;
                        break;
                    }
                    iArr14 = iArr5;
                    s sVar13 = (s) rVar.get(i76);
                    i77 = i11;
                    iArrT = jVar4.t(sVar13.f4221a);
                    int i187 = sVar13.n;
                    if (iArrT == null) {
                        i78 = 0;
                    } else {
                        i78 = iArrT[i75];
                    }
                    i79 = i187 + i78;
                    if (i76 == rVar.size() - 1) {
                        break;
                    }
                    break;
                    iArr3[i75] = i80 - i79;
                    i76++;
                    iArr14[i75] = ((s) rVar.get(i76)).f4221a;
                    iArr5 = iArr14;
                    i11 = i77;
                }
                i74 = i75 + 1;
                iArr5 = iArr14;
                i11 = i77;
            }
        }
        iArr6 = iArr5;
        int i188 = i11;
        i18 = i84 + i188;
        if (z23) {
            iG = androidx.compose.ui.unit.b.i(j5);
            j3 = j5;
        } else {
            j3 = j5;
            iG = c.g(x.K(iArr17) + i18, j3);
        }
        i19 = iG;
        if (z23) {
            iH = c.f(x.K(iArr17) + i18, j3);
        } else {
            iH = androidx.compose.ui.unit.b.h(j3);
        }
        i20 = iH;
        if (z23) {
            i21 = i20;
        } else {
            i21 = i19;
        }
        iMin = i84 + (Math.min(i21, i9) - i188);
        i22 = iArrCopyOf[0];
        size = list6.size() - 1;
        if (size >= 0) {
            i68 = size;
            arrayList = null;
            while (true) {
                i69 = i68 - 1;
                iArr7 = iArr17;
                list = list6;
                iIntValue2 = ((Number) list.get(i68)).intValue();
                i70 = i22;
                iV2 = jVar4.v(iIntValue2);
                i23 = i9;
                if (iV2 != -2) {
                    i71 = 0;
                    while (true) {
                        if (i71 < i17) {
                            eVar2 = eVar;
                            if (z22) {
                                long jA7 = lVar2.a(eVar2, iIntValue2, 0);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                List list10 = arrayList;
                                s sVarJ9 = kVar2.J(iIntValue2, jA7);
                                i73 = i70 - sVarJ9.n;
                                sVarJ9.m(i73, 0, iMin);
                                list10.add(sVarJ9);
                                arrayList = list10;
                            } else {
                                i73 = i70;
                            }
                            if (i69 < 0) {
                                break;
                                break;
                            }
                            i22 = i73;
                            j3 = j3;
                            eVar = eVar2;
                            list6 = list;
                            i68 = i69;
                            iArr17 = iArr7;
                            i9 = i23;
                        } else {
                            sVar6 = (s) rVarArr[i71].c();
                            if (sVar6 != null) {
                                i72 = sVar6.f4221a;
                            } else {
                                i72 = -1;
                            }
                            if (i72 > iIntValue2) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z21) {
                                eVar2 = eVar;
                                if (z22) {
                                    long jA8 = lVar2.a(eVar2, iIntValue2, 0);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    List list11 = arrayList;
                                    s sVarJ10 = kVar2.J(iIntValue2, jA8);
                                    i73 = i70 - sVarJ10.n;
                                    sVarJ10.m(i73, 0, iMin);
                                    list11.add(sVarJ10);
                                    arrayList = list11;
                                } else {
                                    i73 = i70;
                                }
                                if (i69 < 0) {
                                    break;
                                    break;
                                }
                                i22 = i73;
                                j3 = j3;
                                eVar = eVar2;
                                list6 = list;
                                i68 = i69;
                                iArr17 = iArr7;
                                i9 = i23;
                            } else {
                                i71++;
                            }
                        }
                    }
                } else {
                    i71 = 0;
                    while (true) {
                        if (i71 < i17) {
                            eVar2 = eVar;
                            if (z22) {
                                long jA9 = lVar2.a(eVar2, iIntValue2, 0);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                List list12 = arrayList;
                                s sVarJ11 = kVar2.J(iIntValue2, jA9);
                                i73 = i70 - sVarJ11.n;
                                sVarJ11.m(i73, 0, iMin);
                                list12.add(sVarJ11);
                                arrayList = list12;
                            } else {
                                i73 = i70;
                            }
                            if (i69 < 0) {
                                break;
                                break;
                            }
                            i22 = i73;
                            j3 = j3;
                            eVar = eVar2;
                            list6 = list;
                            i68 = i69;
                            iArr17 = iArr7;
                            i9 = i23;
                        } else {
                            sVar6 = (s) rVarArr[i71].c();
                            if (sVar6 != null) {
                                i72 = sVar6.f4221a;
                            } else {
                                i72 = -1;
                            }
                            if (i72 > iIntValue2) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z21) {
                                eVar2 = eVar;
                                if (z22) {
                                    long jA10 = lVar2.a(eVar2, iIntValue2, 0);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    List list13 = arrayList;
                                    s sVarJ12 = kVar2.J(iIntValue2, jA10);
                                    i73 = i70 - sVarJ12.n;
                                    sVarJ12.m(i73, 0, iMin);
                                    list13.add(sVarJ12);
                                    arrayList = list13;
                                } else {
                                    i73 = i70;
                                }
                                if (i69 < 0) {
                                    break;
                                    break;
                                }
                                i22 = i73;
                                j3 = j3;
                                eVar = eVar2;
                                list6 = list;
                                i68 = i69;
                                iArr17 = iArr7;
                                i9 = i23;
                            } else {
                                i71++;
                            }
                        }
                    }
                }
            }
        } else {
            i23 = i9;
            iArr7 = iArr17;
            list = list6;
            eVar2 = eVar;
            j3 = j3;
            arrayList = null;
        }
        if (arrayList == null) {
            arrayList = EmptyList.f87280a;
        }
        size2 = 0;
        while (i24 < i17) {
            size2 += rVarArr[i24].size();
        }
        arrayList2 = new ArrayList(size2);
        loop28: while (true) {
            i25 = 0;
            while (true) {
                if (i25 < i17) {
                    break loop28;
                    break loop28;
                }
                if (!rVarArr[i25].isEmpty()) {
                    break;
                }
                i25++;
                bVar2 = bVar2;
            }
            i58 = Integer.MAX_VALUE;
            i59 = -1;
            i60 = 0;
            while (i60 < i17) {
                i66 = i60;
                sVar5 = (s) rVarArr[i60].c();
                if (sVar5 != null) {
                    i67 = sVar5.f4221a;
                } else {
                    i67 = Integer.MAX_VALUE;
                }
                if (i58 > i67) {
                    i58 = i67;
                    i59 = i66;
                }
                i60 = i66 + 1;
            }
            sVar4 = (s) rVarArr[i59].removeFirst();
            i61 = sVar4.f4224e;
            if (i61 != i59) {
                int i189 = i59;
                int i1810 = i17;
                w wVar7 = wVar;
                long j12 = (((long) i61) << 32) | (((long) (sVar4.f4225f + i61)) & j6);
                iE = E(iArrCopyOf, j12);
                com.google.net.cronet.okhttptransport.b bVar5 = bVar2;
                iArr13 = iArrCopyOf;
                i62 = ((int[]) bVar5.f23455a)[i189];
                i63 = i126;
                if (sVar4.f4232m + iE >= i63) {
                    sVar4.m(iE, i62, iMin);
                    arrayList2.add(sVar4);
                }
                i126 = i63;
                i65 = (int) (j12 & j6);
                while (i64 < i65) {
                    iArr13[i64] = sVar4.n + iE;
                }
                iArrCopyOf = iArr13;
                wVar = wVar7;
                i17 = i1810;
                bVar2 = bVar5;
            }
        }
        wVar2 = wVar;
        com.google.net.cronet.okhttptransport.b bVar6 = bVar2;
        i26 = iArrCopyOf[0];
        sVar = (s) CollectionsKt.d0(arrayList2);
        if (sVar != null) {
            i27 = sVar.f4221a;
        } else {
            i27 = -1;
        }
        if (b2Var.M()) {
            iArr8 = iArr3;
            i28 = i124;
            jVar4 = jVar4;
            arrayList2 = arrayList2;
            arrayList3 = null;
        } else {
            iArr8 = iArr3;
            i28 = i124;
            jVar4 = jVar4;
            arrayList2 = arrayList2;
            arrayList3 = null;
        }
        size3 = list.size();
        arrayList4 = null;
        i29 = 0;
        while (i29 < size3) {
            iIntValue = ((Number) list.get(i29)).intValue();
            i48 = i14;
            if (iIntValue < i48) {
                if (arrayList3 != null) {
                    size5 = arrayList3.size();
                    i52 = 0;
                    while (true) {
                        if (i52 < size5) {
                            z16 = false;
                            break;
                        }
                        if (((s) arrayList3.get(i52)).f4221a == iIntValue) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            z16 = true;
                            break;
                        }
                        i52++;
                    }
                    if (z16) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                } else {
                    z13 = false;
                }
                if (z13) {
                    iArr11 = iArr4;
                    i49 = size3;
                    jVar = jVar4;
                } else {
                    jVar = jVar4;
                    iV = jVar.v(iIntValue);
                    if (iV != -2) {
                        iArr11 = iArr4;
                        length4 = iArr11.length;
                        i49 = size3;
                        i50 = 0;
                        while (true) {
                            if (i50 < length4) {
                                i51 = i50;
                                if (iArr11[i51] < iIntValue) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    i50 = i51 + 1;
                                }
                            } else {
                                z15 = true;
                            }
                        }
                    } else {
                        iArr11 = iArr4;
                        length4 = iArr11.length;
                        i49 = size3;
                        i50 = 0;
                        while (true) {
                            if (i50 < length4) {
                                i51 = i50;
                                if (iArr11[i51] < iIntValue) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    i50 = i51 + 1;
                                }
                            } else {
                                z15 = true;
                            }
                        }
                    }
                }
                z15 = false;
            } else {
                iArr11 = iArr4;
                i49 = size3;
                jVar = jVar4;
                z15 = false;
            }
            jVar4 = jVar;
            int[] iArr31 = iArr11;
            if (z15) {
                long jA11 = lVar2.a(eVar2, iIntValue, 0);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                s sVarJ13 = kVar2.J(iIntValue, jA11);
                sVarJ13.m(i26, 0, iMin);
                int i1811 = sVarJ13.n + i26;
                arrayList4.add(sVarJ13);
                i26 = i1811;
            }
            i29++;
            size3 = i49;
            i14 = i48;
            iArr4 = iArr31;
        }
        iArr9 = iArr4;
        i30 = i14;
        if (arrayList4 == null) {
            arrayList4 = EmptyList.f87280a;
        }
        arrayList5 = new ArrayList();
        arrayList5.addAll(arrayList);
        arrayList6 = arrayList2;
        arrayList5.addAll(arrayList6);
        if (arrayList3 != null) {
            arrayList5.addAll(arrayList3);
        }
        arrayList5.addAll(arrayList4);
        k0Var = wVar2.t;
        i31 = (int) f2;
        kVar = lVar2.q;
        o1Var = kVar.f4176d.f4158c;
        z6 = lVar2.f4184f;
        i32 = lVar2.s;
        zM2 = b2Var.M();
        z7 = lVar2.n;
        iArr10 = iArr8;
        if (iArr10.length != 0) {
            retrofit2.b.a();
            return null;
        }
        i33 = iArr10[0];
        length2 = iArr10.length - 1;
        if (1 <= length2) {
            i45 = 1;
            i46 = i33;
            while (true) {
                i47 = iArr10[i45];
                if (i46 > i47) {
                    i46 = i47;
                }
                if (i45 != length2) {
                    break;
                    break;
                }
                i45++;
            }
            i34 = i46;
        } else {
            i34 = i33;
        }
        k0Var.d(i31, i19, i20, arrayList5, o1Var, kVar, z6, zM2, i32, z7, i34, x.K(iArr7) + i18, lVar2.f4191m, lVar2.p);
        if (!b2Var.M()) {
            jB = wVar2.t.b();
            i35 = i30;
            if (!m.b(jB, 0L)) {
                if (z23) {
                    i42 = i20;
                } else {
                    i42 = i19;
                }
                long j13 = j3;
                iG2 = c.g(Math.max(i19, (int) (jB >> 32)), j13);
                iF = c.f(Math.max(i20, (int) (jB & j6)), j13);
                if (z23) {
                    i43 = iF;
                } else {
                    i43 = iG2;
                }
                if (i43 != i42) {
                    size4 = arrayList5.size();
                    while (i44 < size4) {
                        s sVar14 = (s) arrayList5.get(i44);
                        sVar14.o = i43;
                        sVar14.q = sVar14.f4227h + i43;
                    }
                }
                i37 = iG2;
                i36 = iF;
            }
            i38 = length12;
            i39 = 0;
            while (true) {
                if (i39 >= i38) {
                    z8 = false;
                    break;
                }
                i41 = i23;
                if (iArr7[i39] > i41) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    z8 = true;
                    break;
                }
                i39++;
                i23 = i41;
            }
            if (z8) {
                length3 = iArr9.length;
                i40 = 0;
                while (true) {
                    if (i40 < length3) {
                        z10 = true;
                        break;
                    }
                    if (iArr9[i40] < i35 - 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        z10 = false;
                        break;
                    }
                    i40++;
                }
                if (z10) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            } else {
                z9 = true;
            }
            t0 t0Var6 = t0Var2;
            l lVar5 = lVar2;
            return new q(iArr6, iArr10, f2, t0Var6.c0(i37, i36, p0.c(), new androidx.compose.foundation.lazy.staggeredgrid.m(lVar2, arrayList5, false, lVar2.f4187i, t0Var6)), f4, z9, lVar5.f4184f, z27, lVar5.f4182d, eVar2.b.b, t0Var6, i35, arrayList6, (((long) i37) << 32) | (((long) i36) & j6), i126, i28, lVar5.f4188j, lVar5.f4189k, lVar5.f4190l, lVar5.f4191m);
        }
        i35 = i30;
        i36 = i20;
        i37 = i19;
        i38 = length12;
        i39 = 0;
        while (true) {
            if (i39 >= i38) {
                z8 = false;
                break;
            }
            i41 = i23;
            if (iArr7[i39] > i41) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                z8 = true;
                break;
            }
            i39++;
            i23 = i41;
        }
        if (z8) {
            length3 = iArr9.length;
            i40 = 0;
            while (true) {
                if (i40 < length3) {
                    z10 = true;
                    break;
                }
                if (iArr9[i40] < i35 - 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    z10 = false;
                    break;
                }
                i40++;
            }
            if (z10) {
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = true;
        }
        t0 t0Var7 = t0Var2;
        l lVar6 = lVar2;
        return new q(iArr6, iArr10, f2, t0Var7.c0(i37, i36, p0.c(), new androidx.compose.foundation.lazy.staggeredgrid.m(lVar2, arrayList5, false, lVar2.f4187i, t0Var7)), f4, z9, lVar6.f4184f, z27, lVar6.f4182d, eVar2.b.b, t0Var7, i35, arrayList6, (((long) i37) << 32) | (((long) i36) & j6), i126, i28, lVar6.f4188j, lVar6.f4189k, lVar6.f4190l, lVar6.f4191m);
    }

    public static final boolean G(int[] iArr, l lVar, int[] iArr2, int i2) {
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = lVar.r;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (jVar.o(iArr[i3], i3) == -1 && iArr2[i3] != iArr2[i2]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i4 = 0; i4 < length2; i4++) {
            if (jVar.o(iArr[i4], i4) != -1 && iArr2[i4] >= iArr2[i2]) {
                return true;
            }
        }
        int iV = jVar.v(0);
        return (iV == 0 || iV == -1 || iV == -2) ? false : true;
    }

    public static final void H(int i2, int[] iArr) {
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = iArr[i3] + i2;
        }
    }

    public static final byte[] I(InputStream inputStream) throws IOException {
        inputStream.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        k(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    public static String J(Uri uri, String str, String str2) {
        str2.getClass();
        Uri.Builder builderFragment = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).fragment(uri.getFragment());
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        queryParameterNames.getClass();
        for (String str3 : queryParameterNames) {
            if (!Intrinsics.e(str3, str)) {
                String queryParameter = uri.getQueryParameter(str3);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                builderFragment.appendQueryParameter(str3, queryParameter);
            }
        }
        builderFragment.appendQueryParameter(str, str2);
        String string = builderFragment.build().toString();
        string.getClass();
        return string;
    }

    public static final StackedTabsLayout K(f fVar) {
        fVar.getClass();
        boolean z = fVar.j() || fVar.m().e() == TabType.TAB_TYPE_IMAGE_WITH_TEXT_BELOW || fVar.m().e() == TabType.TAB_TYPE_IMAGE_WITH_TEXT_BELOW_CENTERED;
        if (z && fVar.m().e() == TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_SQUARE) {
            return StackedTabsLayout.ImageAdjacentSquare;
        }
        if (fVar.p() && z) {
            List listL = fVar.l();
            if (!(listL instanceof Collection) || !listL.isEmpty()) {
                Iterator it = listL.iterator();
                while (it.hasNext()) {
                    if (!StringsKt.T(((TabEntity) it.next()).getData().getImageUrl())) {
                        return StackedTabsLayout.ImageAdjacentSquare;
                    }
                }
            }
        }
        return StackedTabsLayout.SegmentPill;
    }

    public static final String L(String str) {
        return (StringsKt.T(str) || !kotlin.text.x.x(str, "|ID|", false)) ? str : str.substring(7);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    public static final void M(AppCompatImageView appCompatImageView, String str, Integer num) {
        int iIntValue;
        appCompatImageView.getClass();
        if (str == null || StringsKt.T(str)) {
            appCompatImageView.setImageDrawable(null);
            ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.e(appCompatImageView)).m(appCompatImageView);
            return;
        }
        d dVarB = ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.e(appCompatImageView)).B(str);
        if (num == null) {
            iIntValue = in.swiggy.dls.im.componentkit.c.instamart_placeholder;
        } else {
            if (num.intValue() == 0) {
                num = null;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = in.swiggy.dls.im.componentkit.c.instamart_placeholder;
            }
        }
        dVarB.n0(iIntValue).P(appCompatImageView);
    }

    public static final void N(View view, int i2, int i3) {
        boolean z;
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        boolean z2 = true;
        if (i2 <= 0 || layoutParams.width == i2) {
            z = false;
        } else {
            layoutParams.width = i2;
            z = true;
        }
        if (i3 <= 0 || layoutParams.height == i3) {
            z2 = z;
        } else {
            layoutParams.height = i3;
        }
        if (z2) {
            view.setLayoutParams(layoutParams);
        }
    }

    public static final boolean O(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar, in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar2, BusinessLine businessLine, boolean z, in.swiggy.android.analytics.newrelic.b bVar3, boolean z2) {
        businessLine.getClass();
        if (businessLine == BusinessLine.Instamart || !z || !a0.j(CardListType.MASTHEAD, CardListType.STORIES).contains(bVar2.a().i()) || !bVar2.a().v()) {
            return false;
        }
        List listG = bVar2.a().g();
        ArrayList<ListingCardEntity> arrayList = new ArrayList();
        for (Object obj : listG) {
            ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
            if ((listingCardEntity instanceof GridEntity) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (ListingCardEntity listingCardEntity2 : arrayList) {
            arrayList2.add(listingCardEntity2 instanceof GridEntity ? ((GridEntity) listingCardEntity2).getWidgetId() : listingCardEntity2 instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d ? ((in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntity2).a().d() : "");
        }
        if (!z2) {
            return true;
        }
        Pair pair = new Pair("dropped_child_widget_ids", arrayList2.toString());
        Pair pair2 = new Pair("business_line", businessLine.name());
        RequestContextMetadata contextMetadata = bVar2.getContextMetadata();
        bVar3.a("masthead_widget", p0.i(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, String.valueOf(contextMetadata != null ? contextMetadata.getRequestId() : null)), new Pair("is_background_widget_available", Integer.valueOf(bVar2.a().f()))));
        return true;
    }

    public static void P(Object obj, String str, String str2, String str3, String str4, ChatSmartChoice chatSmartChoice) {
        str3.getClass();
        ChatNotificationReplyWorker.f60333m = str;
        ChatNotificationReplyWorker.n = str2;
        ChatNotificationReplyWorker.o = androidx.compose.ui.unit.a.g();
        ChatNotificationReplyWorker.p = str3;
        ChatNotificationReplyWorker.r = str4 == null ? "" : str4;
        ChatNotificationReplyWorker.q = chatSmartChoice;
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.CONNECTED;
        androidx.work.e eVar = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        t tVar = new t(ChatNotificationReplyWorker.class);
        tVar.f12388c.f12662j = eVar;
        OutOfQuotaPolicy outOfQuotaPolicy = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        outOfQuotaPolicy.getClass();
        androidx.work.impl.model.s sVar = tVar.f12388c;
        sVar.q = true;
        sVar.r = outOfQuotaPolicy;
        u uVar = (u) tVar.b();
        ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.REPLACE;
        existingWorkPolicy.getClass();
        if (obj instanceof p) {
            ((p) obj).b("ChatNotificationReplyWorker", existingWorkPolicy, uVar);
        } else if (obj instanceof e0) {
            ((e0) obj).c("ChatNotificationReplyWorker", existingWorkPolicy, uVar);
        }
    }

    public static final TextColor Q(String str) {
        return (str == null || StringsKt.T(str) || in.swiggy.android.dlsutils.e.h(str)) ? TextColor.SPECIAL_BUTTON_TEXT : in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(str, "button_background_primary"), TextColor.SPECIAL_BUTTON_TEXT);
    }

    public static final ArrayList R(List list, in.swiggy.android.tejas.commons.transformers.c cVar) {
        list.getClass();
        cVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RiveEventAction riveEventAction = (RiveEventAction) cVar.transform((com.swiggy.gandalf.widgets.v2.RiveEventAction) it.next());
            if (riveEventAction != null) {
                arrayList.add(riveEventAction);
            }
        }
        return arrayList;
    }

    public static final TextStyleV2 S(LabelFont labelFont, TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        if (labelFont == null) {
            return textStyleV2;
        }
        DlsFont dlsFont = DlsFont.NOT_FOUND;
        DlsFont dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont, dlsFont);
        return dlsFontZ == dlsFont ? androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null)) : com.facebook.appevents.c.I0(in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ));
    }

    public static final in.swiggy.android.widget.stacked.widget.compose.kit.c T(SeparatorStyle separatorStyle) {
        if (separatorStyle == null || separatorStyle.getHeight() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return null;
        }
        return new in.swiggy.android.widget.stacked.widget.compose.kit.c(separatorStyle.getColor(), separatorStyle.getHeight(), separatorStyle.getPadding().getLeft(), separatorStyle.getPadding().getTop(), separatorStyle.getPadding().getRight(), separatorStyle.getPadding().getBottom());
    }

    public static final List U(List list, in.swiggy.android.instamart_base.store.m mVar) {
        StoreType storeType;
        if (mVar == null) {
            return list;
        }
        List<InstamartStoresInfo> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        for (InstamartStoresInfo instamartStoresInfo : list2) {
            in.swiggy.android.instamart_base.store.l lVarA = mVar.a(String.valueOf(instamartStoresInfo.getId()));
            arrayList.add(InstamartStoresInfo.copy$default(instamartStoresInfo, null, null, null, 0, null, null, (lVarA == null || (storeType = lVarA.f54250h) == null) ? null : storeType.name(), null, null, null, null, null, null, 8127, null));
        }
        return arrayList;
    }

    public static final void a(androidx.compose.ui.q qVar, in.swiggy.android.accounts.components.data.footer.c cVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1233884531);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.e(haptic == null ? -1 : haptic.ordinal()) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            String str = cVar.f29281a;
            String str2 = cVar.b;
            String str3 = cVar.f29282c;
            Function0 function0 = cVar.f29283d;
            Integer num = cVar.f29284e;
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(n.a(n2.e(qVar, 1.0f), g.b(20.0f)), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b), 1.0f, in.swiggy.android.composer.common.f.f37664d, g.b(20.0f));
            h.t(i0Var2, i0Var2, i0Var2);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarF, 16.0f, 14.0f, 16.0f, 16.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            z2.a(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), null, false, androidx.compose.runtime.internal.g.d(1248905537, new in.swiggy.android.accounts.components.ui.footer.a(str2, str, num), i0Var2), i0Var2, 3072, 6);
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.action_text, new Object[]{str3}, i0Var2);
            in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            boolean zI = i0Var2.i(view) | ((i3 & 896) == 256) | i0Var2.g(function0);
            Object objU = i0Var2.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new defpackage.s(view, haptic, function0, 1);
                i0Var2.t0(objU);
            }
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str3, strZ, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU, 1536), null, null, null, null, null, i0Var2, 0, 62);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(qVar, cVar, haptic, i2, 22);
        }
    }

    public static final void b(y2 y2Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        y2Var.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1819613021);
        int i3 = 4;
        int i4 = (i0Var.g(y2Var) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            kotlin.jvm.internal.u.b(n2.e(androidx.compose.ui.n.b, 1.0f), null, androidx.compose.ui.graphics.i0.b(16777215), 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(768393951, new in.swiggy.android.compose.instamart.giftcard.customization.ui.g(function0, y2Var, i3), i0Var), i0Var, 1573254, 58);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.customization.ui.g(y2Var, function0, i2, 5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public static final void c(in.swiggy.dls.componentkit.orderitemcard.models.k kVar, ThemeType themeType, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        String str;
        List list = kVar.b;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-327835631);
        int i3 = 2;
        int i4 = (i2 & 6) == 0 ? (i0Var2.i(kVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.e(themeType == null ? -1 : themeType.ordinal()) ? 32 : 16;
        }
        int i5 = i4;
        boolean z = false;
        int i6 = 1;
        if (i0Var2.Z(i5 & 1, (i5 & 19) != 18)) {
            boolean zG = i0Var2.g(kVar);
            Object objU = i0Var2.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = Boolean.valueOf(list.size() == 1);
                i0Var2.t0(objU);
            }
            boolean zBooleanValue = ((Boolean) objU).booleanValue();
            int i7 = 0;
            for (Object obj : list) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.dls.componentkit.orderitemcard.models.h hVar = (in.swiggy.dls.componentkit.orderitemcard.models.h) obj;
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                coil3.network.g.k(hVar, androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i3, nVar), !zBooleanValue, androidx.compose.runtime.internal.g.d(-1288889159, new in.swiggy.android.accounts.components.ui.activeOrder.a(zBooleanValue, hVar), i0Var2), kVar.f81397m, i0Var2, 3120);
                ?? r9 = (zBooleanValue && kVar.f81394j.length() == 0 && (((str = hVar.f81377c) != null && str.length() == 0) || (hVar.b.isEmpty() && kVar.f81395k))) ? i6 : z;
                List list2 = (List) kVar.f81387c.get(i7);
                ?? r2 = (kVar.f81388d && r9 == 0) ? i6 : z;
                ?? r15 = r9;
                boolean z2 = zBooleanValue;
                int i9 = i7;
                i0 i0Var3 = i0Var2;
                int i10 = i6;
                boolean z3 = z;
                in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.b(list2, r2, r15, themeType, i0Var3, (i5 << 6) & 7168);
                if (i9 != list.size() - i10) {
                    i0Var3.j0(-1040328880);
                    com.google.android.play.core.splitinstall.l.e(androidx.compose.foundation.layout.k.l(nVar, 8.0f, 8.0f), i0Var3, 6);
                } else {
                    i0Var3.j0(-1042557377);
                }
                i0Var3.s(z3);
                i0Var2 = i0Var3;
                i6 = i10;
                zBooleanValue = z2;
                z = z3;
                i7 = i8;
                i3 = 2;
            }
            i0Var = i0Var2;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(kVar, themeType, i2, 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083 A[PHI: r7
  0x0083: PHI (r7v17 int) = (r7v0 int), (r7v5 int), (r7v6 int) binds: [B:47:0x0081, B:58:0x009a, B:57:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x010f  */
    /* JADX WARN: Code duplicated, block: B:80:0x011a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0121  */
    /* JADX WARN: Code duplicated, block: B:84:0x0124  */
    /* JADX WARN: Code duplicated, block: B:86:0x0146  */
    /* JADX WARN: Code duplicated, block: B:89:0x0156  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final void d(final String str, androidx.compose.ui.q qVar, final float f2, final float f3, androidx.compose.ui.layout.p pVar, String str2, BusinessLine businessLine, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.q qVar2;
        int i5;
        int i6;
        String str3;
        int i7;
        int i8;
        int i9;
        int iOrdinal;
        int i10;
        boolean z;
        i0 i0Var;
        final androidx.compose.ui.layout.p pVar2;
        final BusinessLine businessLine2;
        final String str4;
        final androidx.compose.ui.q qVar3;
        y1 y1VarW;
        androidx.compose.ui.q qVar4;
        String str5;
        BusinessLine businessLine3;
        int iIntValue;
        Integer num;
        int iIntValue2;
        Integer num2;
        String str6;
        int i11;
        int i12;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1082168873);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i13 = i3 & 2;
        if (i13 == 0) {
            if ((i2 & 48) == 0) {
                qVar2 = qVar;
                i4 |= i0Var2.g(qVar2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (i0Var2.d(f2)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
                i4 |= i12;
            }
            if ((i2 & 3072) == 0) {
                if (i0Var2.d(f3)) {
                    i11 = Barcode.FORMAT_PDF417;
                } else {
                    i11 = 1024;
                }
                i4 |= i11;
            }
            i5 = i4 | 24576;
            i6 = i3 & 32;
            if (i6 != 0) {
                if ((196608 & i2) == 0) {
                    str3 = str2;
                    if (i0Var2.g(str3)) {
                        i7 = 131072;
                    } else {
                        i7 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i7;
                }
                i8 = i3 & 64;
                i9 = 1572864;
                if (i8 == 0) {
                    i5 |= i9;
                } else if ((1572864 & i2) == 0) {
                    if (businessLine == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = businessLine.ordinal();
                    }
                    if (i0Var2.e(iOrdinal)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
                i10 = i5;
                if ((599187 & i10) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var2.Z(i10 & 1, z)) {
                    if (i13 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i6 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if (i8 != 0) {
                        businessLine3 = BusinessLine.Food;
                    } else {
                        businessLine3 = businessLine;
                    }
                    Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                    androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                    androidx.compose.ui.q qVar5 = qVar4;
                    int iS = dVar.S(f2);
                    int iS2 = dVar.S(f3);
                    String strJ = in.swiggy.android.commons.utils.imageutil.g.j(context, str, iS, iS2, false, false, false, businessLine3, false, false, 1728);
                    BusinessLine businessLine4 = businessLine3;
                    androidx.compose.ui.q qVarG = n2.g(n2.s(qVar5, f2), f3);
                    iIntValue = in.swiggy.android.commonsui.ui.h.green_placeholder;
                    num = com.bumptech.glide.d.f14991h;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    int i14 = iIntValue;
                    iIntValue2 = in.swiggy.android.commonsui.ui.h.green_placeholder;
                    num2 = com.bumptech.glide.d.f14991h;
                    if (num2 != null) {
                        iIntValue2 = num2.intValue();
                    }
                    int i15 = iIntValue2;
                    if (str == null) {
                        str6 = "";
                    } else {
                        str6 = str;
                    }
                    androidx.compose.ui.layout.n nVar = androidx.compose.ui.layout.o.f7679a;
                    i0Var = i0Var2;
                    str4 = str5;
                    in.swiggy.android.composer.common.g.f(strJ, iS, iS2, nVar, i15, i14, str4, qVarG, in.swiggy.android.commons.utils.imageutil.g.f(str6, false, null, 56), i0Var, ((i10 >> 3) & 7168) | (3670016 & (i10 << 3)));
                    pVar2 = nVar;
                    qVar3 = qVar5;
                    businessLine2 = businessLine4;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    pVar2 = pVar;
                    businessLine2 = businessLine;
                    str4 = str3;
                    qVar3 = qVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.utils.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            in.swiggy.android.widget.list.unserviceable.restaurant.di.b.d(str, qVar3, f2, f3, pVar2, str4, businessLine2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 = 221184 | i4;
            str3 = str2;
            i8 = i3 & 64;
            i9 = 1572864;
            if (i8 == 0) {
                i5 |= i9;
            } else if ((1572864 & i2) == 0) {
                if (businessLine == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = businessLine.ordinal();
                }
                if (i0Var2.e(iOrdinal)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
            i10 = i5;
            if ((599187 & i10) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var2.Z(i10 & 1, z)) {
                if (i13 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i6 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i8 != 0) {
                    businessLine3 = BusinessLine.Food;
                } else {
                    businessLine3 = businessLine;
                }
                Context context2 = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                androidx.compose.ui.q qVar6 = qVar4;
                int iS3 = dVar2.S(f2);
                int iS4 = dVar2.S(f3);
                String strJ2 = in.swiggy.android.commons.utils.imageutil.g.j(context2, str, iS3, iS4, false, false, false, businessLine3, false, false, 1728);
                BusinessLine businessLine5 = businessLine3;
                androidx.compose.ui.q qVarG2 = n2.g(n2.s(qVar6, f2), f3);
                iIntValue = in.swiggy.android.commonsui.ui.h.green_placeholder;
                num = com.bumptech.glide.d.f14991h;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                int i16 = iIntValue;
                iIntValue2 = in.swiggy.android.commonsui.ui.h.green_placeholder;
                num2 = com.bumptech.glide.d.f14991h;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                int i17 = iIntValue2;
                if (str == null) {
                    str6 = "";
                } else {
                    str6 = str;
                }
                androidx.compose.ui.layout.n nVar2 = androidx.compose.ui.layout.o.f7679a;
                i0Var = i0Var2;
                str4 = str5;
                in.swiggy.android.composer.common.g.f(strJ2, iS3, iS4, nVar2, i17, i16, str4, qVarG2, in.swiggy.android.commons.utils.imageutil.g.f(str6, false, null, 56), i0Var, ((i10 >> 3) & 7168) | (3670016 & (i10 << 3)));
                pVar2 = nVar2;
                qVar3 = qVar6;
                businessLine2 = businessLine5;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                pVar2 = pVar;
                businessLine2 = businessLine;
                str4 = str3;
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.utils.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        in.swiggy.android.widget.list.unserviceable.restaurant.di.b.d(str, qVar3, f2, f3, pVar2, str4, businessLine2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 48;
        qVar2 = qVar;
        if ((i2 & 384) == 0) {
            if (i0Var2.d(f2)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i4 |= i12;
        }
        if ((i2 & 3072) == 0) {
            if (i0Var2.d(f3)) {
                i11 = Barcode.FORMAT_PDF417;
            } else {
                i11 = 1024;
            }
            i4 |= i11;
        }
        i5 = i4 | 24576;
        i6 = i3 & 32;
        if (i6 != 0) {
            if ((196608 & i2) == 0) {
                str3 = str2;
                if (i0Var2.g(str3)) {
                    i7 = 131072;
                } else {
                    i7 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i7;
            }
            i8 = i3 & 64;
            i9 = 1572864;
            if (i8 == 0) {
                i5 |= i9;
            } else if ((1572864 & i2) == 0) {
                if (businessLine == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = businessLine.ordinal();
                }
                if (i0Var2.e(iOrdinal)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
            i10 = i5;
            if ((599187 & i10) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var2.Z(i10 & 1, z)) {
                if (i13 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i6 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i8 != 0) {
                    businessLine3 = BusinessLine.Food;
                } else {
                    businessLine3 = businessLine;
                }
                Context context3 = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                androidx.compose.ui.q qVar7 = qVar4;
                int iS5 = dVar3.S(f2);
                int iS6 = dVar3.S(f3);
                String strJ3 = in.swiggy.android.commons.utils.imageutil.g.j(context3, str, iS5, iS6, false, false, false, businessLine3, false, false, 1728);
                BusinessLine businessLine6 = businessLine3;
                androidx.compose.ui.q qVarG3 = n2.g(n2.s(qVar7, f2), f3);
                iIntValue = in.swiggy.android.commonsui.ui.h.green_placeholder;
                num = com.bumptech.glide.d.f14991h;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                int i18 = iIntValue;
                iIntValue2 = in.swiggy.android.commonsui.ui.h.green_placeholder;
                num2 = com.bumptech.glide.d.f14991h;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                int i19 = iIntValue2;
                if (str == null) {
                    str6 = "";
                } else {
                    str6 = str;
                }
                androidx.compose.ui.layout.n nVar3 = androidx.compose.ui.layout.o.f7679a;
                i0Var = i0Var2;
                str4 = str5;
                in.swiggy.android.composer.common.g.f(strJ3, iS5, iS6, nVar3, i19, i18, str4, qVarG3, in.swiggy.android.commons.utils.imageutil.g.f(str6, false, null, 56), i0Var, ((i10 >> 3) & 7168) | (3670016 & (i10 << 3)));
                pVar2 = nVar3;
                qVar3 = qVar7;
                businessLine2 = businessLine6;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                pVar2 = pVar;
                businessLine2 = businessLine;
                str4 = str3;
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.utils.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        in.swiggy.android.widget.list.unserviceable.restaurant.di.b.d(str, qVar3, f2, f3, pVar2, str4, businessLine2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 = 221184 | i4;
        str3 = str2;
        i8 = i3 & 64;
        i9 = 1572864;
        if (i8 == 0) {
            i5 |= i9;
        } else if ((1572864 & i2) == 0) {
            if (businessLine == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = businessLine.ordinal();
            }
            if (i0Var2.e(iOrdinal)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i5 |= i9;
        }
        i10 = i5;
        if ((599187 & i10) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var2.Z(i10 & 1, z)) {
            if (i13 != 0) {
                qVar4 = androidx.compose.ui.n.b;
            } else {
                qVar4 = qVar2;
            }
            if (i6 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (i8 != 0) {
                businessLine3 = BusinessLine.Food;
            } else {
                businessLine3 = businessLine;
            }
            Context context4 = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.unit.d dVar4 = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            androidx.compose.ui.q qVar8 = qVar4;
            int iS7 = dVar4.S(f2);
            int iS8 = dVar4.S(f3);
            String strJ4 = in.swiggy.android.commons.utils.imageutil.g.j(context4, str, iS7, iS8, false, false, false, businessLine3, false, false, 1728);
            BusinessLine businessLine7 = businessLine3;
            androidx.compose.ui.q qVarG4 = n2.g(n2.s(qVar8, f2), f3);
            iIntValue = in.swiggy.android.commonsui.ui.h.green_placeholder;
            num = com.bumptech.glide.d.f14991h;
            if (num != null) {
                iIntValue = num.intValue();
            }
            int i110 = iIntValue;
            iIntValue2 = in.swiggy.android.commonsui.ui.h.green_placeholder;
            num2 = com.bumptech.glide.d.f14991h;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            int i111 = iIntValue2;
            if (str == null) {
                str6 = "";
            } else {
                str6 = str;
            }
            androidx.compose.ui.layout.n nVar4 = androidx.compose.ui.layout.o.f7679a;
            i0Var = i0Var2;
            str4 = str5;
            in.swiggy.android.composer.common.g.f(strJ4, iS7, iS8, nVar4, i111, i110, str4, qVarG4, in.swiggy.android.commons.utils.imageutil.g.f(str6, false, null, 56), i0Var, ((i10 >> 3) & 7168) | (3670016 & (i10 << 3)));
            pVar2 = nVar4;
            qVar3 = qVar8;
            businessLine2 = businessLine7;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            pVar2 = pVar;
            businessLine2 = businessLine;
            str4 = str3;
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.utils.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    in.swiggy.android.widget.list.unserviceable.restaurant.di.b.d(str, qVar3, f2, f3, pVar2, str4, businessLine2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void e(in.swiggy.android.composer.dls.superbutton.a aVar, androidx.compose.runtime.m mVar, int i2) {
        aVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(573837168);
        int i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            com.facebook.appevents.internal.e.e(aVar.f37789k, androidx.compose.runtime.internal.g.d(-750039461, new j0(5, new y(aVar.f37783e, aVar.f37784f, aVar.f37785g, aVar.f37786h, aVar.f37782d, aVar.f37788j, aVar.f37787i, aVar.f37780a, aVar.b, (in.swiggy.android.dls.compose.superbutton.i) null, aVar.f37790l, 1536), aVar), i0Var), i0Var, 48);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.dls.superbutton.b(aVar, i2);
        }
    }

    public static final m1 f(m1 m1Var, k1 k1Var) {
        if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.i) {
            return com.swiggy.android.dw.schema.model.v2.i.d((com.swiggy.android.dw.schema.model.v2.i) m1Var, null, k1Var, null, 5);
        }
        if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.o) {
            return com.swiggy.android.dw.schema.model.v2.o.c((com.swiggy.android.dw.schema.model.v2.o) m1Var, null, k1Var, null, null, 13);
        }
        if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.r) {
            return com.swiggy.android.dw.schema.model.v2.r.c((com.swiggy.android.dw.schema.model.v2.r) m1Var, null, k1Var, null, 0, null, null, 61);
        }
        if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.b0) {
            return com.swiggy.android.dw.schema.model.v2.b0.c((com.swiggy.android.dw.schema.model.v2.b0) m1Var, null, k1Var, null, 0, null, 29);
        }
        if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.e0) {
            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var, null, k1Var, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 509);
        }
        if (m1Var instanceof h0) {
            return h0.c((h0) m1Var, null, k1Var, null, null, 0, 29);
        }
        if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.k0) {
            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var, null, k1Var, null, 5);
        }
        if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.t0) {
            return com.swiggy.android.dw.schema.model.v2.t0.d((com.swiggy.android.dw.schema.model.v2.t0) m1Var, null, k1Var, null, 0, 0, 29);
        }
        if (m1Var instanceof w0) {
            return w0.c((w0) m1Var, null, k1Var, null, null, 29);
        }
        if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.a1) {
            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var, null, k1Var, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32765);
        }
        if (m1Var instanceof g1) {
            return g1.c((g1) m1Var, null, k1Var, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16381);
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public static String g(String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        Uri.Builder builderAppendQueryParameter = Uri.parse("https://swiggy.com/dineout/qr/bill-summary/").buildUpon().appendQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str).appendQueryParameter("table_id", str2).appendQueryParameter("parent_order_id", str3);
        if (z) {
            builderAppendQueryParameter.appendQueryParameter("userJourney", "LIVE_NOTIFICATION").appendQueryParameter("type", "DO_DIGITAL_MENU_BILL_SUMMARY").appendQueryParameter("parentOrderId", str3);
        }
        return defpackage.w.k("swiggy://webviewV2?webview_url=", Uri.encode(builderAppendQueryParameter.build().toString()));
    }

    public static String h(String str, String str2, String str3, boolean z, String str4) {
        Uri uri;
        String queryParameter;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        Uri uri2 = Uri.parse(str);
        uri2.getClass();
        boolean z2 = true;
        if (kotlin.text.x.q(uri2.getScheme(), "swiggydiners", true) && kotlin.text.x.q(uri2.getHost(), "pay", true)) {
            String queryParameter2 = uri2.getQueryParameter("parentOrderId");
            String queryParameter3 = uri2.getQueryParameter("is_v2_config");
            boolean z3 = !StringsKt.T(str4) && (queryParameter2 == null || StringsKt.T(queryParameter2));
            if (!z || (queryParameter3 != null && !StringsKt.T(queryParameter3))) {
                z2 = false;
            }
            if (z3 || z2) {
                if (!z3) {
                    str4 = queryParameter2 == null ? "" : queryParameter2;
                }
                Uri.Builder builderEncodedPath = new Uri.Builder().scheme(uri2.getScheme()).encodedAuthority(uri2.getEncodedAuthority()).encodedPath(uri2.getEncodedPath());
                Set<String> queryParameterNames = uri2.getQueryParameterNames();
                queryParameterNames.getClass();
                for (String str5 : queryParameterNames) {
                    if (!Intrinsics.e(str5, "parentOrderId") && !Intrinsics.e(str5, "is_v2_config")) {
                        String queryParameter4 = uri2.getQueryParameter(str5);
                        if (queryParameter4 == null) {
                            queryParameter4 = "";
                        }
                        builderEncodedPath.appendQueryParameter(str5, queryParameter4);
                    }
                }
                if (!StringsKt.T(str4)) {
                    builderEncodedPath.appendQueryParameter("parentOrderId", str4);
                }
                if (z2) {
                    builderEncodedPath.appendQueryParameter("is_v2_config", "true");
                }
                String string = builderEncodedPath.build().toString();
                string.getClass();
                return string;
            }
        } else {
            String queryParameter5 = uri2.getQueryParameter("cta_link");
            if (queryParameter5 != null && (queryParameter = (uri = Uri.parse(queryParameter5)).getQueryParameter("webview_url")) != null) {
                String string2 = Uri.parse(queryParameter).buildUpon().appendQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str2).appendQueryParameter("table_id", str3).appendQueryParameter("parent_order_id", str4).appendQueryParameter("is_v2_config", "true").build().toString();
                string2.getClass();
                String string3 = Uri.parse(J(uri2, "cta_link", J(uri, "webview_url", string2))).buildUpon().appendQueryParameter("dynamicInfoV2", androidx.camera.camera2.internal.l.v(defpackage.w.w("restaurant_id::", str2, "|table_id::", str3, "|parent_order_id::"), str4, "|is_v2_config::true")).build().toString();
                string3.getClass();
                return string3;
            }
        }
        return str;
    }

    public static boolean i(int i2, int[] iArr) {
        for (int i3 : iArr) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(Object[] objArr, Feature feature) {
        int length = objArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (j.t(objArr[i2], feature)) {
                if (i2 >= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void k(InputStream inputStream, OutputStream outputStream) throws IOException {
        inputStream.getClass();
        outputStream.getClass();
        byte[] bArr = new byte[8192];
        int i2 = inputStream.read(bArr);
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            i2 = inputStream.read(bArr);
        }
    }

    public static org.bouncycastle.asn1.x509.d l(AsymmetricKeyParameter asymmetricKeyParameter) throws IOException {
        if (asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.qtesla.b) {
            org.bouncycastle.pqc.crypto.qtesla.b bVar = (org.bouncycastle.pqc.crypto.qtesla.b) asymmetricKeyParameter;
            return new org.bouncycastle.asn1.x509.d(org.bouncycastle.pqc.crypto.util.c.b(bVar.f89897a), in.swiggy.android.widget.multisizemxn.item.n.g(bVar.b));
        }
        if (asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.sphincs.b) {
            org.bouncycastle.pqc.crypto.sphincs.b bVar2 = (org.bouncycastle.pqc.crypto.sphincs.b) asymmetricKeyParameter;
            return new org.bouncycastle.asn1.x509.d(new org.bouncycastle.asn1.x509.a(org.bouncycastle.pqc.asn1.e.f89809d, new org.bouncycastle.pqc.asn1.h(org.bouncycastle.pqc.crypto.util.c.c(bVar2.f89878a))), in.swiggy.android.widget.multisizemxn.item.n.g(bVar2.b));
        }
        if (asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.newhope.b) {
            return new org.bouncycastle.asn1.x509.d(new org.bouncycastle.asn1.x509.a(org.bouncycastle.pqc.asn1.e.f89810e), in.swiggy.android.widget.multisizemxn.item.n.g(((org.bouncycastle.pqc.crypto.newhope.b) asymmetricKeyParameter).f89895a));
        }
        if (asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.lms.i) {
            org.bouncycastle.pqc.crypto.lms.i iVar = (org.bouncycastle.pqc.crypto.lms.i) asymmetricKeyParameter;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(1);
            try {
                byteArrayOutputStream.write(iVar.getEncoded());
                return new org.bouncycastle.asn1.x509.d(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.pkcs.b.p), new org.bouncycastle.asn1.p0(byteArrayOutputStream.toByteArray()));
            } catch (Exception e2) {
                retrofit2.b.c(e2.getMessage(), e2);
                return null;
            }
        }
        if (asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.lms.c) {
            org.bouncycastle.pqc.crypto.lms.c cVar = (org.bouncycastle.pqc.crypto.lms.c) asymmetricKeyParameter;
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            int i2 = cVar.f89854a;
            byteArrayOutputStream2.write((byte) (i2 >>> 24));
            byteArrayOutputStream2.write((byte) (i2 >>> 16));
            byteArrayOutputStream2.write((byte) (i2 >>> 8));
            byteArrayOutputStream2.write((byte) i2);
            try {
                byteArrayOutputStream2.write(cVar.b.getEncoded());
                return new org.bouncycastle.asn1.x509.d(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.pkcs.b.p), new org.bouncycastle.asn1.p0(byteArrayOutputStream2.toByteArray()));
            } catch (Exception e3) {
                retrofit2.b.c(e3.getMessage(), e3);
                return null;
            }
        }
        if (asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.xmss.s) {
            org.bouncycastle.pqc.crypto.xmss.s sVar = (org.bouncycastle.pqc.crypto.xmss.s) asymmetricKeyParameter;
            byte[] bArrQ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(sVar.f89991j);
            byte[] bArrQ2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(sVar.f89990i);
            byte[] encoded = sVar.getEncoded();
            return encoded.length > bArrQ.length + bArrQ2.length ? new org.bouncycastle.asn1.x509.d(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.isara.a.f89317a), new org.bouncycastle.asn1.p0(encoded)) : new org.bouncycastle.asn1.x509.d(new org.bouncycastle.asn1.x509.a(org.bouncycastle.pqc.asn1.e.f89811f, new org.bouncycastle.pqc.asn1.i(sVar.b.b, org.bouncycastle.pqc.crypto.util.c.e(sVar.f89956a))), new org.bouncycastle.pqc.asn1.n(bArrQ, bArrQ2));
        }
        if (!(asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.xmss.p)) {
            kotlinx.io.a.B("key parameters not recognized");
            return null;
        }
        org.bouncycastle.pqc.crypto.xmss.p pVar = (org.bouncycastle.pqc.crypto.xmss.p) asymmetricKeyParameter;
        byte[] bArr = pVar.f89975i;
        byte[] bArr2 = pVar.f89976j;
        byte[] bArrQ3 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(bArr2);
        byte[] bArrQ4 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(bArr);
        byte[] bArrA = pVar.a();
        if (bArrA.length > bArrQ3.length + bArrQ4.length) {
            return new org.bouncycastle.asn1.x509.d(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.isara.a.b), new org.bouncycastle.asn1.p0(bArrA));
        }
        org.bouncycastle.asn1.k kVar = org.bouncycastle.pqc.asn1.e.f89812g;
        org.bouncycastle.pqc.crypto.xmss.m mVar = pVar.b;
        return new org.bouncycastle.asn1.x509.d(new org.bouncycastle.asn1.x509.a(kVar, new org.bouncycastle.pqc.asn1.j(mVar.f89959c, mVar.f89960d, org.bouncycastle.pqc.crypto.util.c.e(pVar.f89878a))), new org.bouncycastle.pqc.asn1.l(in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(bArr2), in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(bArr)));
    }

    public static final in.swiggy.android.instamart_base.store.m m(in.swiggy.android.instamart_base.store.m mVar, in.swiggy.android.instamart_base.store.m mVar2) {
        Iterable iterable;
        Collection collection;
        if (mVar == null || (iterable = mVar.f54253c) == null) {
            iterable = EmptyList.f87280a;
        }
        if (mVar2 == null || (collection = mVar2.f54253c) == null) {
            collection = EmptyList.f87280a;
        }
        return new in.swiggy.android.instamart_base.store.m(CollectionsKt.j0(iterable, collection));
    }

    public static final boolean n(int i2, int i3) {
        return i2 == i3;
    }

    public static b o(int i2, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i2 = 2;
        }
        if (i2 == 0) {
            return new androidx.constraintlayout.core.motion.utils.i(dArr, dArr2);
        }
        if (i2 == 2) {
            double d2 = dArr[0];
            double[] dArr3 = dArr2[0];
            androidx.constraintlayout.core.motion.utils.c cVar = new androidx.constraintlayout.core.motion.utils.c();
            cVar.f9020c = d2;
            cVar.f9021d = dArr3;
            return cVar;
        }
        androidx.constraintlayout.core.motion.utils.h hVar = new androidx.constraintlayout.core.motion.utils.h();
        int length = dArr2[0].length;
        hVar.f9043e = new double[length];
        hVar.f9041c = dArr;
        hVar.f9042d = dArr2;
        if (length > 2) {
            double d3 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            int i3 = 0;
            while (true) {
                double d4 = d3;
                if (i3 >= dArr.length) {
                    break;
                }
                double d5 = dArr2[i3][0];
                if (i3 > 0) {
                    Math.hypot(d5 - d3, d5 - d4);
                }
                i3++;
                d3 = d5;
            }
        }
        return hVar;
    }

    public static final in.swiggy.android.searchpagecommons.searchbar.f p(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        try {
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            String value = iFeatureFlags.getValue("equitable_search_config");
            if (value == null) {
                value = "\n{\"selectedCategoryText\":\"Search in\",\"unselectedCategoryText\":\"Select a category to search\",\"foodBlConfig\":{\"hintText\":\"Search for restaurants & dishes\",\"tabId\":\"FOOD\",\"title\":\"Food\",\"subtitle\":\"delivery\",\"showFullTextOnCollapsed\":true},\"instamartBlConfig\":{\"hintText\":\"Search for 'Milk'\",\"tabId\":\"INSTAMART\",\"title\":\"Instamart\",\"subtitle\":\"groceries & more\",\"showFullTextOnCollapsed\":false},\"dineoutBlConfig\":{\"hintText\":\"Search for 'Restaurants'\",\"tabId\":\"DINEOUT\",\"title\":\"Dineout\",\"subtitle\":\"restaurants\",\"showFullTextOnCollapsed\":false},\"maxShimmerFrequency\":3,\"isEquitableSearchEnabled\":true}\n";
            }
            aVar.getClass();
            return (in.swiggy.android.searchpagecommons.searchbar.f) aVar.b(value, in.swiggy.android.searchpagecommons.searchbar.f.Companion.serializer());
        } catch (Exception unused) {
            return new in.swiggy.android.searchpagecommons.searchbar.f(new in.swiggy.android.searchpagecommons.searchbar.c("Search for restaurants & dishes", "FOOD", "Food", true, "delivery"), new in.swiggy.android.searchpagecommons.searchbar.c("Search for 'Milk'", OrderInfo.JOB_TYPE_INSTAMART, "Instamart", false, "groceries & more"), new in.swiggy.android.searchpagecommons.searchbar.c("Search for 'Restaurants'", VoucherItemKt.DINEOUT, "Dineout", false, "restaurants"));
        }
    }

    public static final ThemeType u(AppType appType) {
        appType.getClass();
        int i2 = in.swiggy.android.commonsui.utils.z.f32694a[appType.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? ThemeType.DEFAULT : ThemeType.TOING;
        }
        return ThemeType.INSTAMART_LIGHT;
    }

    public static final int w(int[] iArr) {
        int length = iArr.length;
        int i2 = -1;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i3 < i5) {
                i2 = i4;
                i3 = i5;
            }
        }
        return i2;
    }

    public static int x(int[] iArr) {
        int length = iArr.length;
        int i2 = -1;
        int i3 = Integer.MAX_VALUE;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (-2147483647 <= i5 && i5 < i3) {
                i2 = i4;
                i3 = i5;
            }
        }
        return i2;
    }

    public static final LottieAnimationView y(ViewStub viewStub, ConstraintLayout constraintLayout, Function1 function1) {
        if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
            if (viewStub.getParent() == null) {
                return (LottieAnimationView) constraintLayout.findViewById(in.swiggy.android.widget_instamart_item.e.switch_item_lottie);
            }
            try {
                View viewInflate = viewStub.inflate();
                LottieAnimationView lottieAnimationView = viewInflate instanceof LottieAnimationView ? (LottieAnimationView) viewInflate : null;
                if (lottieAnimationView != null) {
                    function1.invoke(lottieAnimationView);
                    return lottieAnimationView;
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("SwitchItemAnimationController", e2);
                return null;
            }
        }
        return null;
    }

    public static final String z(in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar) {
        Object next;
        String id;
        Tab data;
        String strG;
        Tab data2;
        Object next2;
        Object next3;
        Tab data3;
        Object obj = null;
        if (eVar.a().p()) {
            Iterator it = eVar.a().l().iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!((TabEntity) next2).getData().isSelected());
            TabEntity tabEntity = (TabEntity) next2;
            String id2 = (tabEntity == null || (data3 = tabEntity.getData()) == null) ? null : data3.getId();
            if (id2 != null) {
                List<in.swiggy.android.tejas.feature.home.model.stackedwidget.g> listK = eVar.a().k();
                if (!(listK instanceof Collection) || !listK.isEmpty()) {
                    for (in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar : listK) {
                        if (Intrinsics.e(gVar.g(), id2) && gVar.c().getItemsCount() > 0) {
                            if (StringsKt.T(id2)) {
                                break;
                            }
                            return id2;
                        }
                    }
                }
            }
            Iterator it2 = eVar.a().k().iterator();
            do {
                if (!it2.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it2.next();
            } while (((in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next3).c().getItemsCount() <= 0);
            in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar2 = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next3;
            String strG2 = gVar2 != null ? gVar2.g() : null;
            if (strG2 != null && !StringsKt.T(strG2)) {
                return strG2;
            }
            if (id2 != null && !StringsKt.T(id2)) {
                List listK2 = eVar.a().k();
                if (!(listK2 instanceof Collection) || !listK2.isEmpty()) {
                    Iterator it3 = listK2.iterator();
                    while (it3.hasNext()) {
                        if (Intrinsics.e(((in.swiggy.android.tejas.feature.home.model.stackedwidget.g) it3.next()).g(), id2)) {
                            return id2;
                        }
                    }
                }
            }
        }
        Iterator it4 = eVar.a().l().iterator();
        do {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
        } while (!((TabEntity) next).getData().isSelected());
        TabEntity tabEntity2 = (TabEntity) next;
        if (tabEntity2 == null || (data2 = tabEntity2.getData()) == null || (id = data2.getId()) == null) {
            TabEntity tabEntity3 = (TabEntity) CollectionsKt.firstOrNull(eVar.a().l());
            id = (tabEntity3 == null || (data = tabEntity3.getData()) == null) ? null : data.getId();
        }
        if (id != null && !StringsKt.T(id)) {
            List listK3 = eVar.a().k();
            if (!(listK3 instanceof Collection) || !listK3.isEmpty()) {
                Iterator it5 = listK3.iterator();
                while (it5.hasNext()) {
                    if (Intrinsics.e(((in.swiggy.android.tejas.feature.home.model.stackedwidget.g) it5.next()).g(), id)) {
                        return id;
                    }
                }
            }
        }
        for (Object obj2 : eVar.a().k()) {
            if (((in.swiggy.android.tejas.feature.home.model.stackedwidget.g) obj2).c().getItemsCount() > 0) {
                obj = obj2;
                break;
            }
        }
        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar3 = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) obj;
        if (gVar3 != null && (strG = gVar3.g()) != null) {
            return strG;
        }
        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar4 = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) CollectionsKt.firstOrNull(eVar.a().k());
        return gVar4 != null ? gVar4.g() : "";
    }

    public abstract double q(double d2);

    public abstract void r(double d2, double[] dArr);

    public abstract void s(double d2, float[] fArr);

    public abstract void t(double d2, double[] dArr);

    public abstract double[] v();
}
