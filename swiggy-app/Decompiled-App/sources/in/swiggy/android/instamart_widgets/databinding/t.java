package in.swiggy.android.instamart_widgets.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.InventoryStatus;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.PassPrice;
import in.swiggy.dls.im.componentkit.items.a0;
import in.swiggy.dls.im.componentkit.items.o0;
import kotlin.Unit;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends z implements in.swiggy.android.instamart_widgets.generated.callback.a {
    public static final SparseIntArray P;
    public final ImageCard A;
    public final DlsStrikethroughTextView B;
    public final FrameLayout C;
    public final MaxSaverPriceV2 D;
    public final DlsTextView E;
    public final LinearLayout F;
    public final PassPrice G;
    public final DlsTextView H;
    public final DlsTextView I;
    public final DlsStrikethroughTextView J;
    public in.swiggy.android.instamart_widgets.quantityvariant.e K;
    public final ConstraintLayout L;
    public final ImageView M;
    public final in.swiggy.android.imshoppinglist.shoppingListV2.popup.g N;
    public long O;
    public final DlsStrikethroughTextView w;
    public final DlsTextView x;
    public final View y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.dotted_line, 16);
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.priceLeft, 17);
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.priceBottom, 18);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = z.x(gVar, view, 19, null, P);
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[9];
        DlsTextView dlsTextView = (DlsTextView) objArrX[15];
        View view2 = (View) objArrX[16];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[8];
        ImageCard imageCard = (ImageCard) objArrX[3];
        DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) objArrX[11];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        MaxSaverPriceV2 maxSaverPriceV2 = (MaxSaverPriceV2) objArrX[13];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[7];
        LinearLayout linearLayout = (LinearLayout) objArrX[6];
        PassPrice passPrice = (PassPrice) objArrX[14];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[10];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[5];
        DlsStrikethroughTextView dlsStrikethroughTextView3 = (DlsStrikethroughTextView) objArrX[12];
        this.w = dlsStrikethroughTextView;
        this.x = dlsTextView;
        this.y = view2;
        this.z = dlsTextView2;
        this.A = imageCard;
        this.B = dlsStrikethroughTextView2;
        this.C = frameLayout;
        this.D = maxSaverPriceV2;
        this.E = dlsTextView3;
        this.F = linearLayout;
        this.G = passPrice;
        this.H = dlsTextView4;
        this.I = dlsTextView5;
        this.J = dlsStrikethroughTextView3;
        this.O = -1L;
        dlsStrikethroughTextView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        imageCard.setTag(null);
        dlsStrikethroughTextView2.setTag(null);
        frameLayout.setTag(null);
        maxSaverPriceV2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        this.L = constraintLayout;
        constraintLayout.setTag(null);
        ImageView imageView = (ImageView) objArrX[4];
        this.M = imageView;
        imageView.setTag(null);
        dlsTextView3.setTag(null);
        linearLayout.setTag(null);
        passPrice.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        dlsStrikethroughTextView3.setTag(null);
        K(view);
        this.N = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, 6);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.K = (in.swiggy.android.instamart_widgets.quantityvariant.e) obj;
        synchronized (this) {
            this.O |= 8192;
        }
        c(225);
        C();
        return true;
    }

    @Override // in.swiggy.android.instamart_widgets.generated.callback.a
    public final Unit a() {
        in.swiggy.android.instamart_widgets.quantityvariant.e eVar = this.K;
        if (eVar == null) {
            return null;
        }
        in.swiggy.android.tejas.commons.feature.g gVar = eVar.f54871a;
        if ((gVar.getInventoryStatus() != InventoryStatus.INVENTORY_STATUS_SOLD_OUT && gVar.getInventoryStatus() != InventoryStatus.INVENTORY_STATUS_IN_STOCK) || eVar.f54878i.b) {
            return null;
        }
        eVar.f54877h.invoke(eVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:153:0x02b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:156:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:164:0x02da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:167:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:170:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:173:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:176:0x0302 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x0304  */
    /* JADX WARN: Code duplicated, block: B:179:0x0309  */
    /* JADX WARN: Code duplicated, block: B:182:0x0313  */
    /* JADX WARN: Code duplicated, block: B:183:0x031a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0321  */
    /* JADX WARN: Code duplicated, block: B:188:0x0329 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x032b  */
    /* JADX WARN: Code duplicated, block: B:190:0x032e  */
    /* JADX WARN: Code duplicated, block: B:193:0x0337  */
    /* JADX WARN: Code duplicated, block: B:194:0x033e  */
    /* JADX WARN: Code duplicated, block: B:197:0x0346 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x0348  */
    /* JADX WARN: Code duplicated, block: B:200:0x034d  */
    /* JADX WARN: Code duplicated, block: B:203:0x0357  */
    /* JADX WARN: Code duplicated, block: B:204:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:244:0x04a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:245:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:247:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:250:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:253:0x04be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:254:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:256:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:258:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:259:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:261:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:307:0x057c  */
    /* JADX WARN: Code duplicated, block: B:309:0x0580  */
    /* JADX WARN: Code duplicated, block: B:311:0x058c  */
    /* JADX WARN: Code duplicated, block: B:313:0x0593  */
    /* JADX WARN: Code duplicated, block: B:314:0x0598  */
    /* JADX WARN: Code duplicated, block: B:317:0x05a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:318:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:319:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:320:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:323:0x05bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:325:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:327:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:330:0x05d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:331:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:332:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:334:0x05df  */
    /* JADX WARN: Code duplicated, block: B:337:0x05eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:338:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:340:0x05f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:341:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:342:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:343:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:346:0x0601  */
    /* JADX WARN: Code duplicated, block: B:348:0x0605  */
    /* JADX WARN: Code duplicated, block: B:350:0x060b  */
    /* JADX WARN: Code duplicated, block: B:352:0x0610  */
    /* JADX WARN: Code duplicated, block: B:353:0x0613  */
    /* JADX WARN: Code duplicated, block: B:355:0x0617 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:356:0x0619  */
    /* JADX WARN: Code duplicated, block: B:358:0x061f  */
    /* JADX WARN: Code duplicated, block: B:361:0x0626  */
    /* JADX WARN: Code duplicated, block: B:362:0x0629  */
    /* JADX WARN: Code duplicated, block: B:365:0x0638 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:366:0x063a  */
    /* JADX WARN: Code duplicated, block: B:367:0x0644  */
    /* JADX WARN: Code duplicated, block: B:369:0x064a  */
    /* JADX WARN: Code duplicated, block: B:371:0x0650 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:372:0x0652  */
    /* JADX WARN: Code duplicated, block: B:373:0x0655  */
    /* JADX WARN: Code duplicated, block: B:376:0x065a  */
    /* JADX WARN: Code duplicated, block: B:377:0x065d  */
    /* JADX WARN: Code duplicated, block: B:381:0x0669 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:383:0x066c  */
    /* JADX WARN: Code duplicated, block: B:384:0x066f  */
    /* JADX WARN: Code duplicated, block: B:387:0x0677 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:388:0x0679  */
    /* JADX WARN: Code duplicated, block: B:390:0x067e  */
    /* JADX WARN: Code duplicated, block: B:393:0x0686  */
    /* JADX WARN: Code duplicated, block: B:395:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:398:0x0707  */
    /* JADX WARN: Code duplicated, block: B:401:0x071e  */
    /* JADX WARN: Code duplicated, block: B:404:0x072b  */
    /* JADX WARN: Code duplicated, block: B:407:0x0738  */
    /* JADX WARN: Code duplicated, block: B:410:0x074a  */
    /* JADX WARN: Code duplicated, block: B:413:0x0759  */
    /* JADX WARN: Code duplicated, block: B:416:0x0775  */
    /* JADX WARN: Code duplicated, block: B:419:0x0782  */
    /* JADX WARN: Code duplicated, block: B:422:0x078f  */
    /* JADX WARN: Code duplicated, block: B:425:0x079c  */
    /* JADX WARN: Code duplicated, block: B:428:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:431:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:434:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:441:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        float f3;
        float f4;
        float f5;
        in.swiggy.android.dls.imageloading.h hVar;
        String str;
        a0 a0Var;
        String str2;
        String str3;
        TextColor textColor;
        String str4;
        ObservableField observableField;
        TextColor textColor2;
        String str5;
        o0 o0Var;
        TextColor textColor3;
        long j6;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        String str6;
        String str7;
        boolean z6;
        String str8;
        o0 o0Var2;
        int i10;
        int i11;
        boolean z7;
        boolean z8;
        boolean z9;
        int i12;
        float f6;
        o0 o0Var3;
        boolean z10;
        boolean z11;
        String str9;
        String str10;
        boolean zEquals;
        boolean z12;
        boolean z13;
        boolean z14;
        long j7;
        long j8;
        boolean z15;
        boolean z16;
        int i13;
        int i14;
        long j9;
        int i15;
        String str11;
        String str12;
        int i16;
        long j10;
        int i17;
        boolean z17;
        long j11;
        boolean z18;
        boolean z19;
        Integer num;
        o0 o0Var4;
        long j12;
        Integer num2;
        ObservableField observableField2;
        boolean zG;
        long j13;
        String str13;
        float f7;
        float f8;
        a0 a0Var2;
        String str14;
        String str15;
        String str16;
        String str17;
        String subtext;
        in.swiggy.android.dls.imageloading.h hVar2;
        int i18;
        int i19;
        boolean z20;
        int i20;
        int i21;
        int i22;
        int iF;
        ObservableField observableField3;
        long j14;
        boolean z21;
        int i23;
        boolean z22;
        o0 o0Var5;
        float fD;
        long j15;
        boolean z23;
        boolean z24;
        long j16;
        TextColor textColor4;
        TextColor textColor5;
        int iF2;
        TextColor textColor6;
        TextColor textColor7;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        Float f9;
        ObservableField observableField7;
        Integer num3;
        ObservableField observableField8;
        ObservableField observableField9;
        float f10;
        a0 a0VarA;
        in.swiggy.android.dls.imageloading.e eVar;
        String str18;
        String str19;
        in.swiggy.android.tejas.commons.feature.g gVar;
        int iMax;
        int i24;
        int i25;
        boolean z25;
        int i26;
        int i27;
        String text;
        String str20;
        synchronized (this) {
            j2 = this.O;
            this.O = 0L;
        }
        in.swiggy.android.instamart_widgets.quantityvariant.e eVar2 = this.K;
        long j17 = 32767 & j2;
        float fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Integer num4 = null;
        if (j17 != 0) {
            if ((j2 & 24577) == 0) {
                str13 = null;
            } else {
                ObservableField observableField10 = eVar2 != null ? eVar2.D : null;
                R(0, observableField10);
                if (observableField10 != null) {
                    str13 = (String) observableField10.e();
                } else {
                    str13 = null;
                }
            }
            long j18 = j2 & 24576;
            if (j18 != 0) {
                if (eVar2 != null) {
                    i25 = eVar2.u;
                    j3 = 25600;
                    z25 = eVar2.o;
                    f10 = eVar2.f54882m;
                    j4 = 25088;
                    i26 = eVar2.w;
                    gVar = eVar2.f54871a;
                    j5 = 24832;
                    ObservableField observableField11 = eVar2.B;
                    in.swiggy.android.mvvm.services.k kVar = eVar2.f54874e;
                    int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp);
                    int iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_88dp);
                    int iN3 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp);
                    in.swiggy.android.instamart_widgets_kit.multivariant.c cVar = eVar2.f54875f;
                    int i28 = (cVar.f55042i * iN) + iN3;
                    int i29 = eVar2.A;
                    int iMin = Math.min(i28, i29);
                    if (eVar2.r == 8 && !cVar.b) {
                        i29 = iMin;
                    }
                    if (eVar2.q == 0) {
                        Integer num5 = (Integer) observableField11.b;
                        int iIntValue = (num5 != null ? num5.intValue() : 0) + iN3;
                        if (iIntValue > i29) {
                            i29 = iIntValue;
                        } else {
                            observableField11.f(Integer.valueOf(i29 - iN3));
                        }
                    }
                    iMax = Math.max(i29, iN2);
                    i24 = eVar2.C;
                    a0VarA = eVar2.a();
                    eVar = eVar2.f54879j;
                    str18 = eVar2.f54881l;
                    str19 = eVar2.f54880k;
                    i27 = eVar2.q;
                } else {
                    j3 = 25600;
                    j4 = 25088;
                    j5 = 24832;
                    f10 = 0.0f;
                    a0VarA = null;
                    eVar = null;
                    str18 = null;
                    str19 = null;
                    gVar = null;
                    iMax = 0;
                    i24 = 0;
                    i25 = 0;
                    z25 = false;
                    i26 = 0;
                    i27 = 0;
                }
                if (gVar != null) {
                    subtext = gVar.getSubtext();
                    text = gVar.getText();
                } else {
                    text = null;
                    subtext = null;
                }
                i22 = iMax;
                if (eVar != null) {
                    hVar2 = eVar.b;
                    str20 = eVar.f45173a;
                } else {
                    hVar2 = null;
                    str20 = null;
                }
                boolean z26 = i27 == 0;
                if (j18 != 0) {
                    j2 |= z26 ? 65536L : 32768L;
                }
                DlsTextView dlsTextView = this.I;
                float dimension = z26 ? dlsTextView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_12dp) : dlsTextView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                str16 = str19;
                str14 = str20;
                i18 = i24;
                a0 a0Var3 = a0VarA;
                f7 = dimension;
                j2 = j2;
                i21 = i27;
                str17 = text;
                i20 = i26;
                f8 = f10;
                z20 = z25;
                i19 = i25;
                str15 = str18;
                a0Var2 = a0Var3;
            } else {
                j3 = 25600;
                j4 = 25088;
                j5 = 24832;
                f7 = 0.0f;
                f8 = 0.0f;
                a0Var2 = null;
                str14 = null;
                str15 = null;
                str16 = null;
                str17 = null;
                subtext = null;
                hVar2 = null;
                i18 = 0;
                i19 = 0;
                z20 = false;
                i20 = 0;
                i21 = 0;
                i22 = 0;
            }
            long j19 = j2;
            if ((j2 & 24578) != 0) {
                ObservableField observableField12 = eVar2 != null ? eVar2.B : null;
                R(1, observableField12);
                iF = z.F(observableField12 != null ? (Integer) observableField12.e() : null);
            } else {
                iF = 0;
            }
            long j20 = j19 & 24640;
            if (j20 != 0) {
                if (eVar2 != null) {
                    boolean z27 = eVar2.v;
                    i23 = eVar2.r;
                    observableField9 = eVar2.t;
                    z22 = z27;
                } else {
                    observableField9 = null;
                    i23 = 0;
                    z22 = false;
                }
                R(6, observableField9);
                if (j20 != 0) {
                    j19 = z22 ? j19 | 67108864 : j19 | 33554432;
                }
                boolean z28 = i23 != 0;
                if ((j19 & 24640) != 0) {
                    j19 = z28 ? j19 | 274877906944L : j19 | 137438953472L;
                }
                if (observableField9 != null) {
                    observableField3 = observableField9;
                    long j21 = j19;
                    z21 = z28;
                    o0Var5 = (o0) observableField9.e();
                    j14 = j21;
                } else {
                    observableField3 = observableField9;
                    long j22 = j19;
                    z21 = z28;
                    o0Var5 = null;
                    j14 = j22;
                }
            } else {
                iF = iF;
                observableField3 = null;
                j14 = j19;
                z21 = false;
                i23 = 0;
                z22 = false;
                o0Var5 = null;
            }
            if ((j14 & 24580) != 0) {
                ObservableField observableField13 = eVar2 != null ? eVar2.H : null;
                R(2, observableField13);
                fD = z.D(observableField13 != null ? (Float) observableField13.e() : null);
            } else {
                fD = 0.0f;
            }
            long j23 = j14 & 24712;
            float f11 = fD;
            if (j23 != 0) {
                ObservableField observableField14 = eVar2 != null ? eVar2.E : null;
                R(3, observableField14);
                boolean zG2 = z.G(observableField14 != null ? (Boolean) observableField14.e() : null);
                if (j23 != 0) {
                    j14 = zG2 ? j14 | 4194304 : j14 | 2097152;
                }
                long j24 = j14;
                z23 = zG2;
                j15 = j24;
            } else {
                j15 = j14;
                z23 = false;
            }
            long j25 = j15 & 24656;
            long j26 = j15;
            if (j25 != 0) {
                ObservableBoolean observableBoolean = eVar2 != null ? eVar2.L : null;
                R(4, observableBoolean);
                boolean z29 = observableBoolean != null ? observableBoolean.b : false;
                if (j25 != 0) {
                    j26 |= z29 ? 16777216L : 8388608L;
                }
                z24 = z29;
                j15 = j26;
            } else {
                z24 = false;
            }
            if ((j15 & 24608) != 0) {
                j16 = j15;
                ObservableField observableField15 = eVar2 != null ? eVar2.K : null;
                R(5, observableField15);
                if (observableField15 != null) {
                    textColor4 = (TextColor) observableField15.e();
                }
                if ((j16 & j5) != 0) {
                    if (eVar2 != null) {
                        observableField8 = eVar2.z;
                    } else {
                        observableField8 = null;
                    }
                    R(8, observableField8);
                    if (observableField8 != null) {
                        textColor5 = (TextColor) observableField8.e();
                    }
                    if ((j16 & j4) != 0) {
                        if (eVar2 != null) {
                            observableField7 = eVar2.p;
                        } else {
                            observableField7 = null;
                        }
                        R(9, observableField7);
                        if (observableField7 != null) {
                            num3 = (Integer) observableField7.e();
                        } else {
                            num3 = null;
                        }
                        iF2 = z.F(num3);
                    } else {
                        iF2 = 0;
                    }
                    if ((j16 & j3) == 0) {
                        if (eVar2 != null) {
                            observableField6 = eVar2.n;
                        } else {
                            observableField6 = null;
                        }
                        R(10, observableField6);
                        if (observableField6 != null) {
                            f9 = (Float) observableField6.e();
                        } else {
                            f9 = null;
                        }
                        fD2 = z.D(f9);
                    }
                    if ((j16 & 26624) == 0) {
                        textColor6 = null;
                    } else {
                        if (eVar2 != null) {
                            observableField5 = eVar2.F;
                        } else {
                            observableField5 = null;
                        }
                        R(11, observableField5);
                        if (observableField5 != null) {
                            textColor6 = (TextColor) observableField5.e();
                        } else {
                            textColor6 = null;
                        }
                    }
                    if ((j16 & 28672) != 0) {
                        if (eVar2 != null) {
                            observableField4 = eVar2.y;
                        } else {
                            observableField4 = null;
                        }
                        textColor7 = textColor6;
                        R(12, observableField4);
                        if (observableField4 != null) {
                            String str21 = (String) observableField4.e();
                            int i30 = i22;
                            str4 = str13;
                            i3 = i30;
                            i2 = i20;
                            str3 = str17;
                            f5 = f11;
                            f3 = f7;
                            i9 = i23;
                            z2 = z22;
                            i7 = iF2;
                            i8 = iF;
                            str7 = str16;
                            i5 = i18;
                            hVar = hVar2;
                            observableField = observableField3;
                            o0 o0Var6 = o0Var5;
                            str5 = str21;
                            z = z20;
                            a0Var = a0Var2;
                            str = subtext;
                            textColor = textColor7;
                            float f12 = f8;
                            str2 = str14;
                            i4 = i21;
                            str6 = str15;
                            z3 = z24;
                            o0Var = o0Var6;
                            float f13 = fD2;
                            i6 = i19;
                            f2 = f12;
                            f4 = f13;
                            long j27 = j16;
                            textColor3 = textColor4;
                            z5 = z23;
                            j6 = j27;
                            z4 = z21;
                            textColor2 = textColor5;
                        }
                    } else {
                        textColor7 = textColor6;
                    }
                    int i31 = i22;
                    str4 = str13;
                    i3 = i31;
                    z = z20;
                    i2 = i20;
                    str3 = str17;
                    f5 = f11;
                    f3 = f7;
                    a0Var = a0Var2;
                    str = subtext;
                    i9 = i23;
                    z2 = z22;
                    i7 = iF2;
                    textColor = textColor7;
                    i8 = iF;
                    str7 = str16;
                    i5 = i18;
                    hVar = hVar2;
                    observableField = observableField3;
                    float f14 = f8;
                    str2 = str14;
                    i4 = i21;
                    str6 = str15;
                    z3 = z24;
                    o0Var = o0Var5;
                    str5 = null;
                    float f15 = fD2;
                    i6 = i19;
                    f2 = f14;
                    f4 = f15;
                    long j28 = j16;
                    textColor3 = textColor4;
                    z5 = z23;
                    j6 = j28;
                    z4 = z21;
                    textColor2 = textColor5;
                } else {
                    textColor4 = textColor4;
                }
                textColor5 = null;
                if ((j16 & j4) != 0) {
                    if (eVar2 != null) {
                        observableField7 = eVar2.p;
                    } else {
                        observableField7 = null;
                    }
                    R(9, observableField7);
                    if (observableField7 != null) {
                        num3 = (Integer) observableField7.e();
                    } else {
                        num3 = null;
                    }
                    iF2 = z.F(num3);
                } else {
                    iF2 = 0;
                }
                if ((j16 & j3) == 0) {
                    if (eVar2 != null) {
                        observableField6 = eVar2.n;
                    } else {
                        observableField6 = null;
                    }
                    R(10, observableField6);
                    if (observableField6 != null) {
                        f9 = (Float) observableField6.e();
                    } else {
                        f9 = null;
                    }
                    fD2 = z.D(f9);
                }
                if ((j16 & 26624) == 0) {
                    textColor6 = null;
                } else {
                    if (eVar2 != null) {
                        observableField5 = eVar2.F;
                    } else {
                        observableField5 = null;
                    }
                    R(11, observableField5);
                    if (observableField5 != null) {
                        textColor6 = (TextColor) observableField5.e();
                    } else {
                        textColor6 = null;
                    }
                }
                if ((j16 & 28672) != 0) {
                    if (eVar2 != null) {
                        observableField4 = eVar2.y;
                    } else {
                        observableField4 = null;
                    }
                    textColor7 = textColor6;
                    R(12, observableField4);
                    if (observableField4 != null) {
                        String str22 = (String) observableField4.e();
                        int i32 = i22;
                        str4 = str13;
                        i3 = i32;
                        i2 = i20;
                        str3 = str17;
                        f5 = f11;
                        f3 = f7;
                        i9 = i23;
                        z2 = z22;
                        i7 = iF2;
                        i8 = iF;
                        str7 = str16;
                        i5 = i18;
                        hVar = hVar2;
                        observableField = observableField3;
                        o0 o0Var7 = o0Var5;
                        str5 = str22;
                        z = z20;
                        a0Var = a0Var2;
                        str = subtext;
                        textColor = textColor7;
                        float f16 = f8;
                        str2 = str14;
                        i4 = i21;
                        str6 = str15;
                        z3 = z24;
                        o0Var = o0Var7;
                        float f17 = fD2;
                        i6 = i19;
                        f2 = f16;
                        f4 = f17;
                        long j29 = j16;
                        textColor3 = textColor4;
                        z5 = z23;
                        j6 = j29;
                        z4 = z21;
                        textColor2 = textColor5;
                    }
                } else {
                    textColor7 = textColor6;
                }
                int i33 = i22;
                str4 = str13;
                i3 = i33;
                z = z20;
                i2 = i20;
                str3 = str17;
                f5 = f11;
                f3 = f7;
                a0Var = a0Var2;
                str = subtext;
                i9 = i23;
                z2 = z22;
                i7 = iF2;
                textColor = textColor7;
                i8 = iF;
                str7 = str16;
                i5 = i18;
                hVar = hVar2;
                observableField = observableField3;
                float f18 = f8;
                str2 = str14;
                i4 = i21;
                str6 = str15;
                z3 = z24;
                o0Var = o0Var5;
                str5 = null;
                float f19 = fD2;
                i6 = i19;
                f2 = f18;
                f4 = f19;
                long j210 = j16;
                textColor3 = textColor4;
                z5 = z23;
                j6 = j210;
                z4 = z21;
                textColor2 = textColor5;
            } else {
                j16 = j15;
            }
            textColor4 = null;
            if ((j16 & j5) != 0) {
                if (eVar2 != null) {
                    observableField8 = eVar2.z;
                } else {
                    observableField8 = null;
                }
                R(8, observableField8);
                if (observableField8 != null) {
                    textColor5 = (TextColor) observableField8.e();
                }
                if ((j16 & j4) != 0) {
                    if (eVar2 != null) {
                        observableField7 = eVar2.p;
                    } else {
                        observableField7 = null;
                    }
                    R(9, observableField7);
                    if (observableField7 != null) {
                        num3 = (Integer) observableField7.e();
                    } else {
                        num3 = null;
                    }
                    iF2 = z.F(num3);
                } else {
                    iF2 = 0;
                }
                if ((j16 & j3) == 0) {
                    if (eVar2 != null) {
                        observableField6 = eVar2.n;
                    } else {
                        observableField6 = null;
                    }
                    R(10, observableField6);
                    if (observableField6 != null) {
                        f9 = (Float) observableField6.e();
                    } else {
                        f9 = null;
                    }
                    fD2 = z.D(f9);
                }
                if ((j16 & 26624) == 0) {
                    textColor6 = null;
                } else {
                    if (eVar2 != null) {
                        observableField5 = eVar2.F;
                    } else {
                        observableField5 = null;
                    }
                    R(11, observableField5);
                    if (observableField5 != null) {
                        textColor6 = (TextColor) observableField5.e();
                    } else {
                        textColor6 = null;
                    }
                }
                if ((j16 & 28672) != 0) {
                    if (eVar2 != null) {
                        observableField4 = eVar2.y;
                    } else {
                        observableField4 = null;
                    }
                    textColor7 = textColor6;
                    R(12, observableField4);
                    if (observableField4 != null) {
                        String str23 = (String) observableField4.e();
                        int i34 = i22;
                        str4 = str13;
                        i3 = i34;
                        i2 = i20;
                        str3 = str17;
                        f5 = f11;
                        f3 = f7;
                        i9 = i23;
                        z2 = z22;
                        i7 = iF2;
                        i8 = iF;
                        str7 = str16;
                        i5 = i18;
                        hVar = hVar2;
                        observableField = observableField3;
                        o0 o0Var8 = o0Var5;
                        str5 = str23;
                        z = z20;
                        a0Var = a0Var2;
                        str = subtext;
                        textColor = textColor7;
                        float f110 = f8;
                        str2 = str14;
                        i4 = i21;
                        str6 = str15;
                        z3 = z24;
                        o0Var = o0Var8;
                        float f111 = fD2;
                        i6 = i19;
                        f2 = f110;
                        f4 = f111;
                        long j211 = j16;
                        textColor3 = textColor4;
                        z5 = z23;
                        j6 = j211;
                        z4 = z21;
                        textColor2 = textColor5;
                    }
                } else {
                    textColor7 = textColor6;
                }
                int i35 = i22;
                str4 = str13;
                i3 = i35;
                z = z20;
                i2 = i20;
                str3 = str17;
                f5 = f11;
                f3 = f7;
                a0Var = a0Var2;
                str = subtext;
                i9 = i23;
                z2 = z22;
                i7 = iF2;
                textColor = textColor7;
                i8 = iF;
                str7 = str16;
                i5 = i18;
                hVar = hVar2;
                observableField = observableField3;
                float f112 = f8;
                str2 = str14;
                i4 = i21;
                str6 = str15;
                z3 = z24;
                o0Var = o0Var5;
                str5 = null;
                float f113 = fD2;
                i6 = i19;
                f2 = f112;
                f4 = f113;
                long j212 = j16;
                textColor3 = textColor4;
                z5 = z23;
                j6 = j212;
                z4 = z21;
                textColor2 = textColor5;
            } else {
                textColor4 = textColor4;
            }
            textColor5 = null;
            if ((j16 & j4) != 0) {
                if (eVar2 != null) {
                    observableField7 = eVar2.p;
                } else {
                    observableField7 = null;
                }
                R(9, observableField7);
                if (observableField7 != null) {
                    num3 = (Integer) observableField7.e();
                } else {
                    num3 = null;
                }
                iF2 = z.F(num3);
            } else {
                iF2 = 0;
            }
            if ((j16 & j3) == 0) {
                if (eVar2 != null) {
                    observableField6 = eVar2.n;
                } else {
                    observableField6 = null;
                }
                R(10, observableField6);
                if (observableField6 != null) {
                    f9 = (Float) observableField6.e();
                } else {
                    f9 = null;
                }
                fD2 = z.D(f9);
            }
            if ((j16 & 26624) == 0) {
                textColor6 = null;
            } else {
                if (eVar2 != null) {
                    observableField5 = eVar2.F;
                } else {
                    observableField5 = null;
                }
                R(11, observableField5);
                if (observableField5 != null) {
                    textColor6 = (TextColor) observableField5.e();
                } else {
                    textColor6 = null;
                }
            }
            if ((j16 & 28672) != 0) {
                if (eVar2 != null) {
                    observableField4 = eVar2.y;
                } else {
                    observableField4 = null;
                }
                textColor7 = textColor6;
                R(12, observableField4);
                if (observableField4 != null) {
                    String str24 = (String) observableField4.e();
                    int i36 = i22;
                    str4 = str13;
                    i3 = i36;
                    i2 = i20;
                    str3 = str17;
                    f5 = f11;
                    f3 = f7;
                    i9 = i23;
                    z2 = z22;
                    i7 = iF2;
                    i8 = iF;
                    str7 = str16;
                    i5 = i18;
                    hVar = hVar2;
                    observableField = observableField3;
                    o0 o0Var9 = o0Var5;
                    str5 = str24;
                    z = z20;
                    a0Var = a0Var2;
                    str = subtext;
                    textColor = textColor7;
                    float f114 = f8;
                    str2 = str14;
                    i4 = i21;
                    str6 = str15;
                    z3 = z24;
                    o0Var = o0Var9;
                    float f115 = fD2;
                    i6 = i19;
                    f2 = f114;
                    f4 = f115;
                    long j213 = j16;
                    textColor3 = textColor4;
                    z5 = z23;
                    j6 = j213;
                    z4 = z21;
                    textColor2 = textColor5;
                }
            } else {
                textColor7 = textColor6;
            }
            int i37 = i22;
            str4 = str13;
            i3 = i37;
            z = z20;
            i2 = i20;
            str3 = str17;
            f5 = f11;
            f3 = f7;
            a0Var = a0Var2;
            str = subtext;
            i9 = i23;
            z2 = z22;
            i7 = iF2;
            textColor = textColor7;
            i8 = iF;
            str7 = str16;
            i5 = i18;
            hVar = hVar2;
            observableField = observableField3;
            float f116 = f8;
            str2 = str14;
            i4 = i21;
            str6 = str15;
            z3 = z24;
            o0Var = o0Var5;
            str5 = null;
            float f117 = fD2;
            i6 = i19;
            f2 = f116;
            f4 = f117;
            long j214 = j16;
            textColor3 = textColor4;
            z5 = z23;
            j6 = j214;
            z4 = z21;
            textColor2 = textColor5;
        } else {
            j3 = 25600;
            j4 = 25088;
            j5 = 24832;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            f5 = 0.0f;
            hVar = null;
            str = null;
            a0Var = null;
            str2 = null;
            str3 = null;
            textColor = null;
            str4 = null;
            observableField = null;
            textColor2 = null;
            str5 = null;
            o0Var = null;
            textColor3 = null;
            j6 = j2;
            z = false;
            i2 = 0;
            z2 = false;
            i3 = 0;
            i4 = 0;
            z3 = false;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            z4 = false;
            i9 = 0;
            z5 = false;
            str6 = null;
            str7 = null;
        }
        if ((j6 & 274930335744L) != 0) {
            if ((j6 & 50331648) != 0) {
                z6 = z3;
                if (eVar2 != null) {
                    i9 = eVar2.r;
                }
                z19 = i9 == 0;
                if ((j6 & 33554432) != 0) {
                    j6 |= z19 ? 68719476736L : 34359738368L;
                }
            } else {
                z6 = z3;
                z19 = false;
            }
            if ((j6 & 274877906944L) != 0) {
                z7 = z19;
                ObservableField observableField16 = eVar2 != null ? eVar2.t : observableField;
                str8 = str3;
                R(6, observableField16);
                if (observableField16 != null) {
                    o0Var = (o0) observableField16.e();
                }
                o0Var4 = o0Var;
                observableField = observableField16;
                num = o0Var4 != null ? o0Var4.f83927a : null;
                z8 = num == null;
                j12 = j6 & 2097152;
                num2 = num;
                if (j12 != 0) {
                    if (eVar2 != null) {
                        observableField2 = eVar2.G;
                    } else {
                        observableField2 = null;
                    }
                    o0Var2 = o0Var4;
                    R(7, observableField2);
                    zG = z.G(observableField2 != null ? (Boolean) observableField2.e() : null);
                    if (j12 != 0) {
                        if (zG) {
                            j13 = 262144;
                        } else {
                            j13 = 131072;
                        }
                        j6 |= j13;
                    }
                    if (zG) {
                        i11 = 4;
                    } else {
                        i11 = 8;
                    }
                    num4 = num2;
                    i10 = i9;
                } else {
                    o0Var2 = o0Var4;
                    num4 = num2;
                    i10 = i9;
                    i11 = 0;
                }
            } else {
                z7 = z19;
                str8 = str3;
                num = null;
                o0Var4 = o0Var;
            }
            j12 = j6 & 2097152;
            num2 = num;
            if (j12 != 0) {
                if (eVar2 != null) {
                    observableField2 = eVar2.G;
                } else {
                    observableField2 = null;
                }
                o0Var2 = o0Var4;
                R(7, observableField2);
                zG = z.G(observableField2 != null ? (Boolean) observableField2.e() : null);
                if (j12 != 0) {
                    if (zG) {
                        j13 = 262144;
                    } else {
                        j13 = 131072;
                    }
                    j6 |= j13;
                }
                if (zG) {
                    i11 = 4;
                } else {
                    i11 = 8;
                }
                num4 = num2;
                i10 = i9;
            } else {
                o0Var2 = o0Var4;
                num4 = num2;
                i10 = i9;
                i11 = 0;
            }
        } else {
            z6 = z3;
            str8 = str3;
            o0Var2 = o0Var;
            i10 = i9;
            i11 = 0;
            z7 = false;
            z8 = false;
        }
        if ((j6 & 24712) == 0 || z5) {
            i11 = 0;
        }
        long j30 = j6 & 24656;
        if (j30 != 0) {
            z9 = z6 ? z7 : false;
            if (j30 != 0) {
                j6 |= z9 ? 17179869184L : 8589934592L;
            }
        } else {
            z9 = false;
        }
        long j31 = j6 & 24640;
        if (j31 != 0) {
            if (!z4) {
                z8 = false;
            }
            if (j31 != 0) {
                j6 = z8 ? j6 | FileUtils.ONE_MB : j6 | 524288;
            }
        } else {
            z8 = false;
        }
        if ((j6 & 42949672960L) != 0) {
            i12 = i11;
            ObservableField observableField17 = eVar2 != null ? eVar2.t : observableField;
            f6 = f3;
            R(6, observableField17);
            if (observableField17 != null) {
                o0Var2 = (o0) observableField17.e();
            }
            o0Var3 = o0Var2;
            if (o0Var3 != null) {
                num4 = o0Var3.f83927a;
            }
            z10 = num4 != null;
            if ((j6 & FileUtils.ONE_MB) != 0) {
                z11 = z10;
                if (eVar2 != null) {
                    str6 = eVar2.f54881l;
                    str10 = eVar2.f54880k;
                } else {
                    str10 = str7;
                }
                str9 = str6;
                if (str9 != null) {
                    zEquals = str9.equals(str10);
                } else {
                    zEquals = false;
                }
                z12 = !zEquals;
                if ((j6 & FileUtils.ONE_GB) != 0) {
                    if (zEquals) {
                        j6 |= 2147483648L;
                    } else {
                        j6 |= 4294967296L;
                    }
                }
            } else {
                o0Var3 = o0Var3;
                z11 = z10;
                str9 = str6;
                str10 = str7;
                zEquals = false;
                z12 = false;
            }
            if ((j6 & 24640) != 0) {
                if (!z8) {
                    z12 = false;
                }
                z13 = z12;
            } else {
                z13 = false;
            }
            if ((j6 & 24656) != 0) {
                if (z9) {
                    z18 = true;
                } else {
                    z18 = z11;
                }
                z14 = z18;
            } else {
                z14 = false;
            }
            j7 = j6 & 33554432;
            if (j7 != 0) {
                if (z7) {
                    z11 = true;
                }
                if (j7 != 0) {
                    if (z11) {
                        j6 |= FileUtils.ONE_GB;
                    } else {
                        j6 |= 536870912;
                    }
                }
            } else {
                z11 = false;
            }
            j8 = j6 & 536870912;
            if (j8 != 0) {
                z16 = z14;
                if (eVar2 != null) {
                    i13 = eVar2.u;
                } else {
                    i13 = i6;
                }
                z15 = z13;
                i14 = 4;
                if (i13 == 4) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (j8 != 0) {
                    if (z17) {
                        j11 = 268435456;
                    } else {
                        j11 = 134217728;
                    }
                    j6 |= j11;
                }
                if (!z17) {
                    i14 = 8;
                }
            } else {
                z15 = z13;
                z16 = z14;
                i13 = i6;
                i14 = 0;
            }
            j9 = j6 & FileUtils.ONE_GB;
            i15 = i14;
            if (j9 != 0) {
                if (eVar2 != null) {
                    String str25 = eVar2.f54881l;
                    str12 = eVar2.f54880k;
                    str11 = str25;
                } else {
                    str11 = str9;
                    str12 = str10;
                }
                if (str11 != null) {
                    zEquals = str11.equals(str12);
                }
                if (j9 != 0) {
                    if (zEquals == 0) {
                        j6 |= 4294967296L;
                    } else {
                        j6 |= 2147483648L;
                    }
                }
                if (zEquals == 0) {
                    i16 = 8;
                }
                if ((j6 & 33554432) != 0) {
                    i16 = 0;
                } else if (!z11) {
                    i16 = i15;
                }
                j10 = j6 & 24640;
                if (j10 != 0) {
                    if (z2) {
                        i16 = 8;
                    }
                    i17 = i16;
                } else {
                    i17 = 0;
                }
                if ((j6 & 24576) != 0) {
                    com.bumptech.glide.d.y0(this.w, str11);
                    kotlin.jvm.internal.m.d(this.x, i5);
                    com.bumptech.glide.d.y0(this.x, str);
                    com.bumptech.glide.d.y0(this.z, str12);
                    this.A.setAlpha(f2);
                    in.swiggy.android.commonsui.bindingadapters.u.f(this.A, str2, hVar, BucketKey$BucketKeyValue.AGGRESSIVE);
                    com.bumptech.glide.d.y0(this.B, str11);
                    com.facebook.appevents.c.z0(this.B, z2);
                    kotlin.jvm.internal.m.k0(i3, this.C);
                    kotlin.jvm.internal.m.d(this.D, i10);
                    this.D.setDataModel(a0Var);
                    kotlin.jvm.internal.m.d(this.L, i4);
                    com.facebook.appevents.c.z0(this.M, z);
                    kotlin.jvm.internal.m.d(this.F, i2);
                    kotlin.jvm.internal.m.d(this.G, i13);
                    kotlin.jvm.internal.m.j0(this.I, f6);
                    com.bumptech.glide.d.y0(this.I, str8);
                    com.bumptech.glide.d.y0(this.J, str11);
                }
                if (j10 != 0) {
                    kotlin.jvm.internal.m.d(this.w, i17);
                    this.G.setDataModel(o0Var3);
                    com.facebook.appevents.c.z0(this.J, z15);
                }
                if ((j6 & j3) != 0) {
                    float f20 = f4;
                    this.x.setAlpha(f20);
                    this.F.setAlpha(f20);
                    this.I.setAlpha(f20);
                }
                if ((j6 & 24608) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.n(this.z, textColor3);
                }
                if ((j6 & 24656) != 0) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.k0(this.z, z16);
                }
                if ((j6 & 24578) != 0) {
                    int i38 = i8;
                    kotlin.jvm.internal.m.k0(i38, this.A);
                    kotlin.jvm.internal.m.c0(i38, this.A);
                }
                if ((j6 & j4) != 0) {
                    kotlin.jvm.internal.m.X(this.C, i7);
                }
                if ((j6 & 16384) != 0) {
                    com.facebook.appevents.c.o0(this.C, this.N);
                    in.swiggy.android.instamart_widgets.di.a.K(this.D, 1.1f);
                    in.swiggy.android.instamart_widgets.di.a.K(this.G, 1.1f);
                }
                if ((j6 & 24592) != 0) {
                    this.D.b(z6);
                }
                if ((j6 & 28672) != 0) {
                    com.bumptech.glide.d.y0(this.E, str5);
                }
                if ((j6 & j5) != 0) {
                    com.facebook.appevents.c.e0(this.E, textColor2);
                }
                if ((j6 & 24580) != 0) {
                    this.H.setAlpha(f5);
                }
                if ((j6 & 24577) != 0) {
                    com.bumptech.glide.d.y0(this.H, str4);
                }
                if ((j6 & 24712) != 0) {
                    kotlin.jvm.internal.m.d(this.H, i12);
                }
                if ((j6 & 26624) != 0) {
                    com.facebook.appevents.c.e0(this.H, textColor);
                }
            }
            str11 = str9;
            str12 = str10;
            i16 = 0;
            if ((j6 & 33554432) != 0) {
                i16 = 0;
            } else if (!z11) {
                i16 = i15;
            }
            j10 = j6 & 24640;
            if (j10 != 0) {
                if (z2) {
                    i16 = 8;
                }
                i17 = i16;
            } else {
                i17 = 0;
            }
            if ((j6 & 24576) != 0) {
                com.bumptech.glide.d.y0(this.w, str11);
                kotlin.jvm.internal.m.d(this.x, i5);
                com.bumptech.glide.d.y0(this.x, str);
                com.bumptech.glide.d.y0(this.z, str12);
                this.A.setAlpha(f2);
                in.swiggy.android.commonsui.bindingadapters.u.f(this.A, str2, hVar, BucketKey$BucketKeyValue.AGGRESSIVE);
                com.bumptech.glide.d.y0(this.B, str11);
                com.facebook.appevents.c.z0(this.B, z2);
                kotlin.jvm.internal.m.k0(i3, this.C);
                kotlin.jvm.internal.m.d(this.D, i10);
                this.D.setDataModel(a0Var);
                kotlin.jvm.internal.m.d(this.L, i4);
                com.facebook.appevents.c.z0(this.M, z);
                kotlin.jvm.internal.m.d(this.F, i2);
                kotlin.jvm.internal.m.d(this.G, i13);
                kotlin.jvm.internal.m.j0(this.I, f6);
                com.bumptech.glide.d.y0(this.I, str8);
                com.bumptech.glide.d.y0(this.J, str11);
            }
            if (j10 != 0) {
                kotlin.jvm.internal.m.d(this.w, i17);
                this.G.setDataModel(o0Var3);
                com.facebook.appevents.c.z0(this.J, z15);
            }
            if ((j6 & j3) != 0) {
                float f21 = f4;
                this.x.setAlpha(f21);
                this.F.setAlpha(f21);
                this.I.setAlpha(f21);
            }
            if ((j6 & 24608) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.n(this.z, textColor3);
            }
            if ((j6 & 24656) != 0) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.k0(this.z, z16);
            }
            if ((j6 & 24578) != 0) {
                int i39 = i8;
                kotlin.jvm.internal.m.k0(i39, this.A);
                kotlin.jvm.internal.m.c0(i39, this.A);
            }
            if ((j6 & j4) != 0) {
                kotlin.jvm.internal.m.X(this.C, i7);
            }
            if ((j6 & 16384) != 0) {
                com.facebook.appevents.c.o0(this.C, this.N);
                in.swiggy.android.instamart_widgets.di.a.K(this.D, 1.1f);
                in.swiggy.android.instamart_widgets.di.a.K(this.G, 1.1f);
            }
            if ((j6 & 24592) != 0) {
                this.D.b(z6);
            }
            if ((j6 & 28672) != 0) {
                com.bumptech.glide.d.y0(this.E, str5);
            }
            if ((j6 & j5) != 0) {
                com.facebook.appevents.c.e0(this.E, textColor2);
            }
            if ((j6 & 24580) != 0) {
                this.H.setAlpha(f5);
            }
            if ((j6 & 24577) != 0) {
                com.bumptech.glide.d.y0(this.H, str4);
            }
            if ((j6 & 24712) != 0) {
                kotlin.jvm.internal.m.d(this.H, i12);
            }
            if ((j6 & 26624) != 0) {
                com.facebook.appevents.c.e0(this.H, textColor);
            }
        }
        i12 = i11;
        f6 = f3;
        o0Var3 = o0Var2;
        if ((j6 & FileUtils.ONE_MB) != 0) {
            z11 = z10;
            if (eVar2 != null) {
                str6 = eVar2.f54881l;
                str10 = eVar2.f54880k;
            } else {
                str10 = str7;
            }
            str9 = str6;
            if (str9 != null) {
                zEquals = str9.equals(str10);
            } else {
                zEquals = false;
            }
            z12 = !zEquals;
            if ((j6 & FileUtils.ONE_GB) != 0) {
                if (zEquals) {
                    j6 |= 4294967296L;
                } else {
                    j6 |= 2147483648L;
                }
            }
        } else {
            o0Var3 = o0Var3;
            z11 = z10;
            str9 = str6;
            str10 = str7;
            zEquals = false;
            z12 = false;
        }
        if ((j6 & 24640) != 0) {
            if (!z8) {
                z12 = false;
            }
            z13 = z12;
        } else {
            z13 = false;
        }
        if ((j6 & 24656) != 0) {
            if (z9) {
                z18 = true;
            } else {
                z18 = z11;
            }
            z14 = z18;
        } else {
            z14 = false;
        }
        j7 = j6 & 33554432;
        if (j7 != 0) {
            if (z7) {
                z11 = true;
            }
            if (j7 != 0) {
                if (z11) {
                    j6 |= FileUtils.ONE_GB;
                } else {
                    j6 |= 536870912;
                }
            }
        } else {
            z11 = false;
        }
        j8 = j6 & 536870912;
        if (j8 != 0) {
            z16 = z14;
            if (eVar2 != null) {
                i13 = eVar2.u;
            } else {
                i13 = i6;
            }
            z15 = z13;
            i14 = 4;
            if (i13 == 4) {
                z17 = true;
            } else {
                z17 = false;
            }
            if (j8 != 0) {
                if (z17) {
                    j11 = 268435456;
                } else {
                    j11 = 134217728;
                }
                j6 |= j11;
            }
            if (!z17) {
                i14 = 8;
            }
        } else {
            z15 = z13;
            z16 = z14;
            i13 = i6;
            i14 = 0;
        }
        j9 = j6 & FileUtils.ONE_GB;
        i15 = i14;
        if (j9 != 0) {
            if (eVar2 != null) {
                String str26 = eVar2.f54881l;
                str12 = eVar2.f54880k;
                str11 = str26;
            } else {
                str11 = str9;
                str12 = str10;
            }
            if (str11 != null) {
                zEquals = str11.equals(str12);
            }
            if (j9 != 0) {
                if (zEquals == 0) {
                    j6 |= 4294967296L;
                } else {
                    j6 |= 2147483648L;
                }
            }
            if (zEquals == 0) {
                i16 = 8;
            }
            if ((j6 & 33554432) != 0) {
                i16 = 0;
            } else if (!z11) {
                i16 = i15;
            }
            j10 = j6 & 24640;
            if (j10 != 0) {
                if (z2) {
                    i16 = 8;
                }
                i17 = i16;
            } else {
                i17 = 0;
            }
            if ((j6 & 24576) != 0) {
                com.bumptech.glide.d.y0(this.w, str11);
                kotlin.jvm.internal.m.d(this.x, i5);
                com.bumptech.glide.d.y0(this.x, str);
                com.bumptech.glide.d.y0(this.z, str12);
                this.A.setAlpha(f2);
                in.swiggy.android.commonsui.bindingadapters.u.f(this.A, str2, hVar, BucketKey$BucketKeyValue.AGGRESSIVE);
                com.bumptech.glide.d.y0(this.B, str11);
                com.facebook.appevents.c.z0(this.B, z2);
                kotlin.jvm.internal.m.k0(i3, this.C);
                kotlin.jvm.internal.m.d(this.D, i10);
                this.D.setDataModel(a0Var);
                kotlin.jvm.internal.m.d(this.L, i4);
                com.facebook.appevents.c.z0(this.M, z);
                kotlin.jvm.internal.m.d(this.F, i2);
                kotlin.jvm.internal.m.d(this.G, i13);
                kotlin.jvm.internal.m.j0(this.I, f6);
                com.bumptech.glide.d.y0(this.I, str8);
                com.bumptech.glide.d.y0(this.J, str11);
            }
            if (j10 != 0) {
                kotlin.jvm.internal.m.d(this.w, i17);
                this.G.setDataModel(o0Var3);
                com.facebook.appevents.c.z0(this.J, z15);
            }
            if ((j6 & j3) != 0) {
                float f22 = f4;
                this.x.setAlpha(f22);
                this.F.setAlpha(f22);
                this.I.setAlpha(f22);
            }
            if ((j6 & 24608) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.n(this.z, textColor3);
            }
            if ((j6 & 24656) != 0) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.k0(this.z, z16);
            }
            if ((j6 & 24578) != 0) {
                int i310 = i8;
                kotlin.jvm.internal.m.k0(i310, this.A);
                kotlin.jvm.internal.m.c0(i310, this.A);
            }
            if ((j6 & j4) != 0) {
                kotlin.jvm.internal.m.X(this.C, i7);
            }
            if ((j6 & 16384) != 0) {
                com.facebook.appevents.c.o0(this.C, this.N);
                in.swiggy.android.instamart_widgets.di.a.K(this.D, 1.1f);
                in.swiggy.android.instamart_widgets.di.a.K(this.G, 1.1f);
            }
            if ((j6 & 24592) != 0) {
                this.D.b(z6);
            }
            if ((j6 & 28672) != 0) {
                com.bumptech.glide.d.y0(this.E, str5);
            }
            if ((j6 & j5) != 0) {
                com.facebook.appevents.c.e0(this.E, textColor2);
            }
            if ((j6 & 24580) != 0) {
                this.H.setAlpha(f5);
            }
            if ((j6 & 24577) != 0) {
                com.bumptech.glide.d.y0(this.H, str4);
            }
            if ((j6 & 24712) != 0) {
                kotlin.jvm.internal.m.d(this.H, i12);
            }
            if ((j6 & 26624) != 0) {
                com.facebook.appevents.c.e0(this.H, textColor);
            }
        }
        str11 = str9;
        str12 = str10;
        i16 = 0;
        if ((j6 & 33554432) != 0) {
            i16 = 0;
        } else if (!z11) {
            i16 = i15;
        }
        j10 = j6 & 24640;
        if (j10 != 0) {
            if (z2) {
                i16 = 8;
            }
            i17 = i16;
        } else {
            i17 = 0;
        }
        if ((j6 & 24576) != 0) {
            com.bumptech.glide.d.y0(this.w, str11);
            kotlin.jvm.internal.m.d(this.x, i5);
            com.bumptech.glide.d.y0(this.x, str);
            com.bumptech.glide.d.y0(this.z, str12);
            this.A.setAlpha(f2);
            in.swiggy.android.commonsui.bindingadapters.u.f(this.A, str2, hVar, BucketKey$BucketKeyValue.AGGRESSIVE);
            com.bumptech.glide.d.y0(this.B, str11);
            com.facebook.appevents.c.z0(this.B, z2);
            kotlin.jvm.internal.m.k0(i3, this.C);
            kotlin.jvm.internal.m.d(this.D, i10);
            this.D.setDataModel(a0Var);
            kotlin.jvm.internal.m.d(this.L, i4);
            com.facebook.appevents.c.z0(this.M, z);
            kotlin.jvm.internal.m.d(this.F, i2);
            kotlin.jvm.internal.m.d(this.G, i13);
            kotlin.jvm.internal.m.j0(this.I, f6);
            com.bumptech.glide.d.y0(this.I, str8);
            com.bumptech.glide.d.y0(this.J, str11);
        }
        if (j10 != 0) {
            kotlin.jvm.internal.m.d(this.w, i17);
            this.G.setDataModel(o0Var3);
            com.facebook.appevents.c.z0(this.J, z15);
        }
        if ((j6 & j3) != 0) {
            float f23 = f4;
            this.x.setAlpha(f23);
            this.F.setAlpha(f23);
            this.I.setAlpha(f23);
        }
        if ((j6 & 24608) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.n(this.z, textColor3);
        }
        if ((j6 & 24656) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.k0(this.z, z16);
        }
        if ((j6 & 24578) != 0) {
            int i311 = i8;
            kotlin.jvm.internal.m.k0(i311, this.A);
            kotlin.jvm.internal.m.c0(i311, this.A);
        }
        if ((j6 & j4) != 0) {
            kotlin.jvm.internal.m.X(this.C, i7);
        }
        if ((j6 & 16384) != 0) {
            com.facebook.appevents.c.o0(this.C, this.N);
            in.swiggy.android.instamart_widgets.di.a.K(this.D, 1.1f);
            in.swiggy.android.instamart_widgets.di.a.K(this.G, 1.1f);
        }
        if ((j6 & 24592) != 0) {
            this.D.b(z6);
        }
        if ((j6 & 28672) != 0) {
            com.bumptech.glide.d.y0(this.E, str5);
        }
        if ((j6 & j5) != 0) {
            com.facebook.appevents.c.e0(this.E, textColor2);
        }
        if ((j6 & 24580) != 0) {
            this.H.setAlpha(f5);
        }
        if ((j6 & 24577) != 0) {
            com.bumptech.glide.d.y0(this.H, str4);
        }
        if ((j6 & 24712) != 0) {
            kotlin.jvm.internal.m.d(this.H, i12);
        }
        if ((j6 & 26624) != 0) {
            com.facebook.appevents.c.e0(this.H, textColor);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = 16384L;
        }
        C();
    }
}
