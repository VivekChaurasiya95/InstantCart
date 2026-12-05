package in.swiggy.dls.dodigitalmenu.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import in.swiggy.android.commonsui.bindingadapters.g0;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.android.dodigitalmenu.viewmodel.p0;
import in.swiggy.android.dodigitalmenu.viewmodel.w;
import in.swiggy.android.dodigitalmenu.viewmodel.z0;
import in.swiggy.android.mxn.grid.viewmodels.a0;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.TitleFontItem;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.do_component_kit.digitalMenuMasthead.ui.DoMenuMastheadView;
import in.swiggy.dls.do_component_kit.offerwidget.v3.DigitalMenuOfferPanelV3;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.SideNavigationMenuBarWidget;
import in.swiggy.dls.do_component_kit.toptoolbarwidget.ui.DmTablePinWidget;
import in.swiggy.dls.do_component_kit.toptoolbarwidget.ui.DmTopToolBarWidget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends z {
    public static final androidx.work.impl.model.z P;
    public static final SparseIntArray Q;
    public final DotIndicator A;
    public final p B;
    public final View C;
    public final SideNavigationMenuBarWidget D;
    public final LinearLayout E;
    public final SwiggyCommonRecyclerView F;
    public final DmTablePinWidget G;
    public final DmTablePinWidget H;
    public final DmTopToolBarWidget I;
    public final DmTopToolBarWidget J;
    public final ConstraintLayout K;
    public final ViewPager2 L;
    public e0 M;
    public final DlsTextView N;
    public long O;
    public final AppBarLayout w;
    public final DigitalMenuOfferPanelV3 x;
    public final DoMenuMastheadView y;
    public final d z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(20);
        P = zVar;
        zVar.Q(5, new String[]{"digital_menu_filter_container", "layout_dm_menu_shimmer"}, new int[]{15, 16}, new int[]{in.swiggy.dls.dodigitalmenu.d.digital_menu_filter_container, in.swiggy.dls.dodigitalmenu.d.layout_dm_menu_shimmer});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.dm_appbar_widgets_container, 17);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.side_menu_spacer, 18);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.top_toolbar_viewpager_container, 19);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(androidx.databinding.g gVar, View view) {
        super(18, view, gVar);
        Object[] objArrX = z.x(gVar, view, 20, P, Q);
        AppBarLayout appBarLayout = (AppBarLayout) objArrX[1];
        DigitalMenuOfferPanelV3 digitalMenuOfferPanelV3 = (DigitalMenuOfferPanelV3) objArrX[4];
        DoMenuMastheadView doMenuMastheadView = (DoMenuMastheadView) objArrX[10];
        d dVar = (d) objArrX[15];
        DotIndicator dotIndicator = (DotIndicator) objArrX[13];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[5];
        p pVar = (p) objArrX[16];
        View view2 = (View) objArrX[18];
        SideNavigationMenuBarWidget sideNavigationMenuBarWidget = (SideNavigationMenuBarWidget) objArrX[14];
        LinearLayout linearLayout = (LinearLayout) objArrX[7];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[6];
        DmTablePinWidget dmTablePinWidget = (DmTablePinWidget) objArrX[2];
        DmTablePinWidget dmTablePinWidget2 = (DmTablePinWidget) objArrX[11];
        DmTopToolBarWidget dmTopToolBarWidget = (DmTopToolBarWidget) objArrX[3];
        DmTopToolBarWidget dmTopToolBarWidget2 = (DmTopToolBarWidget) objArrX[12];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[19];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[9];
        this.w = appBarLayout;
        this.x = digitalMenuOfferPanelV3;
        this.y = doMenuMastheadView;
        this.z = dVar;
        this.A = dotIndicator;
        this.B = pVar;
        this.C = view2;
        this.D = sideNavigationMenuBarWidget;
        this.E = linearLayout;
        this.F = swiggyCommonRecyclerView;
        this.G = dmTablePinWidget;
        this.H = dmTablePinWidget2;
        this.I = dmTopToolBarWidget;
        this.J = dmTopToolBarWidget2;
        this.K = constraintLayout2;
        this.L = viewPager2;
        this.O = -1L;
        appBarLayout.setTag(null);
        digitalMenuOfferPanelV3.setTag(null);
        doMenuMastheadView.setTag(null);
        if (dVar != null) {
            dVar.f10148k = this;
        }
        dotIndicator.setTag(null);
        ((CoordinatorLayout) objArrX[0]).setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[8];
        this.N = dlsTextView;
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        if (pVar != null) {
            pVar.f10148k = this;
        }
        sideNavigationMenuBarWidget.setTag(null);
        linearLayout.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        dmTablePinWidget.setTag(null);
        dmTablePinWidget2.setTag(null);
        dmTopToolBarWidget.setTag(null);
        dmTopToolBarWidget2.setTag(null);
        viewPager2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 131072;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((e0) obj);
        return true;
    }

    public final void Z(e0 e0Var) {
        this.M = e0Var;
        synchronized (this) {
            this.O |= 262144;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:130:0x0203  */
    /* JADX WARN: Code duplicated, block: B:133:0x020a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x020c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0211  */
    /* JADX WARN: Code duplicated, block: B:139:0x0219  */
    /* JADX WARN: Code duplicated, block: B:140:0x0220  */
    /* JADX WARN: Code duplicated, block: B:144:0x0229 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x022b  */
    /* JADX WARN: Code duplicated, block: B:147:0x0230  */
    /* JADX WARN: Code duplicated, block: B:150:0x0237  */
    /* JADX WARN: Code duplicated, block: B:151:0x023e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0246  */
    /* JADX WARN: Code duplicated, block: B:155:0x0248  */
    /* JADX WARN: Code duplicated, block: B:158:0x024f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x0251  */
    /* JADX WARN: Code duplicated, block: B:161:0x0257  */
    /* JADX WARN: Code duplicated, block: B:164:0x0261 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x0263  */
    /* JADX WARN: Code duplicated, block: B:166:0x026b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0273 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0275  */
    /* JADX WARN: Code duplicated, block: B:171:0x0277  */
    /* JADX WARN: Code duplicated, block: B:173:0x0283  */
    /* JADX WARN: Code duplicated, block: B:175:0x028d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0293  */
    /* JADX WARN: Code duplicated, block: B:180:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:182:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:184:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:187:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:189:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:192:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:194:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:195:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:198:0x02d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:199:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:201:0x02db  */
    /* JADX WARN: Code duplicated, block: B:204:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:208:0x02f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x030f  */
    /* JADX WARN: Code duplicated, block: B:212:0x031a  */
    /* JADX WARN: Code duplicated, block: B:213:0x031d  */
    /* JADX WARN: Code duplicated, block: B:215:0x0321 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x0323  */
    /* JADX WARN: Code duplicated, block: B:217:0x0326  */
    /* JADX WARN: Code duplicated, block: B:218:0x032e  */
    /* JADX WARN: Code duplicated, block: B:221:0x0342 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x0344  */
    /* JADX WARN: Code duplicated, block: B:224:0x034b  */
    /* JADX WARN: Code duplicated, block: B:227:0x0352  */
    /* JADX WARN: Code duplicated, block: B:228:0x0359  */
    /* JADX WARN: Code duplicated, block: B:230:0x035c  */
    /* JADX WARN: Code duplicated, block: B:232:0x0360  */
    /* JADX WARN: Code duplicated, block: B:239:0x039e  */
    /* JADX WARN: Code duplicated, block: B:241:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:248:0x03da  */
    /* JADX WARN: Code duplicated, block: B:250:0x03de  */
    /* JADX WARN: Code duplicated, block: B:251:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:254:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:255:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:259:0x044b  */
    /* JADX WARN: Code duplicated, block: B:261:0x047a  */
    /* JADX WARN: Code duplicated, block: B:310:0x0575  */
    /* JADX WARN: Code duplicated, block: B:315:0x0583  */
    /* JADX WARN: Code duplicated, block: B:318:0x058f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:320:0x0592  */
    /* JADX WARN: Code duplicated, block: B:322:0x0595 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:323:0x0597  */
    /* JADX WARN: Code duplicated, block: B:324:0x059a  */
    /* JADX WARN: Code duplicated, block: B:325:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:328:0x05a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:330:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:332:0x05ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:333:0x05af  */
    /* JADX WARN: Code duplicated, block: B:335:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:338:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:339:0x05c3 A[PHI: r37
  0x05c3: PHI (r37v4 long) = (r37v3 long), (r37v16 long) binds: [B:327:0x05a5, B:336:0x05bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:344:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:347:0x05d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:349:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:351:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:365:0x0612  */
    /* JADX WARN: Code duplicated, block: B:369:0x061b  */
    /* JADX WARN: Code duplicated, block: B:371:0x061f  */
    /* JADX WARN: Code duplicated, block: B:373:0x0626  */
    /* JADX WARN: Code duplicated, block: B:376:0x062e  */
    /* JADX WARN: Code duplicated, block: B:378:0x0635  */
    /* JADX WARN: Code duplicated, block: B:381:0x0640 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:382:0x0642  */
    /* JADX WARN: Code duplicated, block: B:383:0x0645  */
    /* JADX WARN: Code duplicated, block: B:386:0x064d  */
    /* JADX WARN: Code duplicated, block: B:387:0x0654  */
    /* JADX WARN: Code duplicated, block: B:390:0x065b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:392:0x065e  */
    /* JADX WARN: Code duplicated, block: B:395:0x0665 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:397:0x0668  */
    /* JADX WARN: Code duplicated, block: B:399:0x066b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:400:0x066d  */
    /* JADX WARN: Code duplicated, block: B:402:0x0675  */
    /* JADX WARN: Code duplicated, block: B:405:0x067e  */
    /* JADX WARN: Code duplicated, block: B:406:0x0681 A[PHI: r37
  0x0681: PHI (r37v6 long) = (r37v5 long), (r37v14 long) binds: [B:394:0x0663, B:403:0x067b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:409:0x068b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:411:0x068e  */
    /* JADX WARN: Code duplicated, block: B:414:0x0696 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:415:0x0698  */
    /* JADX WARN: Code duplicated, block: B:417:0x069e  */
    /* JADX WARN: Code duplicated, block: B:420:0x06a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:423:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:424:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:427:0x06b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:428:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:430:0x06bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:431:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:434:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:437:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:439:0x06de  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:440:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:443:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:445:0x0707  */
    /* JADX WARN: Code duplicated, block: B:446:0x070a  */
    /* JADX WARN: Code duplicated, block: B:448:0x070d  */
    /* JADX WARN: Code duplicated, block: B:452:0x0716  */
    /* JADX WARN: Code duplicated, block: B:455:0x0749  */
    /* JADX WARN: Code duplicated, block: B:458:0x0754  */
    /* JADX WARN: Code duplicated, block: B:461:0x075f  */
    /* JADX WARN: Code duplicated, block: B:463:0x0768  */
    /* JADX WARN: Code duplicated, block: B:466:0x0771  */
    /* JADX WARN: Code duplicated, block: B:469:0x077c  */
    /* JADX WARN: Code duplicated, block: B:472:0x0787  */
    /* JADX WARN: Code duplicated, block: B:475:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:478:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:481:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:484:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:487:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:489:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:494:0x07ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:495:0x0801  */
    /* JADX WARN: Code duplicated, block: B:498:0x080a  */
    /* JADX WARN: Code duplicated, block: B:501:0x0817  */
    /* JADX WARN: Code duplicated, block: B:503:0x081d  */
    /* JADX WARN: Code duplicated, block: B:504:0x0829  */
    /* JADX WARN: Code duplicated, block: B:506:0x0849  */
    /* JADX WARN: Code duplicated, block: B:509:0x0879  */
    /* JADX WARN: Code duplicated, block: B:512:0x0886  */
    /* JADX WARN: Code duplicated, block: B:515:0x089a  */
    /* JADX WARN: Code duplicated, block: B:518:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:521:0x08be  */
    /* JADX WARN: Code duplicated, block: B:524:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:527:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:529:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:533:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:534:0x090f  */
    /* JADX WARN: Code duplicated, block: B:537:0x091a  */
    /* JADX WARN: Code duplicated, block: B:538:0x091e  */
    /* JADX WARN: Code duplicated, block: B:541:0x0922  */
    /* JADX WARN: Code duplicated, block: B:543:0x0926  */
    /* JADX WARN: Code duplicated, block: B:545:0x092b  */
    /* JADX WARN: Code duplicated, block: B:548:0x0935  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        long j3;
        long j4;
        long j5;
        in.swiggy.android.dodineoutwidgets.viewmodels.offers.d dVar;
        int i2;
        a0 a0Var;
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar;
        int i3;
        int i4;
        in.swiggy.android.commonsui.analytics.d dVar2;
        in.swiggy.dls.common_component_kit.model.j jVar;
        int i5;
        int i6;
        String str;
        w wVar;
        in.swiggy.android.listingkit.f fVar2;
        androidx.databinding.q qVar;
        z0 z0Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        MutableLiveData mutableLiveData;
        p0 p0Var;
        androidx.databinding.q qVar2;
        ObservableBoolean observableBoolean;
        HashMap map;
        boolean z6;
        in.swiggy.android.dodigitalmenu.viewmodel.s sVar;
        in.swiggy.dls.do_component_kit.toptoolbarwidget.model.b bVar;
        in.swiggy.android.mxn.grid.helpers.f fVar3;
        boolean z7;
        int i7;
        String str2;
        androidx.databinding.q qVar3;
        z0 z0Var2;
        long j6;
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f fVar4;
        boolean z8;
        boolean z9;
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVarA;
        long j7;
        long j8;
        int i8;
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f fVar5;
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f fVar6;
        boolean z10;
        boolean z11;
        in.swiggy.dls.do_component_kit.toptoolbarwidget.model.c cVar;
        long j9;
        int i9;
        int i10;
        long j10;
        float dimension;
        HashMap map2;
        ViewPager2 viewPager2;
        in.swiggy.android.dodigitalmenu.viewmodel.s sVar2;
        in.swiggy.android.commonsui.ui.binding.b bVar2;
        v0 adapter;
        in.swiggy.android.commonsui.ui.binding.b bVar3;
        LinearLayout linearLayout;
        int i11;
        float f2;
        DigitalMenuOfferPanelV3 digitalMenuOfferPanelV3;
        AppBarLayout appBarLayout;
        Object tag;
        com.google.android.material.appbar.f fVar7;
        ArrayList arrayList;
        DoMenuMastheadView doMenuMastheadView;
        Resources resources;
        int i12;
        long j11;
        long j12;
        long j13;
        MutableLiveData mutableLiveData2;
        ObservableBoolean observableBoolean2;
        String strE;
        long j14;
        long j15;
        in.swiggy.android.commonsui.analytics.d dVar3;
        w wVar2;
        MutableLiveData mutableLiveData3;
        androidx.databinding.q qVar4;
        in.swiggy.android.dodigitalmenu.viewmodel.s sVar3;
        HashMap map3;
        long j16;
        int i13;
        in.swiggy.dls.do_component_kit.toptoolbarwidget.model.b bVar4;
        ObservableBoolean observableBoolean3;
        boolean z12;
        in.swiggy.android.dodigitalmenu.mapper.e eVar;
        long j17;
        a0 a0Var2;
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar8;
        int i14;
        a0 a0Var3;
        ObservableField observableField;
        in.swiggy.android.menu.category.b bVar5;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVar;
        in.swiggy.android.dls.imageloading.e eVar2;
        in.swiggy.android.listingkit.utils.c cVar2;
        int iE;
        String strG;
        TitleFontItem titleFontItemF;
        ContainerStyleV2 containerStyleV2;
        FavouriteItemStyle dimension2;
        TitleFontItem titleFontItemF2;
        ObservableField observableField2;
        MutableLiveData mutableLiveData4;
        in.swiggy.android.dodigitalmenu.viewmodel.v0 v0Var;
        in.swiggy.dls.do_component_kit.toptoolbarwidget.model.b bVar6;
        MutableLiveData mutableLiveData5;
        Boolean bool;
        boolean z13;
        int i15;
        long j18;
        MutableLiveData mutableLiveData6;
        long j19;
        ObservableBoolean observableBoolean4;
        synchronized (this) {
            j2 = this.O;
            this.O = 0L;
        }
        e0 e0Var = this.M;
        if ((1048415 & j2) != 0) {
            if ((j2 & 786432) == 0 || e0Var == null) {
                j3 = 786434;
                dVar3 = null;
                wVar2 = null;
                fVar2 = null;
            } else {
                dVar3 = (in.swiggy.android.commonsui.analytics.d) e0Var.l2.getF87262a();
                wVar2 = e0Var.l3;
                j3 = 786434;
                fVar2 = (in.swiggy.android.listingkit.f) e0Var.k2.getF87262a();
            }
            long j20 = j2 & 917505;
            j4 = 819200;
            if (j20 != 0) {
                mutableLiveData3 = e0Var != null ? e0Var.G2 : null;
                O(0, mutableLiveData3);
                z0Var = mutableLiveData3 != null ? (z0) mutableLiveData3.getValue() : null;
                z = z0Var != null;
                if (j20 != 0) {
                    j2 = z ? j2 | 8388608 : j2 | 4194304;
                }
                if ((j2 & 1099512414209L) != 0) {
                    j2 = z ? j2 | 8589934592L : j2 | 4294967296L;
                }
            } else {
                z = false;
                mutableLiveData3 = null;
                z0Var = null;
            }
            if ((j2 & 786436) == 0) {
                str = null;
            } else {
                ObservableField observableField3 = e0Var != null ? e0Var.s2 : null;
                R(2, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 786440) != 0) {
                qVar4 = e0Var != null ? e0Var.J : null;
                T(3, qVar4);
            } else {
                qVar4 = null;
            }
            if ((j2 & 786448) != 0) {
                if (e0Var != null) {
                    qVar2 = e0Var.I;
                    sVar3 = e0Var.k3;
                    map3 = (HashMap) e0Var.j3.getF87262a();
                } else {
                    sVar3 = null;
                    map3 = null;
                    qVar2 = null;
                }
                T(4, qVar2);
            } else {
                sVar3 = null;
                map3 = null;
                qVar2 = null;
            }
            if ((j2 & 851968) != 0) {
                if (e0Var != null) {
                    fVar3 = e0Var.i2;
                    observableBoolean4 = e0Var.L;
                } else {
                    observableBoolean4 = null;
                    fVar3 = null;
                }
                R(16, observableBoolean4);
                z7 = observableBoolean4 != null ? observableBoolean4.b : false;
            } else {
                z7 = false;
                fVar3 = null;
            }
            long j21 = j2 & 787456;
            long j22 = j2;
            if (j21 != 0) {
                MutableLiveData mutableLiveData7 = e0Var != null ? e0Var.E2 : null;
                O(10, mutableLiveData7);
                p0 p0Var2 = mutableLiveData7 != null ? (p0) mutableLiveData7.getValue() : null;
                boolean z14 = p0Var2 != null;
                if (j21 != 0) {
                    j22 = z14 ? j22 | 35184372088832L : j22 | 17592186044416L;
                }
                p0Var = p0Var2;
                long j23 = j22;
                z3 = z14;
                j2 = j23;
            } else {
                p0Var = null;
                z3 = false;
            }
            long j24 = j2 & 823296;
            long j25 = j2;
            if (j24 != 0) {
                MutableLiveData mutableLiveData8 = e0Var != null ? e0Var.L2 : null;
                O(12, mutableLiveData8);
                in.swiggy.android.dodineoutwidgets.viewmodels.offers.d dVar4 = mutableLiveData8 != null ? (in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) mutableLiveData8.getValue() : null;
                boolean z15 = dVar4 != null;
                if (j24 != 0) {
                    j19 = z15 ? j25 | 134217728 : j25 | 67108864;
                } else {
                    j19 = j25;
                }
                if ((j19 & 790528) != 0) {
                    j19 = z15 ? j19 | 8796093022208L : j19 | 4398046511104L;
                }
                long j26 = j19;
                dVar = dVar4;
                z2 = z15;
                j2 = j26;
            } else {
                dVar = null;
                z2 = false;
            }
            if ((j2 & 794624) != 0) {
                j16 = j2;
                ObservableInt observableInt = e0Var != null ? e0Var.H : null;
                R(13, observableInt);
                i13 = observableInt != null ? observableInt.b : 0;
                if ((j16 & 803393) != 0) {
                    if (e0Var != null) {
                        mutableLiveData4 = e0Var.J2;
                    } else {
                        mutableLiveData4 = null;
                    }
                    i3 = i13;
                    O(14, mutableLiveData4);
                    if (mutableLiveData4 != null) {
                        v0Var = (in.swiggy.android.dodigitalmenu.viewmodel.v0) mutableLiveData4.getValue();
                    } else {
                        v0Var = null;
                    }
                    if ((j16 & 802880) != 0) {
                        if (v0Var != null) {
                            mutableLiveData6 = v0Var.f46505e;
                        } else {
                            mutableLiveData6 = null;
                        }
                        sVar = sVar3;
                        O(6, mutableLiveData6);
                        bVar6 = mutableLiveData6 != null ? (in.swiggy.dls.do_component_kit.toptoolbarwidget.model.b) mutableLiveData6.getValue() : null;
                        if ((j16 & 803329) != 0) {
                            if (v0Var != null) {
                                mutableLiveData5 = v0Var.f46506f;
                            } else {
                                mutableLiveData5 = null;
                            }
                            O(9, mutableLiveData5);
                            if (mutableLiveData5 != null) {
                                bool = (Boolean) mutableLiveData5.getValue();
                            } else {
                                bool = null;
                            }
                            if (z.G(bool)) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if ((j16 & 803328) != 0) {
                                if (z13) {
                                    j18 = 536870912;
                                } else {
                                    j18 = 268435456;
                                }
                                j16 |= j18;
                            }
                            if ((j16 & 803329) != 0) {
                                if (z13) {
                                    j16 |= 2199023255552L;
                                } else {
                                    j16 |= FileUtils.ONE_TB;
                                }
                            }
                            if ((j16 & 803328) != 0) {
                                if (z13) {
                                    i15 = 0;
                                } else {
                                    i15 = 8;
                                }
                                long j27 = j16;
                                z5 = z13;
                                i7 = i15;
                                bVar4 = bVar6;
                                j16 = j27;
                            } else {
                                bVar4 = bVar6;
                                long j28 = j16;
                                z5 = z13;
                                j16 = j28;
                                i7 = 0;
                            }
                        } else {
                            bVar4 = bVar6;
                        }
                        if ((j16 & 819200) != 0) {
                            j5 = j16;
                            if (e0Var != null) {
                                observableBoolean3 = e0Var.v2;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(15, observableBoolean3);
                            z12 = observableBoolean3 != null ? observableBoolean3.b : false;
                            if ((j5 & 788738) != 0) {
                                observableBoolean = observableBoolean3;
                                if (e0Var != null) {
                                    eVar = e0Var.f46401k;
                                } else {
                                    eVar = null;
                                }
                                j17 = j5 & 788482;
                                z4 = z12;
                                if (j17 != 0) {
                                    if (eVar != null) {
                                        observableField2 = eVar.f45955i;
                                    } else {
                                        observableField2 = null;
                                    }
                                    bVar = bVar4;
                                    R(1, observableField2);
                                    if (observableField2 != null) {
                                        a0Var2 = (a0) observableField2.e();
                                    } else {
                                        a0Var2 = null;
                                    }
                                    if ((j5 & j3) != 0 || a0Var2 == null) {
                                        fVar8 = null;
                                        i2 = 0;
                                        i5 = 0;
                                        i14 = 0;
                                        i4 = 0;
                                    } else {
                                        i2 = a0Var2.f59512i;
                                        int i16 = a0Var2.f59513j;
                                        int i17 = a0Var2.f59515l;
                                        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar9 = a0Var2.f59516m;
                                        i5 = a0Var2.f59514k;
                                        fVar8 = fVar9;
                                        i4 = i17;
                                        i14 = i16;
                                    }
                                    if (a0Var2 != null) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (j17 != 0) {
                                        if (z6) {
                                            j5 |= 137438953472L;
                                        } else {
                                            j5 |= 68719476736L;
                                        }
                                    }
                                } else {
                                    bVar = bVar4;
                                    a0Var2 = null;
                                    fVar8 = null;
                                    i2 = 0;
                                    i5 = 0;
                                    i14 = 0;
                                    i4 = 0;
                                    z6 = false;
                                }
                                if ((j5 & 786688) != 0) {
                                    if (eVar != null) {
                                        observableField = eVar.f45956j;
                                    } else {
                                        observableField = null;
                                    }
                                    a0Var3 = a0Var2;
                                    R(8, observableField);
                                    if (observableField != null) {
                                        bVar5 = (in.swiggy.android.menu.category.b) observableField.e();
                                    } else {
                                        bVar5 = null;
                                    }
                                    if (bVar5 != null) {
                                        aVar = bVar5.f55664c;
                                        if (aVar != null || (titleFontItemF2 = aVar.f()) == null) {
                                            aVar = aVar;
                                            fVar8 = fVar8;
                                            map3 = map3;
                                            dVar3 = dVar3;
                                            eVar2 = null;
                                        } else {
                                            eVar2 = titleFontItemF2.getFontImageUrl().length() > 0 ? new in.swiggy.android.dls.imageloading.e(titleFontItemF2.getFontImageUrl(), (in.swiggy.android.dls.imageloading.h) bVar5.f55671j.getF87262a(), (in.swiggy.android.dls.imageloading.g) bVar5.f55672k.getF87262a()) : null;
                                        }
                                        if (aVar != null || (titleFontItemF = aVar.f()) == null || (containerStyleV2 = titleFontItemF.getContainerStyleV2()) == null || (dimension2 = containerStyleV2.getDimension()) == null) {
                                            cVar2 = null;
                                        } else {
                                            cVar2 = new in.swiggy.android.listingkit.utils.c(bVar5.f55665d, (Dimension) null, dimension2.getHeight(), new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                                        }
                                        if (cVar2 != null) {
                                            iE = cVar2.c();
                                        } else {
                                            iE = (int) in.swiggy.android.utils.k.e(30, bVar5.f55665d);
                                        }
                                        in.swiggy.dls.common_component_kit.model.g gVar = new in.swiggy.dls.common_component_kit.model.g(-1, iE);
                                        if (aVar != null) {
                                            strG = aVar.g();
                                        } else {
                                            strG = null;
                                        }
                                        a0Var = a0Var3;
                                        map = map3;
                                        fVar = fVar8;
                                        dVar2 = dVar3;
                                        jVar = new in.swiggy.dls.common_component_kit.model.j(null, eVar2, strG, null, gVar, null, null, Boolean.TRUE, 1001);
                                    }
                                    mutableLiveData = mutableLiveData3;
                                    qVar = qVar4;
                                    wVar = wVar2;
                                    i6 = i14;
                                } else {
                                    a0Var3 = a0Var2;
                                }
                                in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar10 = fVar8;
                                a0Var = a0Var3;
                                map = map3;
                                fVar = fVar10;
                                dVar2 = dVar3;
                                jVar = null;
                                mutableLiveData = mutableLiveData3;
                                qVar = qVar4;
                                wVar = wVar2;
                                i6 = i14;
                            } else {
                                observableBoolean = observableBoolean3;
                                in.swiggy.android.commonsui.analytics.d dVar5 = dVar3;
                                z7 = z7;
                                fVar3 = fVar3;
                                dVar = dVar;
                                i7 = i7;
                                i3 = i3;
                                z4 = z12;
                                bVar = bVar4;
                                map = map3;
                                i2 = 0;
                                a0Var = null;
                                fVar = null;
                                i4 = 0;
                                z6 = false;
                                fVar2 = fVar2;
                                z5 = z5;
                                str = str;
                                z3 = z3;
                                j5 = j5;
                                i5 = 0;
                                p0Var = p0Var;
                                qVar2 = qVar2;
                                dVar2 = dVar5;
                                jVar = null;
                                sVar = sVar;
                                mutableLiveData = mutableLiveData3;
                                qVar = qVar4;
                                wVar = wVar2;
                                i6 = 0;
                            }
                        } else {
                            j5 = j16;
                            observableBoolean3 = null;
                        }
                        if ((j5 & 788738) != 0) {
                            observableBoolean = observableBoolean3;
                            if (e0Var != null) {
                                eVar = e0Var.f46401k;
                            } else {
                                eVar = null;
                            }
                            j17 = j5 & 788482;
                            z4 = z12;
                            if (j17 != 0) {
                                if (eVar != null) {
                                    observableField2 = eVar.f45955i;
                                } else {
                                    observableField2 = null;
                                }
                                bVar = bVar4;
                                R(1, observableField2);
                                if (observableField2 != null) {
                                    a0Var2 = (a0) observableField2.e();
                                } else {
                                    a0Var2 = null;
                                }
                                if ((j5 & j3) != 0) {
                                    fVar8 = null;
                                    i2 = 0;
                                    i5 = 0;
                                    i14 = 0;
                                    i4 = 0;
                                } else {
                                    fVar8 = null;
                                    i2 = 0;
                                    i5 = 0;
                                    i14 = 0;
                                    i4 = 0;
                                }
                                if (a0Var2 != null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (j17 != 0) {
                                    if (z6) {
                                        j5 |= 137438953472L;
                                    } else {
                                        j5 |= 68719476736L;
                                    }
                                }
                            } else {
                                bVar = bVar4;
                                a0Var2 = null;
                                fVar8 = null;
                                i2 = 0;
                                i5 = 0;
                                i14 = 0;
                                i4 = 0;
                                z6 = false;
                            }
                            if ((j5 & 786688) != 0) {
                                if (eVar != null) {
                                    observableField = eVar.f45956j;
                                } else {
                                    observableField = null;
                                }
                                a0Var3 = a0Var2;
                                R(8, observableField);
                                if (observableField != null) {
                                    bVar5 = (in.swiggy.android.menu.category.b) observableField.e();
                                } else {
                                    bVar5 = null;
                                }
                                if (bVar5 != null) {
                                    aVar = bVar5.f55664c;
                                    if (aVar != null) {
                                        aVar = aVar;
                                        fVar8 = fVar8;
                                        map3 = map3;
                                        dVar3 = dVar3;
                                        eVar2 = null;
                                    } else {
                                        aVar = aVar;
                                        fVar8 = fVar8;
                                        map3 = map3;
                                        dVar3 = dVar3;
                                        eVar2 = null;
                                    }
                                    if (aVar != null) {
                                        cVar2 = null;
                                    } else {
                                        cVar2 = null;
                                    }
                                    if (cVar2 != null) {
                                        iE = cVar2.c();
                                    } else {
                                        iE = (int) in.swiggy.android.utils.k.e(30, bVar5.f55665d);
                                    }
                                    in.swiggy.dls.common_component_kit.model.g gVar2 = new in.swiggy.dls.common_component_kit.model.g(-1, iE);
                                    if (aVar != null) {
                                        strG = aVar.g();
                                    } else {
                                        strG = null;
                                    }
                                    a0Var = a0Var3;
                                    map = map3;
                                    fVar = fVar8;
                                    dVar2 = dVar3;
                                    jVar = new in.swiggy.dls.common_component_kit.model.j(null, eVar2, strG, null, gVar2, null, null, Boolean.TRUE, 1001);
                                }
                                mutableLiveData = mutableLiveData3;
                                qVar = qVar4;
                                wVar = wVar2;
                                i6 = i14;
                            } else {
                                a0Var3 = a0Var2;
                            }
                            in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar11 = fVar8;
                            a0Var = a0Var3;
                            map = map3;
                            fVar = fVar11;
                            dVar2 = dVar3;
                            jVar = null;
                            mutableLiveData = mutableLiveData3;
                            qVar = qVar4;
                            wVar = wVar2;
                            i6 = i14;
                        } else {
                            observableBoolean = observableBoolean3;
                            in.swiggy.android.commonsui.analytics.d dVar6 = dVar3;
                            z7 = z7;
                            fVar3 = fVar3;
                            dVar = dVar;
                            i7 = i7;
                            i3 = i3;
                            z4 = z12;
                            bVar = bVar4;
                            map = map3;
                            i2 = 0;
                            a0Var = null;
                            fVar = null;
                            i4 = 0;
                            z6 = false;
                            fVar2 = fVar2;
                            z5 = z5;
                            str = str;
                            z3 = z3;
                            j5 = j5;
                            i5 = 0;
                            p0Var = p0Var;
                            qVar2 = qVar2;
                            dVar2 = dVar6;
                            jVar = null;
                            sVar = sVar;
                            mutableLiveData = mutableLiveData3;
                            qVar = qVar4;
                            wVar = wVar2;
                            i6 = 0;
                        }
                    } else {
                        sVar = sVar3;
                    }
                    if ((j16 & 803329) != 0) {
                        if (v0Var != null) {
                            mutableLiveData5 = v0Var.f46506f;
                        } else {
                            mutableLiveData5 = null;
                        }
                        O(9, mutableLiveData5);
                        if (mutableLiveData5 != null) {
                            bool = (Boolean) mutableLiveData5.getValue();
                        } else {
                            bool = null;
                        }
                        if (z.G(bool)) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((j16 & 803328) != 0) {
                            if (z13) {
                                j18 = 536870912;
                            } else {
                                j18 = 268435456;
                            }
                            j16 |= j18;
                        }
                        if ((j16 & 803329) != 0) {
                            if (z13) {
                                j16 |= 2199023255552L;
                            } else {
                                j16 |= FileUtils.ONE_TB;
                            }
                        }
                        if ((j16 & 803328) != 0) {
                            if (z13) {
                                i15 = 0;
                            } else {
                                i15 = 8;
                            }
                            long j29 = j16;
                            z5 = z13;
                            i7 = i15;
                            bVar4 = bVar6;
                            j16 = j29;
                        } else {
                            bVar4 = bVar6;
                            long j210 = j16;
                            z5 = z13;
                            j16 = j210;
                            i7 = 0;
                        }
                    } else {
                        bVar4 = bVar6;
                    }
                    if ((j16 & 819200) != 0) {
                        j5 = j16;
                        if (e0Var != null) {
                            observableBoolean3 = e0Var.v2;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(15, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j5 & 788738) != 0) {
                            observableBoolean = observableBoolean3;
                            if (e0Var != null) {
                                eVar = e0Var.f46401k;
                            } else {
                                eVar = null;
                            }
                            j17 = j5 & 788482;
                            z4 = z12;
                            if (j17 != 0) {
                                if (eVar != null) {
                                    observableField2 = eVar.f45955i;
                                } else {
                                    observableField2 = null;
                                }
                                bVar = bVar4;
                                R(1, observableField2);
                                if (observableField2 != null) {
                                    a0Var2 = (a0) observableField2.e();
                                } else {
                                    a0Var2 = null;
                                }
                                if ((j5 & j3) != 0) {
                                    fVar8 = null;
                                    i2 = 0;
                                    i5 = 0;
                                    i14 = 0;
                                    i4 = 0;
                                } else {
                                    fVar8 = null;
                                    i2 = 0;
                                    i5 = 0;
                                    i14 = 0;
                                    i4 = 0;
                                }
                                if (a0Var2 != null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (j17 != 0) {
                                    if (z6) {
                                        j5 |= 137438953472L;
                                    } else {
                                        j5 |= 68719476736L;
                                    }
                                }
                            } else {
                                bVar = bVar4;
                                a0Var2 = null;
                                fVar8 = null;
                                i2 = 0;
                                i5 = 0;
                                i14 = 0;
                                i4 = 0;
                                z6 = false;
                            }
                            if ((j5 & 786688) != 0) {
                                if (eVar != null) {
                                    observableField = eVar.f45956j;
                                } else {
                                    observableField = null;
                                }
                                a0Var3 = a0Var2;
                                R(8, observableField);
                                if (observableField != null) {
                                    bVar5 = (in.swiggy.android.menu.category.b) observableField.e();
                                } else {
                                    bVar5 = null;
                                }
                                if (bVar5 != null) {
                                    aVar = bVar5.f55664c;
                                    if (aVar != null) {
                                        aVar = aVar;
                                        fVar8 = fVar8;
                                        map3 = map3;
                                        dVar3 = dVar3;
                                        eVar2 = null;
                                    } else {
                                        aVar = aVar;
                                        fVar8 = fVar8;
                                        map3 = map3;
                                        dVar3 = dVar3;
                                        eVar2 = null;
                                    }
                                    if (aVar != null) {
                                        cVar2 = null;
                                    } else {
                                        cVar2 = null;
                                    }
                                    if (cVar2 != null) {
                                        iE = cVar2.c();
                                    } else {
                                        iE = (int) in.swiggy.android.utils.k.e(30, bVar5.f55665d);
                                    }
                                    in.swiggy.dls.common_component_kit.model.g gVar3 = new in.swiggy.dls.common_component_kit.model.g(-1, iE);
                                    if (aVar != null) {
                                        strG = aVar.g();
                                    } else {
                                        strG = null;
                                    }
                                    a0Var = a0Var3;
                                    map = map3;
                                    fVar = fVar8;
                                    dVar2 = dVar3;
                                    jVar = new in.swiggy.dls.common_component_kit.model.j(null, eVar2, strG, null, gVar3, null, null, Boolean.TRUE, 1001);
                                }
                                mutableLiveData = mutableLiveData3;
                                qVar = qVar4;
                                wVar = wVar2;
                                i6 = i14;
                            } else {
                                a0Var3 = a0Var2;
                            }
                            in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar12 = fVar8;
                            a0Var = a0Var3;
                            map = map3;
                            fVar = fVar12;
                            dVar2 = dVar3;
                            jVar = null;
                            mutableLiveData = mutableLiveData3;
                            qVar = qVar4;
                            wVar = wVar2;
                            i6 = i14;
                        } else {
                            observableBoolean = observableBoolean3;
                            in.swiggy.android.commonsui.analytics.d dVar7 = dVar3;
                            z7 = z7;
                            fVar3 = fVar3;
                            dVar = dVar;
                            i7 = i7;
                            i3 = i3;
                            z4 = z12;
                            bVar = bVar4;
                            map = map3;
                            i2 = 0;
                            a0Var = null;
                            fVar = null;
                            i4 = 0;
                            z6 = false;
                            fVar2 = fVar2;
                            z5 = z5;
                            str = str;
                            z3 = z3;
                            j5 = j5;
                            i5 = 0;
                            p0Var = p0Var;
                            qVar2 = qVar2;
                            dVar2 = dVar7;
                            jVar = null;
                            sVar = sVar;
                            mutableLiveData = mutableLiveData3;
                            qVar = qVar4;
                            wVar = wVar2;
                            i6 = 0;
                        }
                    } else {
                        j5 = j16;
                        observableBoolean3 = null;
                    }
                    if ((j5 & 788738) != 0) {
                        observableBoolean = observableBoolean3;
                        if (e0Var != null) {
                            eVar = e0Var.f46401k;
                        } else {
                            eVar = null;
                        }
                        j17 = j5 & 788482;
                        z4 = z12;
                        if (j17 != 0) {
                            if (eVar != null) {
                                observableField2 = eVar.f45955i;
                            } else {
                                observableField2 = null;
                            }
                            bVar = bVar4;
                            R(1, observableField2);
                            if (observableField2 != null) {
                                a0Var2 = (a0) observableField2.e();
                            } else {
                                a0Var2 = null;
                            }
                            if ((j5 & j3) != 0) {
                                fVar8 = null;
                                i2 = 0;
                                i5 = 0;
                                i14 = 0;
                                i4 = 0;
                            } else {
                                fVar8 = null;
                                i2 = 0;
                                i5 = 0;
                                i14 = 0;
                                i4 = 0;
                            }
                            if (a0Var2 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (j17 != 0) {
                                if (z6) {
                                    j5 |= 137438953472L;
                                } else {
                                    j5 |= 68719476736L;
                                }
                            }
                        } else {
                            bVar = bVar4;
                            a0Var2 = null;
                            fVar8 = null;
                            i2 = 0;
                            i5 = 0;
                            i14 = 0;
                            i4 = 0;
                            z6 = false;
                        }
                        if ((j5 & 786688) != 0) {
                            if (eVar != null) {
                                observableField = eVar.f45956j;
                            } else {
                                observableField = null;
                            }
                            a0Var3 = a0Var2;
                            R(8, observableField);
                            if (observableField != null) {
                                bVar5 = (in.swiggy.android.menu.category.b) observableField.e();
                            } else {
                                bVar5 = null;
                            }
                            if (bVar5 != null) {
                                aVar = bVar5.f55664c;
                                if (aVar != null) {
                                    aVar = aVar;
                                    fVar8 = fVar8;
                                    map3 = map3;
                                    dVar3 = dVar3;
                                    eVar2 = null;
                                } else {
                                    aVar = aVar;
                                    fVar8 = fVar8;
                                    map3 = map3;
                                    dVar3 = dVar3;
                                    eVar2 = null;
                                }
                                if (aVar != null) {
                                    cVar2 = null;
                                } else {
                                    cVar2 = null;
                                }
                                if (cVar2 != null) {
                                    iE = cVar2.c();
                                } else {
                                    iE = (int) in.swiggy.android.utils.k.e(30, bVar5.f55665d);
                                }
                                in.swiggy.dls.common_component_kit.model.g gVar4 = new in.swiggy.dls.common_component_kit.model.g(-1, iE);
                                if (aVar != null) {
                                    strG = aVar.g();
                                } else {
                                    strG = null;
                                }
                                a0Var = a0Var3;
                                map = map3;
                                fVar = fVar8;
                                dVar2 = dVar3;
                                jVar = new in.swiggy.dls.common_component_kit.model.j(null, eVar2, strG, null, gVar4, null, null, Boolean.TRUE, 1001);
                            }
                            mutableLiveData = mutableLiveData3;
                            qVar = qVar4;
                            wVar = wVar2;
                            i6 = i14;
                        } else {
                            a0Var3 = a0Var2;
                        }
                        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar13 = fVar8;
                        a0Var = a0Var3;
                        map = map3;
                        fVar = fVar13;
                        dVar2 = dVar3;
                        jVar = null;
                        mutableLiveData = mutableLiveData3;
                        qVar = qVar4;
                        wVar = wVar2;
                        i6 = i14;
                    } else {
                        observableBoolean = observableBoolean3;
                        in.swiggy.android.commonsui.analytics.d dVar8 = dVar3;
                        z7 = z7;
                        fVar3 = fVar3;
                        dVar = dVar;
                        i7 = i7;
                        i3 = i3;
                        z4 = z12;
                        bVar = bVar4;
                        map = map3;
                        i2 = 0;
                        a0Var = null;
                        fVar = null;
                        i4 = 0;
                        z6 = false;
                        fVar2 = fVar2;
                        z5 = z5;
                        str = str;
                        z3 = z3;
                        j5 = j5;
                        i5 = 0;
                        p0Var = p0Var;
                        qVar2 = qVar2;
                        dVar2 = dVar8;
                        jVar = null;
                        sVar = sVar;
                        mutableLiveData = mutableLiveData3;
                        qVar = qVar4;
                        wVar = wVar2;
                        i6 = 0;
                    }
                } else {
                    i3 = i13;
                    sVar = sVar3;
                    bVar4 = null;
                }
                z5 = false;
                i7 = 0;
                if ((j16 & 819200) != 0) {
                    j5 = j16;
                    if (e0Var != null) {
                        observableBoolean3 = e0Var.v2;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(15, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j5 & 788738) != 0) {
                        observableBoolean = observableBoolean3;
                        if (e0Var != null) {
                            eVar = e0Var.f46401k;
                        } else {
                            eVar = null;
                        }
                        j17 = j5 & 788482;
                        z4 = z12;
                        if (j17 != 0) {
                            if (eVar != null) {
                                observableField2 = eVar.f45955i;
                            } else {
                                observableField2 = null;
                            }
                            bVar = bVar4;
                            R(1, observableField2);
                            if (observableField2 != null) {
                                a0Var2 = (a0) observableField2.e();
                            } else {
                                a0Var2 = null;
                            }
                            if ((j5 & j3) != 0) {
                                fVar8 = null;
                                i2 = 0;
                                i5 = 0;
                                i14 = 0;
                                i4 = 0;
                            } else {
                                fVar8 = null;
                                i2 = 0;
                                i5 = 0;
                                i14 = 0;
                                i4 = 0;
                            }
                            if (a0Var2 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (j17 != 0) {
                                if (z6) {
                                    j5 |= 137438953472L;
                                } else {
                                    j5 |= 68719476736L;
                                }
                            }
                        } else {
                            bVar = bVar4;
                            a0Var2 = null;
                            fVar8 = null;
                            i2 = 0;
                            i5 = 0;
                            i14 = 0;
                            i4 = 0;
                            z6 = false;
                        }
                        if ((j5 & 786688) != 0) {
                            if (eVar != null) {
                                observableField = eVar.f45956j;
                            } else {
                                observableField = null;
                            }
                            a0Var3 = a0Var2;
                            R(8, observableField);
                            if (observableField != null) {
                                bVar5 = (in.swiggy.android.menu.category.b) observableField.e();
                            } else {
                                bVar5 = null;
                            }
                            if (bVar5 != null) {
                                aVar = bVar5.f55664c;
                                if (aVar != null) {
                                    aVar = aVar;
                                    fVar8 = fVar8;
                                    map3 = map3;
                                    dVar3 = dVar3;
                                    eVar2 = null;
                                } else {
                                    aVar = aVar;
                                    fVar8 = fVar8;
                                    map3 = map3;
                                    dVar3 = dVar3;
                                    eVar2 = null;
                                }
                                if (aVar != null) {
                                    cVar2 = null;
                                } else {
                                    cVar2 = null;
                                }
                                if (cVar2 != null) {
                                    iE = cVar2.c();
                                } else {
                                    iE = (int) in.swiggy.android.utils.k.e(30, bVar5.f55665d);
                                }
                                in.swiggy.dls.common_component_kit.model.g gVar5 = new in.swiggy.dls.common_component_kit.model.g(-1, iE);
                                if (aVar != null) {
                                    strG = aVar.g();
                                } else {
                                    strG = null;
                                }
                                a0Var = a0Var3;
                                map = map3;
                                fVar = fVar8;
                                dVar2 = dVar3;
                                jVar = new in.swiggy.dls.common_component_kit.model.j(null, eVar2, strG, null, gVar5, null, null, Boolean.TRUE, 1001);
                            }
                            mutableLiveData = mutableLiveData3;
                            qVar = qVar4;
                            wVar = wVar2;
                            i6 = i14;
                        } else {
                            a0Var3 = a0Var2;
                        }
                        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar14 = fVar8;
                        a0Var = a0Var3;
                        map = map3;
                        fVar = fVar14;
                        dVar2 = dVar3;
                        jVar = null;
                        mutableLiveData = mutableLiveData3;
                        qVar = qVar4;
                        wVar = wVar2;
                        i6 = i14;
                    } else {
                        observableBoolean = observableBoolean3;
                        in.swiggy.android.commonsui.analytics.d dVar9 = dVar3;
                        z7 = z7;
                        fVar3 = fVar3;
                        dVar = dVar;
                        i7 = i7;
                        i3 = i3;
                        z4 = z12;
                        bVar = bVar4;
                        map = map3;
                        i2 = 0;
                        a0Var = null;
                        fVar = null;
                        i4 = 0;
                        z6 = false;
                        fVar2 = fVar2;
                        z5 = z5;
                        str = str;
                        z3 = z3;
                        j5 = j5;
                        i5 = 0;
                        p0Var = p0Var;
                        qVar2 = qVar2;
                        dVar2 = dVar9;
                        jVar = null;
                        sVar = sVar;
                        mutableLiveData = mutableLiveData3;
                        qVar = qVar4;
                        wVar = wVar2;
                        i6 = 0;
                    }
                } else {
                    j5 = j16;
                    observableBoolean3 = null;
                }
                if ((j5 & 788738) != 0) {
                    observableBoolean = observableBoolean3;
                    if (e0Var != null) {
                        eVar = e0Var.f46401k;
                    } else {
                        eVar = null;
                    }
                    j17 = j5 & 788482;
                    z4 = z12;
                    if (j17 != 0) {
                        if (eVar != null) {
                            observableField2 = eVar.f45955i;
                        } else {
                            observableField2 = null;
                        }
                        bVar = bVar4;
                        R(1, observableField2);
                        if (observableField2 != null) {
                            a0Var2 = (a0) observableField2.e();
                        } else {
                            a0Var2 = null;
                        }
                        if ((j5 & j3) != 0) {
                            fVar8 = null;
                            i2 = 0;
                            i5 = 0;
                            i14 = 0;
                            i4 = 0;
                        } else {
                            fVar8 = null;
                            i2 = 0;
                            i5 = 0;
                            i14 = 0;
                            i4 = 0;
                        }
                        if (a0Var2 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (j17 != 0) {
                            if (z6) {
                                j5 |= 137438953472L;
                            } else {
                                j5 |= 68719476736L;
                            }
                        }
                    } else {
                        bVar = bVar4;
                        a0Var2 = null;
                        fVar8 = null;
                        i2 = 0;
                        i5 = 0;
                        i14 = 0;
                        i4 = 0;
                        z6 = false;
                    }
                    if ((j5 & 786688) != 0) {
                        if (eVar != null) {
                            observableField = eVar.f45956j;
                        } else {
                            observableField = null;
                        }
                        a0Var3 = a0Var2;
                        R(8, observableField);
                        if (observableField != null) {
                            bVar5 = (in.swiggy.android.menu.category.b) observableField.e();
                        } else {
                            bVar5 = null;
                        }
                        if (bVar5 != null) {
                            aVar = bVar5.f55664c;
                            if (aVar != null) {
                                aVar = aVar;
                                fVar8 = fVar8;
                                map3 = map3;
                                dVar3 = dVar3;
                                eVar2 = null;
                            } else {
                                aVar = aVar;
                                fVar8 = fVar8;
                                map3 = map3;
                                dVar3 = dVar3;
                                eVar2 = null;
                            }
                            if (aVar != null) {
                                cVar2 = null;
                            } else {
                                cVar2 = null;
                            }
                            if (cVar2 != null) {
                                iE = cVar2.c();
                            } else {
                                iE = (int) in.swiggy.android.utils.k.e(30, bVar5.f55665d);
                            }
                            in.swiggy.dls.common_component_kit.model.g gVar6 = new in.swiggy.dls.common_component_kit.model.g(-1, iE);
                            if (aVar != null) {
                                strG = aVar.g();
                            } else {
                                strG = null;
                            }
                            a0Var = a0Var3;
                            map = map3;
                            fVar = fVar8;
                            dVar2 = dVar3;
                            jVar = new in.swiggy.dls.common_component_kit.model.j(null, eVar2, strG, null, gVar6, null, null, Boolean.TRUE, 1001);
                        }
                        mutableLiveData = mutableLiveData3;
                        qVar = qVar4;
                        wVar = wVar2;
                        i6 = i14;
                    } else {
                        a0Var3 = a0Var2;
                    }
                    in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar15 = fVar8;
                    a0Var = a0Var3;
                    map = map3;
                    fVar = fVar15;
                    dVar2 = dVar3;
                    jVar = null;
                    mutableLiveData = mutableLiveData3;
                    qVar = qVar4;
                    wVar = wVar2;
                    i6 = i14;
                } else {
                    observableBoolean = observableBoolean3;
                    in.swiggy.android.commonsui.analytics.d dVar10 = dVar3;
                    z7 = z7;
                    fVar3 = fVar3;
                    dVar = dVar;
                    i7 = i7;
                    i3 = i3;
                    z4 = z12;
                    bVar = bVar4;
                    map = map3;
                    i2 = 0;
                    a0Var = null;
                    fVar = null;
                    i4 = 0;
                    z6 = false;
                    fVar2 = fVar2;
                    z5 = z5;
                    str = str;
                    z3 = z3;
                    j5 = j5;
                    i5 = 0;
                    p0Var = p0Var;
                    qVar2 = qVar2;
                    dVar2 = dVar10;
                    jVar = null;
                    sVar = sVar;
                    mutableLiveData = mutableLiveData3;
                    qVar = qVar4;
                    wVar = wVar2;
                    i6 = 0;
                }
            } else {
                j16 = j2;
            }
            if ((j16 & 803393) != 0) {
                if (e0Var != null) {
                    mutableLiveData4 = e0Var.J2;
                } else {
                    mutableLiveData4 = null;
                }
                i3 = i13;
                O(14, mutableLiveData4);
                if (mutableLiveData4 != null) {
                    v0Var = (in.swiggy.android.dodigitalmenu.viewmodel.v0) mutableLiveData4.getValue();
                } else {
                    v0Var = null;
                }
                if ((j16 & 802880) != 0) {
                    if (v0Var != null) {
                        mutableLiveData6 = v0Var.f46505e;
                    } else {
                        mutableLiveData6 = null;
                    }
                    sVar = sVar3;
                    O(6, mutableLiveData6);
                    if (mutableLiveData6 != null) {
                    }
                    if ((j16 & 803329) != 0) {
                        if (v0Var != null) {
                            mutableLiveData5 = v0Var.f46506f;
                        } else {
                            mutableLiveData5 = null;
                        }
                        O(9, mutableLiveData5);
                        if (mutableLiveData5 != null) {
                            bool = (Boolean) mutableLiveData5.getValue();
                        } else {
                            bool = null;
                        }
                        if (z.G(bool)) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((j16 & 803328) != 0) {
                            if (z13) {
                                j18 = 536870912;
                            } else {
                                j18 = 268435456;
                            }
                            j16 |= j18;
                        }
                        if ((j16 & 803329) != 0) {
                            if (z13) {
                                j16 |= 2199023255552L;
                            } else {
                                j16 |= FileUtils.ONE_TB;
                            }
                        }
                        if ((j16 & 803328) != 0) {
                            if (z13) {
                                i15 = 0;
                            } else {
                                i15 = 8;
                            }
                            long j211 = j16;
                            z5 = z13;
                            i7 = i15;
                            bVar4 = bVar6;
                            j16 = j211;
                        } else {
                            bVar4 = bVar6;
                            long j212 = j16;
                            z5 = z13;
                            j16 = j212;
                            i7 = 0;
                        }
                    } else {
                        bVar4 = bVar6;
                    }
                    if ((j16 & 819200) != 0) {
                        j5 = j16;
                        if (e0Var != null) {
                            observableBoolean3 = e0Var.v2;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(15, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j5 & 788738) != 0) {
                            observableBoolean = observableBoolean3;
                            if (e0Var != null) {
                                eVar = e0Var.f46401k;
                            } else {
                                eVar = null;
                            }
                            j17 = j5 & 788482;
                            z4 = z12;
                            if (j17 != 0) {
                                if (eVar != null) {
                                    observableField2 = eVar.f45955i;
                                } else {
                                    observableField2 = null;
                                }
                                bVar = bVar4;
                                R(1, observableField2);
                                if (observableField2 != null) {
                                    a0Var2 = (a0) observableField2.e();
                                } else {
                                    a0Var2 = null;
                                }
                                if ((j5 & j3) != 0) {
                                    fVar8 = null;
                                    i2 = 0;
                                    i5 = 0;
                                    i14 = 0;
                                    i4 = 0;
                                } else {
                                    fVar8 = null;
                                    i2 = 0;
                                    i5 = 0;
                                    i14 = 0;
                                    i4 = 0;
                                }
                                if (a0Var2 != null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (j17 != 0) {
                                    if (z6) {
                                        j5 |= 137438953472L;
                                    } else {
                                        j5 |= 68719476736L;
                                    }
                                }
                            } else {
                                bVar = bVar4;
                                a0Var2 = null;
                                fVar8 = null;
                                i2 = 0;
                                i5 = 0;
                                i14 = 0;
                                i4 = 0;
                                z6 = false;
                            }
                            if ((j5 & 786688) != 0) {
                                if (eVar != null) {
                                    observableField = eVar.f45956j;
                                } else {
                                    observableField = null;
                                }
                                a0Var3 = a0Var2;
                                R(8, observableField);
                                if (observableField != null) {
                                    bVar5 = (in.swiggy.android.menu.category.b) observableField.e();
                                } else {
                                    bVar5 = null;
                                }
                                if (bVar5 != null) {
                                    aVar = bVar5.f55664c;
                                    if (aVar != null) {
                                        aVar = aVar;
                                        fVar8 = fVar8;
                                        map3 = map3;
                                        dVar3 = dVar3;
                                        eVar2 = null;
                                    } else {
                                        aVar = aVar;
                                        fVar8 = fVar8;
                                        map3 = map3;
                                        dVar3 = dVar3;
                                        eVar2 = null;
                                    }
                                    if (aVar != null) {
                                        cVar2 = null;
                                    } else {
                                        cVar2 = null;
                                    }
                                    if (cVar2 != null) {
                                        iE = cVar2.c();
                                    } else {
                                        iE = (int) in.swiggy.android.utils.k.e(30, bVar5.f55665d);
                                    }
                                    in.swiggy.dls.common_component_kit.model.g gVar7 = new in.swiggy.dls.common_component_kit.model.g(-1, iE);
                                    if (aVar != null) {
                                        strG = aVar.g();
                                    } else {
                                        strG = null;
                                    }
                                    a0Var = a0Var3;
                                    map = map3;
                                    fVar = fVar8;
                                    dVar2 = dVar3;
                                    jVar = new in.swiggy.dls.common_component_kit.model.j(null, eVar2, strG, null, gVar7, null, null, Boolean.TRUE, 1001);
                                }
                                mutableLiveData = mutableLiveData3;
                                qVar = qVar4;
                                wVar = wVar2;
                                i6 = i14;
                            } else {
                                a0Var3 = a0Var2;
                            }
                            in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar16 = fVar8;
                            a0Var = a0Var3;
                            map = map3;
                            fVar = fVar16;
                            dVar2 = dVar3;
                            jVar = null;
                            mutableLiveData = mutableLiveData3;
                            qVar = qVar4;
                            wVar = wVar2;
                            i6 = i14;
                        } else {
                            observableBoolean = observableBoolean3;
                            in.swiggy.android.commonsui.analytics.d dVar11 = dVar3;
                            z7 = z7;
                            fVar3 = fVar3;
                            dVar = dVar;
                            i7 = i7;
                            i3 = i3;
                            z4 = z12;
                            bVar = bVar4;
                            map = map3;
                            i2 = 0;
                            a0Var = null;
                            fVar = null;
                            i4 = 0;
                            z6 = false;
                            fVar2 = fVar2;
                            z5 = z5;
                            str = str;
                            z3 = z3;
                            j5 = j5;
                            i5 = 0;
                            p0Var = p0Var;
                            qVar2 = qVar2;
                            dVar2 = dVar11;
                            jVar = null;
                            sVar = sVar;
                            mutableLiveData = mutableLiveData3;
                            qVar = qVar4;
                            wVar = wVar2;
                            i6 = 0;
                        }
                    } else {
                        j5 = j16;
                        observableBoolean3 = null;
                    }
                    if ((j5 & 788738) != 0) {
                        observableBoolean = observableBoolean3;
                        if (e0Var != null) {
                            eVar = e0Var.f46401k;
                        } else {
                            eVar = null;
                        }
                        j17 = j5 & 788482;
                        z4 = z12;
                        if (j17 != 0) {
                            if (eVar != null) {
                                observableField2 = eVar.f45955i;
                            } else {
                                observableField2 = null;
                            }
                            bVar = bVar4;
                            R(1, observableField2);
                            if (observableField2 != null) {
                                a0Var2 = (a0) observableField2.e();
                            } else {
                                a0Var2 = null;
                            }
                            if ((j5 & j3) != 0) {
                                fVar8 = null;
                                i2 = 0;
                                i5 = 0;
                                i14 = 0;
                                i4 = 0;
                            } else {
                                fVar8 = null;
                                i2 = 0;
                                i5 = 0;
                                i14 = 0;
                                i4 = 0;
                            }
                            if (a0Var2 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (j17 != 0) {
                                if (z6) {
                                    j5 |= 137438953472L;
                                } else {
                                    j5 |= 68719476736L;
                                }
                            }
                        } else {
                            bVar = bVar4;
                            a0Var2 = null;
                            fVar8 = null;
                            i2 = 0;
                            i5 = 0;
                            i14 = 0;
                            i4 = 0;
                            z6 = false;
                        }
                        if ((j5 & 786688) != 0) {
                            if (eVar != null) {
                                observableField = eVar.f45956j;
                            } else {
                                observableField = null;
                            }
                            a0Var3 = a0Var2;
                            R(8, observableField);
                            if (observableField != null) {
                                bVar5 = (in.swiggy.android.menu.category.b) observableField.e();
                            } else {
                                bVar5 = null;
                            }
                            if (bVar5 != null) {
                                aVar = bVar5.f55664c;
                                if (aVar != null) {
                                    aVar = aVar;
                                    fVar8 = fVar8;
                                    map3 = map3;
                                    dVar3 = dVar3;
                                    eVar2 = null;
                                } else {
                                    aVar = aVar;
                                    fVar8 = fVar8;
                                    map3 = map3;
                                    dVar3 = dVar3;
                                    eVar2 = null;
                                }
                                if (aVar != null) {
                                    cVar2 = null;
                                } else {
                                    cVar2 = null;
                                }
                                if (cVar2 != null) {
                                    iE = cVar2.c();
                                } else {
                                    iE = (int) in.swiggy.android.utils.k.e(30, bVar5.f55665d);
                                }
                                in.swiggy.dls.common_component_kit.model.g gVar8 = new in.swiggy.dls.common_component_kit.model.g(-1, iE);
                                if (aVar != null) {
                                    strG = aVar.g();
                                } else {
                                    strG = null;
                                }
                                a0Var = a0Var3;
                                map = map3;
                                fVar = fVar8;
                                dVar2 = dVar3;
                                jVar = new in.swiggy.dls.common_component_kit.model.j(null, eVar2, strG, null, gVar8, null, null, Boolean.TRUE, 1001);
                            }
                            mutableLiveData = mutableLiveData3;
                            qVar = qVar4;
                            wVar = wVar2;
                            i6 = i14;
                        } else {
                            a0Var3 = a0Var2;
                        }
                        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar17 = fVar8;
                        a0Var = a0Var3;
                        map = map3;
                        fVar = fVar17;
                        dVar2 = dVar3;
                        jVar = null;
                        mutableLiveData = mutableLiveData3;
                        qVar = qVar4;
                        wVar = wVar2;
                        i6 = i14;
                    } else {
                        observableBoolean = observableBoolean3;
                        in.swiggy.android.commonsui.analytics.d dVar12 = dVar3;
                        z7 = z7;
                        fVar3 = fVar3;
                        dVar = dVar;
                        i7 = i7;
                        i3 = i3;
                        z4 = z12;
                        bVar = bVar4;
                        map = map3;
                        i2 = 0;
                        a0Var = null;
                        fVar = null;
                        i4 = 0;
                        z6 = false;
                        fVar2 = fVar2;
                        z5 = z5;
                        str = str;
                        z3 = z3;
                        j5 = j5;
                        i5 = 0;
                        p0Var = p0Var;
                        qVar2 = qVar2;
                        dVar2 = dVar12;
                        jVar = null;
                        sVar = sVar;
                        mutableLiveData = mutableLiveData3;
                        qVar = qVar4;
                        wVar = wVar2;
                        i6 = 0;
                    }
                } else {
                    sVar = sVar3;
                }
                if ((j16 & 803329) != 0) {
                    if (v0Var != null) {
                        mutableLiveData5 = v0Var.f46506f;
                    } else {
                        mutableLiveData5 = null;
                    }
                    O(9, mutableLiveData5);
                    if (mutableLiveData5 != null) {
                        bool = (Boolean) mutableLiveData5.getValue();
                    } else {
                        bool = null;
                    }
                    if (z.G(bool)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((j16 & 803328) != 0) {
                        if (z13) {
                            j18 = 536870912;
                        } else {
                            j18 = 268435456;
                        }
                        j16 |= j18;
                    }
                    if ((j16 & 803329) != 0) {
                        if (z13) {
                            j16 |= 2199023255552L;
                        } else {
                            j16 |= FileUtils.ONE_TB;
                        }
                    }
                    if ((j16 & 803328) != 0) {
                        if (z13) {
                            i15 = 0;
                        } else {
                            i15 = 8;
                        }
                        long j213 = j16;
                        z5 = z13;
                        i7 = i15;
                        bVar4 = bVar6;
                        j16 = j213;
                    } else {
                        bVar4 = bVar6;
                        long j214 = j16;
                        z5 = z13;
                        j16 = j214;
                        i7 = 0;
                    }
                } else {
                    bVar4 = bVar6;
                }
                if ((j16 & 819200) != 0) {
                    j5 = j16;
                    if (e0Var != null) {
                        observableBoolean3 = e0Var.v2;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(15, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j5 & 788738) != 0) {
                        observableBoolean = observableBoolean3;
                        if (e0Var != null) {
                            eVar = e0Var.f46401k;
                        } else {
                            eVar = null;
                        }
                        j17 = j5 & 788482;
                        z4 = z12;
                        if (j17 != 0) {
                            if (eVar != null) {
                                observableField2 = eVar.f45955i;
                            } else {
                                observableField2 = null;
                            }
                            bVar = bVar4;
                            R(1, observableField2);
                            if (observableField2 != null) {
                                a0Var2 = (a0) observableField2.e();
                            } else {
                                a0Var2 = null;
                            }
                            if ((j5 & j3) != 0) {
                                fVar8 = null;
                                i2 = 0;
                                i5 = 0;
                                i14 = 0;
                                i4 = 0;
                            } else {
                                fVar8 = null;
                                i2 = 0;
                                i5 = 0;
                                i14 = 0;
                                i4 = 0;
                            }
                            if (a0Var2 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (j17 != 0) {
                                if (z6) {
                                    j5 |= 137438953472L;
                                } else {
                                    j5 |= 68719476736L;
                                }
                            }
                        } else {
                            bVar = bVar4;
                            a0Var2 = null;
                            fVar8 = null;
                            i2 = 0;
                            i5 = 0;
                            i14 = 0;
                            i4 = 0;
                            z6 = false;
                        }
                        if ((j5 & 786688) != 0) {
                            if (eVar != null) {
                                observableField = eVar.f45956j;
                            } else {
                                observableField = null;
                            }
                            a0Var3 = a0Var2;
                            R(8, observableField);
                            if (observableField != null) {
                                bVar5 = (in.swiggy.android.menu.category.b) observableField.e();
                            } else {
                                bVar5 = null;
                            }
                            if (bVar5 != null) {
                                aVar = bVar5.f55664c;
                                if (aVar != null) {
                                    aVar = aVar;
                                    fVar8 = fVar8;
                                    map3 = map3;
                                    dVar3 = dVar3;
                                    eVar2 = null;
                                } else {
                                    aVar = aVar;
                                    fVar8 = fVar8;
                                    map3 = map3;
                                    dVar3 = dVar3;
                                    eVar2 = null;
                                }
                                if (aVar != null) {
                                    cVar2 = null;
                                } else {
                                    cVar2 = null;
                                }
                                if (cVar2 != null) {
                                    iE = cVar2.c();
                                } else {
                                    iE = (int) in.swiggy.android.utils.k.e(30, bVar5.f55665d);
                                }
                                in.swiggy.dls.common_component_kit.model.g gVar9 = new in.swiggy.dls.common_component_kit.model.g(-1, iE);
                                if (aVar != null) {
                                    strG = aVar.g();
                                } else {
                                    strG = null;
                                }
                                a0Var = a0Var3;
                                map = map3;
                                fVar = fVar8;
                                dVar2 = dVar3;
                                jVar = new in.swiggy.dls.common_component_kit.model.j(null, eVar2, strG, null, gVar9, null, null, Boolean.TRUE, 1001);
                            }
                            mutableLiveData = mutableLiveData3;
                            qVar = qVar4;
                            wVar = wVar2;
                            i6 = i14;
                        } else {
                            a0Var3 = a0Var2;
                        }
                        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar18 = fVar8;
                        a0Var = a0Var3;
                        map = map3;
                        fVar = fVar18;
                        dVar2 = dVar3;
                        jVar = null;
                        mutableLiveData = mutableLiveData3;
                        qVar = qVar4;
                        wVar = wVar2;
                        i6 = i14;
                    } else {
                        observableBoolean = observableBoolean3;
                        in.swiggy.android.commonsui.analytics.d dVar13 = dVar3;
                        z7 = z7;
                        fVar3 = fVar3;
                        dVar = dVar;
                        i7 = i7;
                        i3 = i3;
                        z4 = z12;
                        bVar = bVar4;
                        map = map3;
                        i2 = 0;
                        a0Var = null;
                        fVar = null;
                        i4 = 0;
                        z6 = false;
                        fVar2 = fVar2;
                        z5 = z5;
                        str = str;
                        z3 = z3;
                        j5 = j5;
                        i5 = 0;
                        p0Var = p0Var;
                        qVar2 = qVar2;
                        dVar2 = dVar13;
                        jVar = null;
                        sVar = sVar;
                        mutableLiveData = mutableLiveData3;
                        qVar = qVar4;
                        wVar = wVar2;
                        i6 = 0;
                    }
                } else {
                    j5 = j16;
                    observableBoolean3 = null;
                }
                if ((j5 & 788738) != 0) {
                    observableBoolean = observableBoolean3;
                    if (e0Var != null) {
                        eVar = e0Var.f46401k;
                    } else {
                        eVar = null;
                    }
                    j17 = j5 & 788482;
                    z4 = z12;
                    if (j17 != 0) {
                        if (eVar != null) {
                            observableField2 = eVar.f45955i;
                        } else {
                            observableField2 = null;
                        }
                        bVar = bVar4;
                        R(1, observableField2);
                        if (observableField2 != null) {
                            a0Var2 = (a0) observableField2.e();
                        } else {
                            a0Var2 = null;
                        }
                        if ((j5 & j3) != 0) {
                            fVar8 = null;
                            i2 = 0;
                            i5 = 0;
                            i14 = 0;
                            i4 = 0;
                        } else {
                            fVar8 = null;
                            i2 = 0;
                            i5 = 0;
                            i14 = 0;
                            i4 = 0;
                        }
                        if (a0Var2 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (j17 != 0) {
                            if (z6) {
                                j5 |= 137438953472L;
                            } else {
                                j5 |= 68719476736L;
                            }
                        }
                    } else {
                        bVar = bVar4;
                        a0Var2 = null;
                        fVar8 = null;
                        i2 = 0;
                        i5 = 0;
                        i14 = 0;
                        i4 = 0;
                        z6 = false;
                    }
                    if ((j5 & 786688) != 0) {
                        if (eVar != null) {
                            observableField = eVar.f45956j;
                        } else {
                            observableField = null;
                        }
                        a0Var3 = a0Var2;
                        R(8, observableField);
                        if (observableField != null) {
                            bVar5 = (in.swiggy.android.menu.category.b) observableField.e();
                        } else {
                            bVar5 = null;
                        }
                        if (bVar5 != null) {
                            aVar = bVar5.f55664c;
                            if (aVar != null) {
                                aVar = aVar;
                                fVar8 = fVar8;
                                map3 = map3;
                                dVar3 = dVar3;
                                eVar2 = null;
                            } else {
                                aVar = aVar;
                                fVar8 = fVar8;
                                map3 = map3;
                                dVar3 = dVar3;
                                eVar2 = null;
                            }
                            if (aVar != null) {
                                cVar2 = null;
                            } else {
                                cVar2 = null;
                            }
                            if (cVar2 != null) {
                                iE = cVar2.c();
                            } else {
                                iE = (int) in.swiggy.android.utils.k.e(30, bVar5.f55665d);
                            }
                            in.swiggy.dls.common_component_kit.model.g gVar10 = new in.swiggy.dls.common_component_kit.model.g(-1, iE);
                            if (aVar != null) {
                                strG = aVar.g();
                            } else {
                                strG = null;
                            }
                            a0Var = a0Var3;
                            map = map3;
                            fVar = fVar8;
                            dVar2 = dVar3;
                            jVar = new in.swiggy.dls.common_component_kit.model.j(null, eVar2, strG, null, gVar10, null, null, Boolean.TRUE, 1001);
                        }
                        mutableLiveData = mutableLiveData3;
                        qVar = qVar4;
                        wVar = wVar2;
                        i6 = i14;
                    } else {
                        a0Var3 = a0Var2;
                    }
                    in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar19 = fVar8;
                    a0Var = a0Var3;
                    map = map3;
                    fVar = fVar19;
                    dVar2 = dVar3;
                    jVar = null;
                    mutableLiveData = mutableLiveData3;
                    qVar = qVar4;
                    wVar = wVar2;
                    i6 = i14;
                } else {
                    observableBoolean = observableBoolean3;
                    in.swiggy.android.commonsui.analytics.d dVar14 = dVar3;
                    z7 = z7;
                    fVar3 = fVar3;
                    dVar = dVar;
                    i7 = i7;
                    i3 = i3;
                    z4 = z12;
                    bVar = bVar4;
                    map = map3;
                    i2 = 0;
                    a0Var = null;
                    fVar = null;
                    i4 = 0;
                    z6 = false;
                    fVar2 = fVar2;
                    z5 = z5;
                    str = str;
                    z3 = z3;
                    j5 = j5;
                    i5 = 0;
                    p0Var = p0Var;
                    qVar2 = qVar2;
                    dVar2 = dVar14;
                    jVar = null;
                    sVar = sVar;
                    mutableLiveData = mutableLiveData3;
                    qVar = qVar4;
                    wVar = wVar2;
                    i6 = 0;
                }
            } else {
                i3 = i13;
                sVar = sVar3;
                bVar4 = null;
            }
            z5 = false;
            i7 = 0;
            if ((j16 & 819200) != 0) {
                j5 = j16;
                if (e0Var != null) {
                    observableBoolean3 = e0Var.v2;
                } else {
                    observableBoolean3 = null;
                }
                R(15, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j5 & 788738) != 0) {
                    observableBoolean = observableBoolean3;
                    if (e0Var != null) {
                        eVar = e0Var.f46401k;
                    } else {
                        eVar = null;
                    }
                    j17 = j5 & 788482;
                    z4 = z12;
                    if (j17 != 0) {
                        if (eVar != null) {
                            observableField2 = eVar.f45955i;
                        } else {
                            observableField2 = null;
                        }
                        bVar = bVar4;
                        R(1, observableField2);
                        if (observableField2 != null) {
                            a0Var2 = (a0) observableField2.e();
                        } else {
                            a0Var2 = null;
                        }
                        if ((j5 & j3) != 0) {
                            fVar8 = null;
                            i2 = 0;
                            i5 = 0;
                            i14 = 0;
                            i4 = 0;
                        } else {
                            fVar8 = null;
                            i2 = 0;
                            i5 = 0;
                            i14 = 0;
                            i4 = 0;
                        }
                        if (a0Var2 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (j17 != 0) {
                            if (z6) {
                                j5 |= 137438953472L;
                            } else {
                                j5 |= 68719476736L;
                            }
                        }
                    } else {
                        bVar = bVar4;
                        a0Var2 = null;
                        fVar8 = null;
                        i2 = 0;
                        i5 = 0;
                        i14 = 0;
                        i4 = 0;
                        z6 = false;
                    }
                    if ((j5 & 786688) != 0) {
                        if (eVar != null) {
                            observableField = eVar.f45956j;
                        } else {
                            observableField = null;
                        }
                        a0Var3 = a0Var2;
                        R(8, observableField);
                        if (observableField != null) {
                            bVar5 = (in.swiggy.android.menu.category.b) observableField.e();
                        } else {
                            bVar5 = null;
                        }
                        if (bVar5 != null) {
                            aVar = bVar5.f55664c;
                            if (aVar != null) {
                                aVar = aVar;
                                fVar8 = fVar8;
                                map3 = map3;
                                dVar3 = dVar3;
                                eVar2 = null;
                            } else {
                                aVar = aVar;
                                fVar8 = fVar8;
                                map3 = map3;
                                dVar3 = dVar3;
                                eVar2 = null;
                            }
                            if (aVar != null) {
                                cVar2 = null;
                            } else {
                                cVar2 = null;
                            }
                            if (cVar2 != null) {
                                iE = cVar2.c();
                            } else {
                                iE = (int) in.swiggy.android.utils.k.e(30, bVar5.f55665d);
                            }
                            in.swiggy.dls.common_component_kit.model.g gVar11 = new in.swiggy.dls.common_component_kit.model.g(-1, iE);
                            if (aVar != null) {
                                strG = aVar.g();
                            } else {
                                strG = null;
                            }
                            a0Var = a0Var3;
                            map = map3;
                            fVar = fVar8;
                            dVar2 = dVar3;
                            jVar = new in.swiggy.dls.common_component_kit.model.j(null, eVar2, strG, null, gVar11, null, null, Boolean.TRUE, 1001);
                        }
                        mutableLiveData = mutableLiveData3;
                        qVar = qVar4;
                        wVar = wVar2;
                        i6 = i14;
                    } else {
                        a0Var3 = a0Var2;
                    }
                    in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar110 = fVar8;
                    a0Var = a0Var3;
                    map = map3;
                    fVar = fVar110;
                    dVar2 = dVar3;
                    jVar = null;
                    mutableLiveData = mutableLiveData3;
                    qVar = qVar4;
                    wVar = wVar2;
                    i6 = i14;
                } else {
                    observableBoolean = observableBoolean3;
                    in.swiggy.android.commonsui.analytics.d dVar15 = dVar3;
                    z7 = z7;
                    fVar3 = fVar3;
                    dVar = dVar;
                    i7 = i7;
                    i3 = i3;
                    z4 = z12;
                    bVar = bVar4;
                    map = map3;
                    i2 = 0;
                    a0Var = null;
                    fVar = null;
                    i4 = 0;
                    z6 = false;
                    fVar2 = fVar2;
                    z5 = z5;
                    str = str;
                    z3 = z3;
                    j5 = j5;
                    i5 = 0;
                    p0Var = p0Var;
                    qVar2 = qVar2;
                    dVar2 = dVar15;
                    jVar = null;
                    sVar = sVar;
                    mutableLiveData = mutableLiveData3;
                    qVar = qVar4;
                    wVar = wVar2;
                    i6 = 0;
                }
            } else {
                j5 = j16;
                observableBoolean3 = null;
            }
            if ((j5 & 788738) != 0) {
                observableBoolean = observableBoolean3;
                if (e0Var != null) {
                    eVar = e0Var.f46401k;
                } else {
                    eVar = null;
                }
                j17 = j5 & 788482;
                z4 = z12;
                if (j17 != 0) {
                    if (eVar != null) {
                        observableField2 = eVar.f45955i;
                    } else {
                        observableField2 = null;
                    }
                    bVar = bVar4;
                    R(1, observableField2);
                    if (observableField2 != null) {
                        a0Var2 = (a0) observableField2.e();
                    } else {
                        a0Var2 = null;
                    }
                    if ((j5 & j3) != 0) {
                        fVar8 = null;
                        i2 = 0;
                        i5 = 0;
                        i14 = 0;
                        i4 = 0;
                    } else {
                        fVar8 = null;
                        i2 = 0;
                        i5 = 0;
                        i14 = 0;
                        i4 = 0;
                    }
                    if (a0Var2 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (j17 != 0) {
                        if (z6) {
                            j5 |= 137438953472L;
                        } else {
                            j5 |= 68719476736L;
                        }
                    }
                } else {
                    bVar = bVar4;
                    a0Var2 = null;
                    fVar8 = null;
                    i2 = 0;
                    i5 = 0;
                    i14 = 0;
                    i4 = 0;
                    z6 = false;
                }
                if ((j5 & 786688) != 0) {
                    if (eVar != null) {
                        observableField = eVar.f45956j;
                    } else {
                        observableField = null;
                    }
                    a0Var3 = a0Var2;
                    R(8, observableField);
                    if (observableField != null) {
                        bVar5 = (in.swiggy.android.menu.category.b) observableField.e();
                    } else {
                        bVar5 = null;
                    }
                    if (bVar5 != null) {
                        aVar = bVar5.f55664c;
                        if (aVar != null) {
                            aVar = aVar;
                            fVar8 = fVar8;
                            map3 = map3;
                            dVar3 = dVar3;
                            eVar2 = null;
                        } else {
                            aVar = aVar;
                            fVar8 = fVar8;
                            map3 = map3;
                            dVar3 = dVar3;
                            eVar2 = null;
                        }
                        if (aVar != null) {
                            cVar2 = null;
                        } else {
                            cVar2 = null;
                        }
                        if (cVar2 != null) {
                            iE = cVar2.c();
                        } else {
                            iE = (int) in.swiggy.android.utils.k.e(30, bVar5.f55665d);
                        }
                        in.swiggy.dls.common_component_kit.model.g gVar12 = new in.swiggy.dls.common_component_kit.model.g(-1, iE);
                        if (aVar != null) {
                            strG = aVar.g();
                        } else {
                            strG = null;
                        }
                        a0Var = a0Var3;
                        map = map3;
                        fVar = fVar8;
                        dVar2 = dVar3;
                        jVar = new in.swiggy.dls.common_component_kit.model.j(null, eVar2, strG, null, gVar12, null, null, Boolean.TRUE, 1001);
                    }
                    mutableLiveData = mutableLiveData3;
                    qVar = qVar4;
                    wVar = wVar2;
                    i6 = i14;
                } else {
                    a0Var3 = a0Var2;
                }
                in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar111 = fVar8;
                a0Var = a0Var3;
                map = map3;
                fVar = fVar111;
                dVar2 = dVar3;
                jVar = null;
                mutableLiveData = mutableLiveData3;
                qVar = qVar4;
                wVar = wVar2;
                i6 = i14;
            } else {
                observableBoolean = observableBoolean3;
                in.swiggy.android.commonsui.analytics.d dVar16 = dVar3;
                z7 = z7;
                fVar3 = fVar3;
                dVar = dVar;
                i7 = i7;
                i3 = i3;
                z4 = z12;
                bVar = bVar4;
                map = map3;
                i2 = 0;
                a0Var = null;
                fVar = null;
                i4 = 0;
                z6 = false;
                fVar2 = fVar2;
                z5 = z5;
                str = str;
                z3 = z3;
                j5 = j5;
                i5 = 0;
                p0Var = p0Var;
                qVar2 = qVar2;
                dVar2 = dVar16;
                jVar = null;
                sVar = sVar;
                mutableLiveData = mutableLiveData3;
                qVar = qVar4;
                wVar = wVar2;
                i6 = 0;
            }
        } else {
            j3 = 786434;
            j4 = 819200;
            j5 = j2;
            dVar = null;
            i2 = 0;
            a0Var = null;
            fVar = null;
            i3 = 0;
            i4 = 0;
            dVar2 = null;
            jVar = null;
            i5 = 0;
            i6 = 0;
            str = null;
            wVar = null;
            fVar2 = null;
            qVar = null;
            z0Var = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            mutableLiveData = null;
            p0Var = null;
            qVar2 = null;
            observableBoolean = null;
            map = null;
            z6 = false;
            sVar = null;
            bVar = null;
            fVar3 = null;
            z7 = false;
            i7 = 0;
        }
        if ((j5 & FileUtils.ONE_TB) != 0) {
            qVar3 = qVar;
            MutableLiveData mutableLiveData9 = e0Var != null ? e0Var.G2 : mutableLiveData;
            str2 = str;
            O(0, mutableLiveData9);
            if (mutableLiveData9 != null) {
                z0Var = (z0) mutableLiveData9.getValue();
            }
            boolean z16 = z0Var != null;
            if ((j5 & 917505) != 0) {
                j15 = z16 ? j5 | 8388608 : j5 | 4194304;
            } else {
                j15 = j5;
            }
            if ((j15 & 1099512414209L) != 0) {
                j6 = z16 ? j15 | 8589934592L : j15 | 4294967296L;
                z = z16;
                z0Var2 = z0Var;
            } else {
                z = z16;
                z0Var2 = z0Var;
                j6 = j15;
            }
        } else {
            str2 = str;
            qVar3 = qVar;
            z0Var2 = z0Var;
            j6 = j5;
        }
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f fVarS3 = ((j6 & 35184372088832L) == 0 || p0Var == null) ? null : p0Var.S3();
        if ((j6 & 137438953472L) != 0) {
            ObservableBoolean observableBoolean5 = a0Var != null ? a0Var.f59511h : null;
            fVar4 = fVarS3;
            R(11, observableBoolean5);
            z8 = observableBoolean5 != null ? observableBoolean5.b : false;
            if ((j6 & 134217728) != 0 || dVar == null) {
                z9 = false;
            } else {
                z9 = dVar.f46818d;
            }
            if ((j6 & 8796093022208L) != 0 || dVar == null) {
                eVarA = null;
            } else {
                eVarA = dVar.a();
            }
            j7 = j6 & 823296;
            if (j7 != 0) {
                if (!z2) {
                    z9 = false;
                }
                if (j7 != 0) {
                    if (z9) {
                        j6 |= 2147483648L;
                    } else {
                        j6 |= FileUtils.ONE_GB;
                    }
                }
            } else {
                z9 = false;
            }
            j8 = j6 & 788482;
            if (j8 == 0) {
                i8 = 0;
            } else {
                if (!z6) {
                    z8 = false;
                }
                if (j8 != 0) {
                    if (z8) {
                        j14 = 549755813888L;
                    } else {
                        j14 = 274877906944L;
                    }
                    j6 |= j14;
                }
                if (z8) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
            }
            if ((j6 & 790528) != 0 || !z2) {
                eVarA = null;
            }
            if ((j6 & 787456) != 0) {
                if (!z3) {
                    fVar4 = null;
                }
                fVar5 = fVar4;
            } else {
                fVar5 = null;
            }
            if ((j6 & 8589934592L) == 0 && z0Var2 != null) {
                fVar6 = fVar5;
                in.swiggy.android.tejas.feature.scenefloatingwidget.model.b bVar7 = z0Var2.f46515d;
                ArrayList arrayListF = bVar7.a().f();
                if ((arrayListF != null && !arrayListF.isEmpty()) || ((strE = bVar7.a().e()) != null && strE.length() != 0)) {
                    z10 = true;
                }
                if ((j6 & 2147483648L) != 0) {
                    if (e0Var != null) {
                        observableBoolean2 = e0Var.v2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z4 = observableBoolean2.b;
                    }
                    z11 = !z4;
                } else {
                    z11 = false;
                }
                if ((j6 & 8388608) == 0) {
                    cVar = null;
                } else {
                    if (z0Var2 != null) {
                        mutableLiveData2 = z0Var2.f46520i;
                    } else {
                        mutableLiveData2 = null;
                    }
                    O(17, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        cVar = (in.swiggy.dls.do_component_kit.toptoolbarwidget.model.c) mutableLiveData2.getValue();
                    } else {
                        cVar = null;
                    }
                }
                if ((j6 & 917505) != 0 || !z) {
                    cVar = null;
                }
                j9 = j6 & 823296;
                if (j9 == 0) {
                    i9 = 0;
                } else {
                    if (!z9) {
                        z11 = false;
                    }
                    if (j9 != 0) {
                        if (z11) {
                            j13 = 34359738368L;
                        } else {
                            j13 = 17179869184L;
                        }
                        j6 |= j13;
                    }
                    if (z11) {
                        i9 = 0;
                    } else {
                        i9 = 8;
                    }
                }
                if ((j6 & 1099512414209L) != 0) {
                    if (!z) {
                        z10 = false;
                    }
                    if ((j6 & 786433) != 0) {
                        if (z10) {
                            j12 = 2097152;
                        } else {
                            j12 = FileUtils.ONE_MB;
                        }
                        j6 |= j12;
                    }
                    if ((j6 & 786433) != 0 || z10) {
                        i10 = 0;
                    } else {
                        i10 = 8;
                    }
                } else {
                    i10 = 0;
                    z10 = false;
                }
                j10 = j6 & 803329;
                if (j10 != 0) {
                    if (z5) {
                        z10 = true;
                    }
                    if (j10 != 0) {
                        if (z10) {
                            j11 = 33554432;
                        } else {
                            j11 = 16777216;
                        }
                        j6 |= j11;
                    }
                    doMenuMastheadView = this.y;
                    if (z10) {
                        resources = doMenuMastheadView.getResources();
                        i12 = in.swiggy.android.commonsui.ui.g.dimen_50dp;
                    } else {
                        resources = doMenuMastheadView.getResources();
                        i12 = in.swiggy.android.commonsui.ui.g.dimen_18dp;
                    }
                    dimension = resources.getDimension(i12);
                } else {
                    i10 = i10;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j6 & 786432) != 0) {
                    appBarLayout = this.w;
                    WeakHashMap weakHashMap = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
                    appBarLayout.getClass();
                    tag = appBarLayout.getTag(in.swiggy.dls.dodigitalmenu.c.tag_offset_listener);
                    if (tag instanceof com.google.android.material.appbar.f) {
                        fVar7 = (com.google.android.material.appbar.f) tag;
                    } else {
                        fVar7 = null;
                    }
                    if (fVar7 != null && (arrayList = appBarLayout.f21845h) != null) {
                        arrayList.remove(fVar7);
                    }
                    if (wVar != null) {
                        appBarLayout.a(wVar);
                        appBarLayout.setTag(in.swiggy.dls.dodigitalmenu.c.tag_offset_listener, wVar);
                    }
                    this.z.Z(e0Var);
                    in.swiggy.android.commonsui.bindingadapters.g.o0(this.F, fVar2);
                    u.B(this.F, dVar2);
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.F, map, true, false, null, null, 0, 0, null, false, null);
                }
                map2 = map;
                if ((j6 & 823296) != 0) {
                    kotlin.jvm.internal.m.d(this.x, i9);
                }
                if ((j6 & 790528) != 0) {
                    digitalMenuOfferPanelV3 = this.x;
                    WeakHashMap weakHashMap2 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
                    digitalMenuOfferPanelV3.getClass();
                    if (eVarA != null) {
                        digitalMenuOfferPanelV3.setDataModel(eVarA);
                    }
                }
                if ((j6 & 803329) != 0) {
                    kotlin.jvm.internal.m.j0(this.y, dimension);
                }
                if ((j6 & 786688) != 0) {
                    this.y.setDataModel2(jVar);
                }
                if ((j6 & j3) != 0) {
                    kotlin.jvm.internal.m.i0(this.A, i2);
                    kotlin.jvm.internal.m.j0(this.A, i5);
                    kotlin.jvm.internal.m.f0(this.A, i6);
                    kotlin.jvm.internal.m.e0(this.A, i4);
                    this.A.setDataModel(fVar);
                }
                if ((j6 & 788482) != 0) {
                    kotlin.jvm.internal.m.d(this.A, i8);
                }
                if ((j6 & 794624) != 0) {
                    DotIndicator dotIndicator = this.A;
                    dotIndicator.getClass();
                    dotIndicator.f(i3, false);
                }
                if ((j6 & 786436) != 0) {
                    com.bumptech.glide.d.y0(this.N, str2);
                }
                if ((j6 & 787456) != 0) {
                    this.D.setDataModel(fVar6);
                }
                if ((j6 & j4) != 0) {
                    linearLayout = this.E;
                    WeakHashMap weakHashMap3 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
                    linearLayout.getClass();
                    if (z4 || linearLayout.getVisibility() != 0 || linearLayout.getAlpha() != 1.0f) {
                        if (z4) {
                            i11 = 8;
                        } else {
                            i11 = 8;
                            if (linearLayout.getVisibility() != 8) {
                            }
                        }
                        linearLayout.animate().cancel();
                        if (z4) {
                            if (linearLayout.getVisibility() == i11) {
                                linearLayout.setVisibility(0);
                                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                linearLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                linearLayout.setTranslationY(-16.0f);
                            } else {
                                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            linearLayout.animate().alpha(1.0f).translationY(f2).setDuration(260L).setInterpolator(new androidx.interpolator.view.animation.b()).start();
                        } else {
                            linearLayout.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(-16.0f).setDuration(480L).setInterpolator(new androidx.interpolator.view.animation.a()).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(linearLayout, 9)).start();
                        }
                    }
                }
                if ((j6 & 786440) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.F, qVar3);
                }
                if ((j6 & 851968) != 0) {
                    boolean z17 = z7;
                    in.swiggy.android.commonsui.bindingadapters.g.q0(this.F, z17);
                    in.swiggy.android.mxn.bindingadapters.w.u(this.F, fVar3, z17);
                }
                if ((j6 & 803328) != 0) {
                    int i18 = i7;
                    kotlin.jvm.internal.m.d(this.G, i18);
                    kotlin.jvm.internal.m.d(this.H, i18);
                }
                if ((j6 & 802880) != 0) {
                    in.swiggy.dls.do_component_kit.toptoolbarwidget.model.b bVar8 = bVar;
                    this.G.setDataModel(bVar8);
                    this.H.setDataModel(bVar8);
                }
                if ((j6 & 786433) != 0) {
                    int i19 = i10;
                    kotlin.jvm.internal.m.d(this.I, i19);
                    kotlin.jvm.internal.m.d(this.J, i19);
                }
                if ((j6 & 917505) != 0) {
                    in.swiggy.dls.do_component_kit.toptoolbarwidget.model.c cVar3 = cVar;
                    this.I.setDataModel(cVar3);
                    this.J.setDataModel(cVar3);
                }
                if ((j6 & 786448) != 0) {
                    viewPager2 = this.L;
                    viewPager2.getClass();
                    map2.getClass();
                    if (qVar2 != null && !qVar2.isEmpty()) {
                        if (viewPager2.getAdapter() == null) {
                            bVar2 = null;
                            viewPager2.setAdapter(new in.swiggy.android.commonsui.ui.binding.b(map2, null, 8));
                            sVar2 = sVar;
                            viewPager2.f(new g0(1, sVar2));
                        } else {
                            sVar2 = sVar;
                            bVar2 = null;
                        }
                        adapter = viewPager2.getAdapter();
                        if (adapter instanceof in.swiggy.android.commonsui.ui.binding.b) {
                            bVar3 = (in.swiggy.android.commonsui.ui.binding.b) adapter;
                        } else {
                            bVar3 = bVar2;
                        }
                        if (bVar3 != null) {
                            bVar3.f32403f = false;
                        }
                        if (bVar3 != null) {
                            bVar3.f32404g = true;
                        }
                        if (bVar3 != null) {
                            bVar3.y(qVar2);
                        }
                        viewPager2.i(0, false);
                        if (sVar2 != null) {
                            sVar2.invoke(0);
                        }
                    }
                }
                this.z.h();
                this.B.h();
            }
            fVar6 = fVar5;
            z10 = false;
            if ((j6 & 2147483648L) != 0) {
                if (e0Var != null) {
                    observableBoolean2 = e0Var.v2;
                } else {
                    observableBoolean2 = observableBoolean;
                }
                R(15, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                }
                z11 = !z4;
            } else {
                z11 = false;
            }
            if ((j6 & 8388608) == 0) {
                cVar = null;
            } else {
                if (z0Var2 != null) {
                    mutableLiveData2 = z0Var2.f46520i;
                } else {
                    mutableLiveData2 = null;
                }
                O(17, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    cVar = (in.swiggy.dls.do_component_kit.toptoolbarwidget.model.c) mutableLiveData2.getValue();
                } else {
                    cVar = null;
                }
            }
            if ((j6 & 917505) != 0) {
                cVar = null;
            } else {
                cVar = null;
            }
            j9 = j6 & 823296;
            if (j9 == 0) {
                i9 = 0;
            } else {
                if (!z9) {
                    z11 = false;
                }
                if (j9 != 0) {
                    if (z11) {
                        j13 = 34359738368L;
                    } else {
                        j13 = 17179869184L;
                    }
                    j6 |= j13;
                }
                if (z11) {
                    i9 = 0;
                } else {
                    i9 = 8;
                }
            }
            if ((j6 & 1099512414209L) != 0) {
                if (!z) {
                    z10 = false;
                }
                if ((j6 & 786433) != 0) {
                    if (z10) {
                        j12 = 2097152;
                    } else {
                        j12 = FileUtils.ONE_MB;
                    }
                    j6 |= j12;
                }
                if ((j6 & 786433) != 0) {
                    i10 = 0;
                } else {
                    i10 = 0;
                }
            } else {
                i10 = 0;
                z10 = false;
            }
            j10 = j6 & 803329;
            if (j10 != 0) {
                if (z5) {
                    z10 = true;
                }
                if (j10 != 0) {
                    if (z10) {
                        j11 = 33554432;
                    } else {
                        j11 = 16777216;
                    }
                    j6 |= j11;
                }
                doMenuMastheadView = this.y;
                if (z10) {
                    resources = doMenuMastheadView.getResources();
                    i12 = in.swiggy.android.commonsui.ui.g.dimen_50dp;
                } else {
                    resources = doMenuMastheadView.getResources();
                    i12 = in.swiggy.android.commonsui.ui.g.dimen_18dp;
                }
                dimension = resources.getDimension(i12);
            } else {
                i10 = i10;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j6 & 786432) != 0) {
                appBarLayout = this.w;
                WeakHashMap weakHashMap4 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
                appBarLayout.getClass();
                tag = appBarLayout.getTag(in.swiggy.dls.dodigitalmenu.c.tag_offset_listener);
                if (tag instanceof com.google.android.material.appbar.f) {
                    fVar7 = (com.google.android.material.appbar.f) tag;
                } else {
                    fVar7 = null;
                }
                if (fVar7 != null) {
                    arrayList.remove(fVar7);
                }
                if (wVar != null) {
                    appBarLayout.a(wVar);
                    appBarLayout.setTag(in.swiggy.dls.dodigitalmenu.c.tag_offset_listener, wVar);
                }
                this.z.Z(e0Var);
                in.swiggy.android.commonsui.bindingadapters.g.o0(this.F, fVar2);
                u.B(this.F, dVar2);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.F, map, true, false, null, null, 0, 0, null, false, null);
            }
            map2 = map;
            if ((j6 & 823296) != 0) {
                kotlin.jvm.internal.m.d(this.x, i9);
            }
            if ((j6 & 790528) != 0) {
                digitalMenuOfferPanelV3 = this.x;
                WeakHashMap weakHashMap5 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
                digitalMenuOfferPanelV3.getClass();
                if (eVarA != null) {
                    digitalMenuOfferPanelV3.setDataModel(eVarA);
                }
            }
            if ((j6 & 803329) != 0) {
                kotlin.jvm.internal.m.j0(this.y, dimension);
            }
            if ((j6 & 786688) != 0) {
                this.y.setDataModel2(jVar);
            }
            if ((j6 & j3) != 0) {
                kotlin.jvm.internal.m.i0(this.A, i2);
                kotlin.jvm.internal.m.j0(this.A, i5);
                kotlin.jvm.internal.m.f0(this.A, i6);
                kotlin.jvm.internal.m.e0(this.A, i4);
                this.A.setDataModel(fVar);
            }
            if ((j6 & 788482) != 0) {
                kotlin.jvm.internal.m.d(this.A, i8);
            }
            if ((j6 & 794624) != 0) {
                DotIndicator dotIndicator2 = this.A;
                dotIndicator2.getClass();
                dotIndicator2.f(i3, false);
            }
            if ((j6 & 786436) != 0) {
                com.bumptech.glide.d.y0(this.N, str2);
            }
            if ((j6 & 787456) != 0) {
                this.D.setDataModel(fVar6);
            }
            if ((j6 & j4) != 0) {
                linearLayout = this.E;
                WeakHashMap weakHashMap6 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
                linearLayout.getClass();
                if (z4) {
                    if (z4) {
                        i11 = 8;
                        if (linearLayout.getVisibility() != 8) {
                        }
                    } else {
                        i11 = 8;
                    }
                    linearLayout.animate().cancel();
                    if (z4) {
                        if (linearLayout.getVisibility() == i11) {
                            linearLayout.setVisibility(0);
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            linearLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            linearLayout.setTranslationY(-16.0f);
                        } else {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        linearLayout.animate().alpha(1.0f).translationY(f2).setDuration(260L).setInterpolator(new androidx.interpolator.view.animation.b()).start();
                    } else {
                        linearLayout.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(-16.0f).setDuration(480L).setInterpolator(new androidx.interpolator.view.animation.a()).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(linearLayout, 9)).start();
                    }
                } else {
                    if (z4) {
                        i11 = 8;
                        if (linearLayout.getVisibility() != 8) {
                        }
                    } else {
                        i11 = 8;
                    }
                    linearLayout.animate().cancel();
                    if (z4) {
                        if (linearLayout.getVisibility() == i11) {
                            linearLayout.setVisibility(0);
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            linearLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            linearLayout.setTranslationY(-16.0f);
                        } else {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        linearLayout.animate().alpha(1.0f).translationY(f2).setDuration(260L).setInterpolator(new androidx.interpolator.view.animation.b()).start();
                    } else {
                        linearLayout.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(-16.0f).setDuration(480L).setInterpolator(new androidx.interpolator.view.animation.a()).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(linearLayout, 9)).start();
                    }
                }
            }
            if ((j6 & 786440) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.F, qVar3);
            }
            if ((j6 & 851968) != 0) {
                boolean z18 = z7;
                in.swiggy.android.commonsui.bindingadapters.g.q0(this.F, z18);
                in.swiggy.android.mxn.bindingadapters.w.u(this.F, fVar3, z18);
            }
            if ((j6 & 803328) != 0) {
                int i110 = i7;
                kotlin.jvm.internal.m.d(this.G, i110);
                kotlin.jvm.internal.m.d(this.H, i110);
            }
            if ((j6 & 802880) != 0) {
                in.swiggy.dls.do_component_kit.toptoolbarwidget.model.b bVar9 = bVar;
                this.G.setDataModel(bVar9);
                this.H.setDataModel(bVar9);
            }
            if ((j6 & 786433) != 0) {
                int i111 = i10;
                kotlin.jvm.internal.m.d(this.I, i111);
                kotlin.jvm.internal.m.d(this.J, i111);
            }
            if ((j6 & 917505) != 0) {
                in.swiggy.dls.do_component_kit.toptoolbarwidget.model.c cVar4 = cVar;
                this.I.setDataModel(cVar4);
                this.J.setDataModel(cVar4);
            }
            if ((j6 & 786448) != 0) {
                viewPager2 = this.L;
                viewPager2.getClass();
                map2.getClass();
                if (qVar2 != null) {
                    if (viewPager2.getAdapter() == null) {
                        bVar2 = null;
                        viewPager2.setAdapter(new in.swiggy.android.commonsui.ui.binding.b(map2, null, 8));
                        sVar2 = sVar;
                        viewPager2.f(new g0(1, sVar2));
                    } else {
                        sVar2 = sVar;
                        bVar2 = null;
                    }
                    adapter = viewPager2.getAdapter();
                    if (adapter instanceof in.swiggy.android.commonsui.ui.binding.b) {
                        bVar3 = (in.swiggy.android.commonsui.ui.binding.b) adapter;
                    } else {
                        bVar3 = bVar2;
                    }
                    if (bVar3 != null) {
                        bVar3.f32403f = false;
                    }
                    if (bVar3 != null) {
                        bVar3.f32404g = true;
                    }
                    if (bVar3 != null) {
                        bVar3.y(qVar2);
                    }
                    viewPager2.i(0, false);
                    if (sVar2 != null) {
                        sVar2.invoke(0);
                    }
                }
            }
            this.z.h();
            this.B.h();
        }
        fVar4 = fVarS3;
        if ((j6 & 134217728) != 0) {
            z9 = false;
        } else {
            z9 = false;
        }
        if ((j6 & 8796093022208L) != 0) {
            eVarA = null;
        } else {
            eVarA = null;
        }
        j7 = j6 & 823296;
        if (j7 != 0) {
            if (!z2) {
                z9 = false;
            }
            if (j7 != 0) {
                if (z9) {
                    j6 |= 2147483648L;
                } else {
                    j6 |= FileUtils.ONE_GB;
                }
            }
        } else {
            z9 = false;
        }
        j8 = j6 & 788482;
        if (j8 == 0) {
            i8 = 0;
        } else {
            if (!z6) {
                z8 = false;
            }
            if (j8 != 0) {
                if (z8) {
                    j14 = 549755813888L;
                } else {
                    j14 = 274877906944L;
                }
                j6 |= j14;
            }
            if (z8) {
                i8 = 0;
            } else {
                i8 = 8;
            }
        }
        if ((j6 & 790528) != 0) {
            eVarA = null;
        } else {
            eVarA = null;
        }
        if ((j6 & 787456) != 0) {
            if (!z3) {
                fVar4 = null;
            }
            fVar5 = fVar4;
        } else {
            fVar5 = null;
        }
        if ((j6 & 8589934592L) == 0) {
            fVar6 = fVar5;
            z10 = false;
        } else {
            fVar6 = fVar5;
            z10 = false;
        }
        if ((j6 & 2147483648L) != 0) {
            if (e0Var != null) {
                observableBoolean2 = e0Var.v2;
            } else {
                observableBoolean2 = observableBoolean;
            }
            R(15, observableBoolean2);
            if (observableBoolean2 != null) {
                z4 = observableBoolean2.b;
            }
            z11 = !z4;
        } else {
            z11 = false;
        }
        if ((j6 & 8388608) == 0) {
            cVar = null;
        } else {
            if (z0Var2 != null) {
                mutableLiveData2 = z0Var2.f46520i;
            } else {
                mutableLiveData2 = null;
            }
            O(17, mutableLiveData2);
            if (mutableLiveData2 != null) {
                cVar = (in.swiggy.dls.do_component_kit.toptoolbarwidget.model.c) mutableLiveData2.getValue();
            } else {
                cVar = null;
            }
        }
        if ((j6 & 917505) != 0) {
            cVar = null;
        } else {
            cVar = null;
        }
        j9 = j6 & 823296;
        if (j9 == 0) {
            i9 = 0;
        } else {
            if (!z9) {
                z11 = false;
            }
            if (j9 != 0) {
                if (z11) {
                    j13 = 34359738368L;
                } else {
                    j13 = 17179869184L;
                }
                j6 |= j13;
            }
            if (z11) {
                i9 = 0;
            } else {
                i9 = 8;
            }
        }
        if ((j6 & 1099512414209L) != 0) {
            if (!z) {
                z10 = false;
            }
            if ((j6 & 786433) != 0) {
                if (z10) {
                    j12 = 2097152;
                } else {
                    j12 = FileUtils.ONE_MB;
                }
                j6 |= j12;
            }
            if ((j6 & 786433) != 0) {
                i10 = 0;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
            z10 = false;
        }
        j10 = j6 & 803329;
        if (j10 != 0) {
            if (z5) {
                z10 = true;
            }
            if (j10 != 0) {
                if (z10) {
                    j11 = 33554432;
                } else {
                    j11 = 16777216;
                }
                j6 |= j11;
            }
            doMenuMastheadView = this.y;
            if (z10) {
                resources = doMenuMastheadView.getResources();
                i12 = in.swiggy.android.commonsui.ui.g.dimen_50dp;
            } else {
                resources = doMenuMastheadView.getResources();
                i12 = in.swiggy.android.commonsui.ui.g.dimen_18dp;
            }
            dimension = resources.getDimension(i12);
        } else {
            i10 = i10;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if ((j6 & 786432) != 0) {
            appBarLayout = this.w;
            WeakHashMap weakHashMap7 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
            appBarLayout.getClass();
            tag = appBarLayout.getTag(in.swiggy.dls.dodigitalmenu.c.tag_offset_listener);
            if (tag instanceof com.google.android.material.appbar.f) {
                fVar7 = (com.google.android.material.appbar.f) tag;
            } else {
                fVar7 = null;
            }
            if (fVar7 != null) {
                arrayList.remove(fVar7);
            }
            if (wVar != null) {
                appBarLayout.a(wVar);
                appBarLayout.setTag(in.swiggy.dls.dodigitalmenu.c.tag_offset_listener, wVar);
            }
            this.z.Z(e0Var);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.F, fVar2);
            u.B(this.F, dVar2);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.F, map, true, false, null, null, 0, 0, null, false, null);
        }
        map2 = map;
        if ((j6 & 823296) != 0) {
            kotlin.jvm.internal.m.d(this.x, i9);
        }
        if ((j6 & 790528) != 0) {
            digitalMenuOfferPanelV3 = this.x;
            WeakHashMap weakHashMap8 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
            digitalMenuOfferPanelV3.getClass();
            if (eVarA != null) {
                digitalMenuOfferPanelV3.setDataModel(eVarA);
            }
        }
        if ((j6 & 803329) != 0) {
            kotlin.jvm.internal.m.j0(this.y, dimension);
        }
        if ((j6 & 786688) != 0) {
            this.y.setDataModel2(jVar);
        }
        if ((j6 & j3) != 0) {
            kotlin.jvm.internal.m.i0(this.A, i2);
            kotlin.jvm.internal.m.j0(this.A, i5);
            kotlin.jvm.internal.m.f0(this.A, i6);
            kotlin.jvm.internal.m.e0(this.A, i4);
            this.A.setDataModel(fVar);
        }
        if ((j6 & 788482) != 0) {
            kotlin.jvm.internal.m.d(this.A, i8);
        }
        if ((j6 & 794624) != 0) {
            DotIndicator dotIndicator3 = this.A;
            dotIndicator3.getClass();
            dotIndicator3.f(i3, false);
        }
        if ((j6 & 786436) != 0) {
            com.bumptech.glide.d.y0(this.N, str2);
        }
        if ((j6 & 787456) != 0) {
            this.D.setDataModel(fVar6);
        }
        if ((j6 & j4) != 0) {
            linearLayout = this.E;
            WeakHashMap weakHashMap9 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
            linearLayout.getClass();
            if (z4) {
                if (z4) {
                    i11 = 8;
                    if (linearLayout.getVisibility() != 8) {
                    }
                } else {
                    i11 = 8;
                }
                linearLayout.animate().cancel();
                if (z4) {
                    if (linearLayout.getVisibility() == i11) {
                        linearLayout.setVisibility(0);
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        linearLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        linearLayout.setTranslationY(-16.0f);
                    } else {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    linearLayout.animate().alpha(1.0f).translationY(f2).setDuration(260L).setInterpolator(new androidx.interpolator.view.animation.b()).start();
                } else {
                    linearLayout.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(-16.0f).setDuration(480L).setInterpolator(new androidx.interpolator.view.animation.a()).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(linearLayout, 9)).start();
                }
            } else {
                if (z4) {
                    i11 = 8;
                    if (linearLayout.getVisibility() != 8) {
                    }
                } else {
                    i11 = 8;
                }
                linearLayout.animate().cancel();
                if (z4) {
                    if (linearLayout.getVisibility() == i11) {
                        linearLayout.setVisibility(0);
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        linearLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        linearLayout.setTranslationY(-16.0f);
                    } else {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    linearLayout.animate().alpha(1.0f).translationY(f2).setDuration(260L).setInterpolator(new androidx.interpolator.view.animation.b()).start();
                } else {
                    linearLayout.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(-16.0f).setDuration(480L).setInterpolator(new androidx.interpolator.view.animation.a()).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(linearLayout, 9)).start();
                }
            }
        }
        if ((j6 & 786440) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.F, qVar3);
        }
        if ((j6 & 851968) != 0) {
            boolean z19 = z7;
            in.swiggy.android.commonsui.bindingadapters.g.q0(this.F, z19);
            in.swiggy.android.mxn.bindingadapters.w.u(this.F, fVar3, z19);
        }
        if ((j6 & 803328) != 0) {
            int i112 = i7;
            kotlin.jvm.internal.m.d(this.G, i112);
            kotlin.jvm.internal.m.d(this.H, i112);
        }
        if ((j6 & 802880) != 0) {
            in.swiggy.dls.do_component_kit.toptoolbarwidget.model.b bVar10 = bVar;
            this.G.setDataModel(bVar10);
            this.H.setDataModel(bVar10);
        }
        if ((j6 & 786433) != 0) {
            int i113 = i10;
            kotlin.jvm.internal.m.d(this.I, i113);
            kotlin.jvm.internal.m.d(this.J, i113);
        }
        if ((j6 & 917505) != 0) {
            in.swiggy.dls.do_component_kit.toptoolbarwidget.model.c cVar5 = cVar;
            this.I.setDataModel(cVar5);
            this.J.setDataModel(cVar5);
        }
        if ((j6 & 786448) != 0) {
            viewPager2 = this.L;
            viewPager2.getClass();
            map2.getClass();
            if (qVar2 != null) {
                if (viewPager2.getAdapter() == null) {
                    bVar2 = null;
                    viewPager2.setAdapter(new in.swiggy.android.commonsui.ui.binding.b(map2, null, 8));
                    sVar2 = sVar;
                    viewPager2.f(new g0(1, sVar2));
                } else {
                    sVar2 = sVar;
                    bVar2 = null;
                }
                adapter = viewPager2.getAdapter();
                if (adapter instanceof in.swiggy.android.commonsui.ui.binding.b) {
                    bVar3 = (in.swiggy.android.commonsui.ui.binding.b) adapter;
                } else {
                    bVar3 = bVar2;
                }
                if (bVar3 != null) {
                    bVar3.f32403f = false;
                }
                if (bVar3 != null) {
                    bVar3.f32404g = true;
                }
                if (bVar3 != null) {
                    bVar3.y(qVar2);
                }
                viewPager2.i(0, false);
                if (sVar2 != null) {
                    sVar2.invoke(0);
                }
            }
        }
        this.z.h();
        this.B.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.O != 0) {
                    return true;
                }
                return this.z.p() || this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = 524288L;
        }
        this.z.t();
        this.B.t();
        C();
    }
}
