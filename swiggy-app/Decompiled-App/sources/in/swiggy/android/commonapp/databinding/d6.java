package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import in.swiggy.android.commonsui.view.CommonImageView;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.ratingbar.CustomRatingBar;
import in.swiggy.dls.componentkit.ratingbar.SwiggyRatingBar;
import in.swiggy.dls.im.componentkit.items.DiscountRibbon;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class d6 extends androidx.databinding.z {
    public long A;
    public final View B;
    public final View C;
    public final View D;
    public final ViewGroup E;
    public Object F;
    public Object G;
    public final Object H;
    public Object I;
    public Object J;
    public final Object K;
    public Object L;
    public final /* synthetic */ int w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final ImageCard z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(androidx.databinding.g gVar, View view, int i2) {
        super(7, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, null, null);
                AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) objArrX[11];
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
                DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[9];
                DlsTextView dlsTextView = (DlsTextView) objArrX[8];
                DiscountRibbon discountRibbon = (DiscountRibbon) objArrX[2];
                DlsTextView dlsTextView2 = (DlsTextView) objArrX[10];
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[7];
                super(7, view, gVar);
                this.B = addItemButtonV2;
                this.C = appCompatImageView;
                this.D = dlsStrikethroughTextView;
                this.x = dlsTextView;
                this.E = discountRibbon;
                this.y = dlsTextView2;
                this.F = appCompatImageView2;
                this.A = -1L;
                addItemButtonV2.setTag(null);
                appCompatImageView.setTag(null);
                LinearLayout linearLayout = (LinearLayout) objArrX[0];
                this.H = linearLayout;
                linearLayout.setTag(null);
                ImageCard imageCard = (ImageCard) objArrX[1];
                this.z = imageCard;
                imageCard.setTag(null);
                DlsTextView dlsTextView3 = (DlsTextView) objArrX[12];
                this.I = dlsTextView3;
                dlsTextView3.setTag(null);
                DlsTextView dlsTextView4 = (DlsTextView) objArrX[3];
                this.J = dlsTextView4;
                dlsTextView4.setTag(null);
                DlsTextView dlsTextView5 = (DlsTextView) objArrX[5];
                this.K = dlsTextView5;
                dlsTextView5.setTag(null);
                DlsTextView dlsTextView6 = (DlsTextView) objArrX[6];
                this.L = dlsTextView6;
                dlsTextView6.setTag(null);
                dlsStrikethroughTextView.setTag(null);
                dlsTextView.setTag(null);
                discountRibbon.setTag(null);
                dlsTextView2.setTag(null);
                appCompatImageView2.setTag(null);
                K(view);
                t();
                break;
            case 2:
                Object[] objArrX2 = androidx.databinding.z.x(gVar, view, 12, null, null);
                FrameLayout frameLayout = (FrameLayout) objArrX2[6];
                DlsTextView dlsTextView7 = (DlsTextView) objArrX2[5];
                LinearLayout linearLayout2 = (LinearLayout) objArrX2[3];
                View view2 = (View) objArrX2[8];
                SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX2[10];
                ImageCard imageCard2 = (ImageCard) objArrX2[1];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrX2[0];
                SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = (SwiggyCommonRecyclerView) objArrX2[9];
                CommonImageView commonImageView = (CommonImageView) objArrX2[2];
                DlsTextView dlsTextView8 = (DlsTextView) objArrX2[4];
                LinearLayout linearLayout3 = (LinearLayout) objArrX2[11];
                super(7, view, gVar);
                this.B = frameLayout;
                this.x = dlsTextView7;
                this.D = linearLayout2;
                this.C = view2;
                this.E = swiggyCommonRecyclerView;
                this.z = imageCard2;
                this.G = constraintLayout;
                this.F = swiggyCommonRecyclerView2;
                this.H = commonImageView;
                this.y = dlsTextView8;
                this.I = linearLayout3;
                this.A = -1L;
                frameLayout.setTag(null);
                dlsTextView7.setTag(null);
                linearLayout2.setTag(null);
                view2.setTag(null);
                swiggyCommonRecyclerView.setTag(null);
                imageCard2.setTag(null);
                DlsTextView dlsTextView9 = (DlsTextView) objArrX2[7];
                this.K = dlsTextView9;
                dlsTextView9.setTag(null);
                constraintLayout.setTag(null);
                swiggyCommonRecyclerView2.setTag(null);
                commonImageView.setTag(null);
                dlsTextView8.setTag(null);
                linearLayout3.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX3 = androidx.databinding.z.x(gVar, view, 8, null, null);
                CustomRatingBar customRatingBar = (CustomRatingBar) objArrX3[4];
                View view3 = (View) objArrX3[7];
                DlsTextView dlsTextView10 = (DlsTextView) objArrX3[3];
                ImageCard imageCard3 = (ImageCard) objArrX3[1];
                DlsTextView dlsTextView11 = (DlsTextView) objArrX3[2];
                TextInputEditText textInputEditText = (TextInputEditText) objArrX3[6];
                TextInputLayout textInputLayout = (TextInputLayout) objArrX3[5];
                this.B = customRatingBar;
                this.C = view3;
                this.x = dlsTextView10;
                this.z = imageCard3;
                this.y = dlsTextView11;
                this.D = textInputEditText;
                this.E = textInputLayout;
                this.K = new c6(this);
                this.L = new com.google.android.exoplayer2.text.cea.i(this, 22);
                this.A = -1L;
                customRatingBar.setTag(null);
                view3.setTag(null);
                dlsTextView10.setTag(null);
                imageCard3.setTag(null);
                dlsTextView11.setTag(null);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX3[0];
                this.G = constraintLayout2;
                constraintLayout2.setTag(null);
                textInputEditText.setTag(null);
                textInputLayout.setTag(null);
                K(view);
                this.H = new c6(this);
                t();
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 1:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            default:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.A |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 != i2) {
                    return false;
                }
                this.F = (in.swiggy.android.feature.rating.viewmodel.i) obj;
                synchronized (this) {
                    this.A |= 128;
                    break;
                }
                c(225);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.G = (in.swiggy.android.imCart.customisation.viewModel.e) obj;
                synchronized (this) {
                    this.A |= 128;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.J = (in.swiggy.android.widget.instamart.item.grid.viewModel.a2) obj;
                synchronized (this) {
                    this.A |= 128;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0340  */
    /* JADX WARN: Code duplicated, block: B:187:0x036e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x0370  */
    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    /* JADX WARN: Code duplicated, block: B:190:0x0374  */
    /* JADX WARN: Code duplicated, block: B:193:0x037c  */
    /* JADX WARN: Code duplicated, block: B:194:0x037f  */
    /* JADX WARN: Code duplicated, block: B:197:0x0388 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x038a  */
    /* JADX WARN: Code duplicated, block: B:200:0x0390  */
    /* JADX WARN: Code duplicated, block: B:203:0x0398  */
    /* JADX WARN: Code duplicated, block: B:204:0x039f  */
    /* JADX WARN: Code duplicated, block: B:208:0x03ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:209:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:211:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:214:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:215:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:219:0x03ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:222:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:225:0x03de  */
    /* JADX WARN: Code duplicated, block: B:226:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:230:0x03ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:231:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:233:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:236:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:238:0x041a  */
    /* JADX WARN: Code duplicated, block: B:316:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:330:0x0601 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:331:0x0603  */
    /* JADX WARN: Code duplicated, block: B:333:0x0609  */
    /* JADX WARN: Code duplicated, block: B:336:0x0611  */
    /* JADX WARN: Code duplicated, block: B:337:0x0614  */
    /* JADX WARN: Code duplicated, block: B:339:0x0617 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:340:0x0619  */
    /* JADX WARN: Code duplicated, block: B:342:0x061e  */
    /* JADX WARN: Code duplicated, block: B:344:0x0623  */
    /* JADX WARN: Code duplicated, block: B:345:0x0625  */
    /* JADX WARN: Code duplicated, block: B:348:0x062b  */
    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Code duplicated, block: B:351:0x0639 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:352:0x063b  */
    /* JADX WARN: Code duplicated, block: B:354:0x063f  */
    /* JADX WARN: Code duplicated, block: B:357:0x0647  */
    /* JADX WARN: Code duplicated, block: B:358:0x064a  */
    /* JADX WARN: Code duplicated, block: B:361:0x0653 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:362:0x0655  */
    /* JADX WARN: Code duplicated, block: B:364:0x065b  */
    /* JADX WARN: Code duplicated, block: B:367:0x0663  */
    /* JADX WARN: Code duplicated, block: B:368:0x066a  */
    /* JADX WARN: Code duplicated, block: B:372:0x0676 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:373:0x0678  */
    /* JADX WARN: Code duplicated, block: B:375:0x067e  */
    /* JADX WARN: Code duplicated, block: B:378:0x0686  */
    /* JADX WARN: Code duplicated, block: B:379:0x0689  */
    /* JADX WARN: Code duplicated, block: B:381:0x068c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:382:0x068e  */
    /* JADX WARN: Code duplicated, block: B:383:0x0691  */
    /* JADX WARN: Code duplicated, block: B:384:0x0696  */
    /* JADX WARN: Code duplicated, block: B:386:0x069a  */
    /* JADX WARN: Code duplicated, block: B:388:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:404:0x0742  */
    /* JADX WARN: Code duplicated, block: B:71:0x012a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    /* JADX WARN: Code duplicated, block: B:88:0x015b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0163  */
    /* JADX WARN: Code duplicated, block: B:92:0x0168  */
    /* JADX WARN: Code duplicated, block: B:94:0x017f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        String str2;
        String str3;
        String str4;
        in.swiggy.android.dls.imageloading.g gVar;
        com.example.widget_inline_filters.databinding.b bVar;
        d dVar;
        in.swiggy.android.commonsui.utils.dls.a aVar;
        in.swiggy.android.feature.rating.viewmodel.h hVar;
        String str5;
        int i2;
        float f2;
        float f3;
        int i3;
        boolean z;
        float f4;
        float f5;
        float f6;
        float f7;
        String str6;
        in.swiggy.android.dls.imageloading.g gVar2;
        in.swiggy.android.feature.rating.viewmodel.h hVar2;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        String str7;
        String str8;
        String str9;
        long j3;
        String str10;
        long j4;
        float f13;
        float f14;
        String str11;
        long j5;
        ObservableBoolean observableBoolean;
        boolean z2;
        ObservableField observableField;
        ObservableFloat observableFloat;
        ObservableBoolean observableBoolean2;
        boolean z3;
        int i4;
        long j6;
        long j7;
        String str12;
        in.swiggy.android.dls.imageloading.h hVar3;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        int i5;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        float f15;
        int iF;
        long j8;
        String str18;
        in.swiggy.android.dls.addbutton.g gVar3;
        in.swiggy.android.dls.imageloading.h hVar4;
        String str19;
        String str20;
        int i6;
        String str21;
        long j9;
        in.swiggy.android.dls.addbutton.g gVar4;
        boolean z10;
        in.swiggy.android.dls.addbutton.g gVar5;
        String str22;
        String str23;
        String str24;
        String str25;
        boolean z11;
        ObservableField observableField2;
        ObservableBoolean observableBoolean3;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableBoolean observableBoolean4;
        String str26;
        String str27;
        boolean z12;
        long j10;
        long j11;
        in.swiggy.dls.common_component_kit.util.a aVar2;
        String str28;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        in.swiggy.android.dls.imageloading.h hVar5;
        String str29;
        String str30;
        ObservableArrayList observableArrayList;
        Drawable drawable;
        androidx.databinding.q qVar;
        String str31;
        HashMap map;
        boolean z13;
        float f16;
        int i7;
        boolean z14;
        boolean z15;
        String str32;
        String str33;
        in.swiggy.android.dls.imageloading.h hVar6;
        in.swiggy.dls.common_component_kit.util.a aVar3;
        HashMap map2;
        int i8;
        boolean zIsAvailable;
        float f17;
        in.swiggy.dls.common_component_kit.util.a aVar4;
        Drawable drawable2;
        boolean zIsEmpty;
        ObservableField observableField5;
        int i9 = this.w;
        long j12 = 0;
        String string = null;
        long j13 = FileUtils.ONE_KB;
        switch (i9) {
            case 0:
                synchronized (this) {
                    j2 = this.A;
                    this.A = 0L;
                    break;
                }
                in.swiggy.android.feature.rating.viewmodel.i iVar = (in.swiggy.android.feature.rating.viewmodel.i) this.F;
                if ((j2 & 511) != 0) {
                    if ((j2 & 384) == 0 || iVar == null) {
                        str6 = null;
                        gVar2 = null;
                        bVar = null;
                        dVar = null;
                        aVar = null;
                        hVar2 = null;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f12 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        str6 = iVar.s;
                        gVar2 = (in.swiggy.android.dls.imageloading.g) iVar.u.getF87262a();
                        f8 = iVar.b.f32308a;
                        in.swiggy.android.commonsui.cornerradius.b bVar2 = iVar.f50033a;
                        f10 = bVar2.b;
                        bVar = (com.example.widget_inline_filters.databinding.b) this.I;
                        if (bVar == null) {
                            bVar = new com.example.widget_inline_filters.databinding.b(13);
                            this.I = bVar;
                        }
                        bVar.b = iVar;
                        dVar = (d) this.J;
                        if (dVar == null) {
                            dVar = new d(2);
                            this.J = dVar;
                        }
                        dVar.b = iVar;
                        f11 = bVar2.f32225d;
                        aVar = iVar.f50035d;
                        hVar2 = iVar.x;
                        f12 = bVar2.f32224c;
                        f9 = bVar2.f32223a;
                    }
                    long j14 = j2 & 385;
                    long j15 = j2;
                    if (j14 != 0) {
                        ObservableField observableField6 = iVar != null ? iVar.t : null;
                        R(0, observableField6);
                        str7 = observableField6 != null ? (String) observableField6.e() : null;
                        z = str7 != null;
                        if (j14 != 0) {
                            j15 = z ? j15 | 4096 : j15 | 2048;
                        }
                    } else {
                        z = false;
                        str7 = null;
                    }
                    if ((j15 & 386) == 0) {
                        str8 = null;
                    } else {
                        ObservableField observableField7 = iVar != null ? iVar.f50043l : null;
                        R(1, observableField7);
                        if (observableField7 != null) {
                            str8 = (String) observableField7.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j15 & 388) != 0) {
                        ObservableField observableField8 = iVar != null ? iVar.r : null;
                        str5 = str7;
                        R(2, observableField8);
                        if (observableField8 != null) {
                            str9 = (String) observableField8.e();
                        }
                        j3 = j15 & 392;
                        str10 = str9;
                        if (j3 != 0) {
                            if (iVar != null) {
                                observableBoolean2 = iVar.p;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(3, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z3 = observableBoolean2.b;
                            } else {
                                z3 = false;
                            }
                            if (j3 != 0) {
                                if (z3) {
                                    j6 = 16384;
                                } else {
                                    j6 = 8192;
                                }
                                j15 |= j6;
                            }
                            if (z3) {
                                i4 = 0;
                            } else {
                                i4 = 8;
                            }
                            i3 = i4;
                        } else {
                            i3 = 0;
                        }
                        j4 = j15;
                        if ((j4 & 400) == 0) {
                            f13 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            if (iVar != null) {
                                observableFloat = iVar.o;
                            } else {
                                observableFloat = null;
                            }
                            R(4, observableFloat);
                            if (observableFloat != null) {
                                f13 = observableFloat.b;
                            } else {
                                f13 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                        }
                        if ((j4 & 416) != 0) {
                            if (iVar != null) {
                                observableField = iVar.y;
                            } else {
                                observableField = null;
                            }
                            f14 = f13;
                            R(5, observableField);
                            if (observableField != null) {
                                str11 = (String) observableField.e();
                            }
                            j5 = j4 & 448;
                            if (j5 != 0) {
                                if (iVar != null) {
                                    observableBoolean = iVar.q;
                                } else {
                                    observableBoolean = null;
                                }
                                String str34 = str11;
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    z2 = observableBoolean.b;
                                } else {
                                    z2 = false;
                                }
                                if (j5 != 0) {
                                    j2 = j4;
                                } else if (z2) {
                                    j2 = j4 | FileUtils.ONE_KB;
                                } else {
                                    j2 = j4 | 512;
                                }
                                f4 = f9;
                                f5 = f10;
                                f7 = f11;
                                f6 = f12;
                                i2 = z2 ? 0 : 8;
                                str4 = str6;
                                gVar = gVar2;
                                f2 = f8;
                                hVar = hVar2;
                                str = str10;
                                f3 = f14;
                                str3 = str8;
                                str2 = str34;
                            } else {
                                String str35 = str11;
                                f4 = f9;
                                f5 = f10;
                                f6 = f12;
                                j2 = j4;
                                i2 = 0;
                                str4 = str6;
                                gVar = gVar2;
                                f7 = f11;
                                hVar = hVar2;
                                str = str10;
                                f3 = f14;
                                str2 = str35;
                                f2 = f8;
                                str3 = str8;
                            }
                        } else {
                            f14 = f13;
                        }
                        str11 = null;
                        j5 = j4 & 448;
                        if (j5 != 0) {
                            if (iVar != null) {
                                observableBoolean = iVar.q;
                            } else {
                                observableBoolean = null;
                            }
                            String str36 = str11;
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                z2 = observableBoolean.b;
                            } else {
                                z2 = false;
                            }
                            if (j5 != 0) {
                                j2 = j4;
                            } else if (z2) {
                                j2 = j4 | FileUtils.ONE_KB;
                            } else {
                                j2 = j4 | 512;
                            }
                            f4 = f9;
                            f5 = f10;
                            f7 = f11;
                            f6 = f12;
                            i2 = z2 ? 0 : 8;
                            str4 = str6;
                            gVar = gVar2;
                            f2 = f8;
                            hVar = hVar2;
                            str = str10;
                            f3 = f14;
                            str3 = str8;
                            str2 = str36;
                        } else {
                            String str37 = str11;
                            f4 = f9;
                            f5 = f10;
                            f6 = f12;
                            j2 = j4;
                            i2 = 0;
                            str4 = str6;
                            gVar = gVar2;
                            f7 = f11;
                            hVar = hVar2;
                            str = str10;
                            f3 = f14;
                            str2 = str37;
                            f2 = f8;
                            str3 = str8;
                        }
                    } else {
                        str5 = str7;
                    }
                    str9 = null;
                    j3 = j15 & 392;
                    str10 = str9;
                    if (j3 != 0) {
                        if (iVar != null) {
                            observableBoolean2 = iVar.p;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(3, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z3 = observableBoolean2.b;
                        } else {
                            z3 = false;
                        }
                        if (j3 != 0) {
                            if (z3) {
                                j6 = 16384;
                            } else {
                                j6 = 8192;
                            }
                            j15 |= j6;
                        }
                        if (z3) {
                            i4 = 0;
                        } else {
                            i4 = 8;
                        }
                        i3 = i4;
                    } else {
                        i3 = 0;
                    }
                    j4 = j15;
                    if ((j4 & 400) == 0) {
                        f13 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        if (iVar != null) {
                            observableFloat = iVar.o;
                        } else {
                            observableFloat = null;
                        }
                        R(4, observableFloat);
                        if (observableFloat != null) {
                            f13 = observableFloat.b;
                        } else {
                            f13 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                    }
                    if ((j4 & 416) != 0) {
                        if (iVar != null) {
                            observableField = iVar.y;
                        } else {
                            observableField = null;
                        }
                        f14 = f13;
                        R(5, observableField);
                        if (observableField != null) {
                            str11 = (String) observableField.e();
                        }
                        j5 = j4 & 448;
                        if (j5 != 0) {
                            if (iVar != null) {
                                observableBoolean = iVar.q;
                            } else {
                                observableBoolean = null;
                            }
                            String str38 = str11;
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                z2 = observableBoolean.b;
                            } else {
                                z2 = false;
                            }
                            if (j5 != 0) {
                                j2 = j4;
                            } else if (z2) {
                                j2 = j4 | FileUtils.ONE_KB;
                            } else {
                                j2 = j4 | 512;
                            }
                            f4 = f9;
                            f5 = f10;
                            f7 = f11;
                            f6 = f12;
                            i2 = z2 ? 0 : 8;
                            str4 = str6;
                            gVar = gVar2;
                            f2 = f8;
                            hVar = hVar2;
                            str = str10;
                            f3 = f14;
                            str3 = str8;
                            str2 = str38;
                        } else {
                            String str39 = str11;
                            f4 = f9;
                            f5 = f10;
                            f6 = f12;
                            j2 = j4;
                            i2 = 0;
                            str4 = str6;
                            gVar = gVar2;
                            f7 = f11;
                            hVar = hVar2;
                            str = str10;
                            f3 = f14;
                            str2 = str39;
                            f2 = f8;
                            str3 = str8;
                        }
                    } else {
                        f14 = f13;
                    }
                    str11 = null;
                    j5 = j4 & 448;
                    if (j5 != 0) {
                        if (iVar != null) {
                            observableBoolean = iVar.q;
                        } else {
                            observableBoolean = null;
                        }
                        String str310 = str11;
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                        } else {
                            z2 = false;
                        }
                        if (j5 != 0) {
                            j2 = j4;
                        } else if (z2) {
                            j2 = j4 | FileUtils.ONE_KB;
                        } else {
                            j2 = j4 | 512;
                        }
                        f4 = f9;
                        f5 = f10;
                        f7 = f11;
                        f6 = f12;
                        i2 = z2 ? 0 : 8;
                        str4 = str6;
                        gVar = gVar2;
                        f2 = f8;
                        hVar = hVar2;
                        str = str10;
                        f3 = f14;
                        str3 = str8;
                        str2 = str310;
                    } else {
                        String str311 = str11;
                        f4 = f9;
                        f5 = f10;
                        f6 = f12;
                        j2 = j4;
                        i2 = 0;
                        str4 = str6;
                        gVar = gVar2;
                        f7 = f11;
                        hVar = hVar2;
                        str = str10;
                        f3 = f14;
                        str2 = str311;
                        f2 = f8;
                        str3 = str8;
                    }
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                    gVar = null;
                    bVar = null;
                    dVar = null;
                    aVar = null;
                    hVar = null;
                    str5 = null;
                    i2 = 0;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    i3 = 0;
                    z = false;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                long j16 = j2 & 385;
                long j17 = j2;
                if (j16 != 0) {
                    string = z ? str5 : ((TextInputLayout) this.E).getResources().getString(in.swiggy.android.instamart.f.review_text_hint);
                }
                String str40 = string;
                if ((j17 & 400) != 0) {
                    SwiggyRatingBar.j((CustomRatingBar) this.B, f3);
                }
                if ((j17 & 256) != 0) {
                    SwiggyRatingBar.i((CustomRatingBar) this.B, (c6) this.K);
                    TextInputEditText textInputEditText = (TextInputEditText) this.D;
                    c6 c6Var = (c6) this.H;
                    if (c6Var != null) {
                        textInputEditText.setOnFocusChangeListener(new in.swiggy.android.mvvm.adapters.a(c6Var));
                    }
                }
                if ((j17 & 448) != 0) {
                    kotlin.jvm.internal.m.d(this.C, i2);
                }
                if ((j17 & 388) != 0) {
                    com.bumptech.glide.d.y0(this.x, str);
                }
                if ((j17 & 384) != 0) {
                    com.facebook.appevents.c.o0(this.z, bVar);
                    in.swiggy.android.instamart_widgets.di.a.u(this.z, gVar, aVar, str4);
                    in.swiggy.android.network.interceptors.v.A((ConstraintLayout) this.G, f2);
                    ConstraintLayout constraintLayout = (ConstraintLayout) this.G;
                    in.swiggy.android.instamart_widgets.di.a.M(constraintLayout, f4, f5, f6, f7, androidx.databinding.z.n(constraintLayout, in.swiggy.android.grouporder.b.white));
                    com.facebook.appevents.c.o0((TextInputEditText) this.D, hVar);
                    com.bumptech.glide.d.z0((TextInputEditText) this.D, dVar, (com.google.android.exoplayer2.text.cea.i) this.L);
                }
                if ((j17 & 386) != 0) {
                    com.bumptech.glide.d.y0(this.y, str3);
                }
                if ((j17 & 416) != 0) {
                    com.bumptech.glide.d.y0((TextInputEditText) this.D, str2);
                }
                if ((j17 & 392) != 0) {
                    kotlin.jvm.internal.m.d((TextInputLayout) this.E, i3);
                }
                if (j16 != 0) {
                    ((TextInputLayout) this.E).setHint(str40);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j7 = this.A;
                    this.A = 0L;
                    break;
                }
                in.swiggy.android.imCart.customisation.viewModel.e eVar = (in.swiggy.android.imCart.customisation.viewModel.e) this.G;
                if ((j7 & 511) != 0) {
                    long j18 = j7 & 384;
                    if (j18 != 0) {
                        if (eVar != null) {
                            z6 = eVar.O;
                            hVar4 = eVar.f52193d;
                            z8 = eVar.J;
                            z9 = eVar.C;
                            str19 = eVar.A;
                            str20 = eVar.I;
                            str26 = eVar.B;
                            str27 = eVar.w;
                            z12 = eVar.D;
                        } else {
                            hVar4 = null;
                            str19 = null;
                            str20 = null;
                            str26 = null;
                            str27 = null;
                            z6 = false;
                            z8 = false;
                            z9 = false;
                            z12 = false;
                        }
                        if (j18 != 0) {
                            j7 = z6 ? j7 | 4096 : j7 | 2048;
                        }
                        if ((j7 & 384) != 0) {
                            if (!z12) {
                                j13 = 512;
                            }
                            j7 |= j13;
                        }
                        z4 = !z6;
                        String str41 = str27;
                        str14 = str26;
                        f15 = z6 ? 0.8f : 1.0f;
                        i6 = z12 ? 0 : 4;
                        str15 = str41;
                    } else {
                        hVar4 = null;
                        str19 = null;
                        str20 = null;
                        str14 = null;
                        str15 = null;
                        z4 = false;
                        z6 = false;
                        z8 = false;
                        z9 = false;
                        f15 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        i6 = 0;
                    }
                    if ((j7 & 385) == 0) {
                        str21 = null;
                    } else {
                        ObservableField observableField9 = eVar != null ? eVar.L : null;
                        R(0, observableField9);
                        if (observableField9 != null) {
                            str21 = (String) observableField9.e();
                        } else {
                            str21 = null;
                        }
                    }
                    if ((j7 & 386) != 0) {
                        ObservableField observableField10 = eVar != null ? eVar.R : null;
                        j9 = j7;
                        R(1, observableField10);
                        if (observableField10 != null) {
                            gVar4 = (in.swiggy.android.dls.addbutton.g) observableField10.e();
                        }
                        if ((j9 & 388) == 0) {
                            z10 = false;
                        } else {
                            if (eVar != null) {
                                observableBoolean4 = eVar.y;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(2, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z10 = observableBoolean4.b;
                            } else {
                                z10 = false;
                            }
                        }
                        if ((j9 & 392) != 0) {
                            if (eVar != null) {
                                observableField4 = eVar.F;
                            } else {
                                observableField4 = null;
                            }
                            gVar5 = gVar4;
                            R(3, observableField4);
                            if (observableField4 != null) {
                                str22 = (String) observableField4.e();
                            }
                            if ((j9 & 400) != 0) {
                                if (eVar != null) {
                                    observableField3 = eVar.x;
                                } else {
                                    observableField3 = null;
                                }
                                str23 = str22;
                                R(4, observableField3);
                                if (observableField3 != null) {
                                    str24 = (String) observableField3.e();
                                }
                                if ((j9 & 416) != 0) {
                                    if (eVar != null) {
                                        observableBoolean3 = eVar.z;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    str25 = str24;
                                    R(5, observableBoolean3);
                                    z11 = observableBoolean3 != null ? observableBoolean3.b : false;
                                    if ((j9 & 448) != 0) {
                                        if (eVar != null) {
                                            observableField2 = eVar.E;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(6, observableField2);
                                        str17 = str21;
                                        str16 = str23;
                                        str12 = str25;
                                        z5 = z11;
                                        str18 = str20;
                                        str13 = str19;
                                        hVar3 = hVar4;
                                        z7 = z10;
                                        gVar3 = gVar5;
                                        iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                                        i5 = i6;
                                        j8 = j9;
                                    } else {
                                        str17 = str21;
                                        i5 = i6;
                                        j8 = j9;
                                        str16 = str23;
                                        str12 = str25;
                                        z5 = z11;
                                        str18 = str20;
                                        str13 = str19;
                                        hVar3 = hVar4;
                                        z7 = z10;
                                        gVar3 = gVar5;
                                        iF = 0;
                                    }
                                } else {
                                    str25 = str24;
                                }
                                if ((j9 & 448) != 0) {
                                    if (eVar != null) {
                                        observableField2 = eVar.E;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(6, observableField2);
                                    str17 = str21;
                                    str16 = str23;
                                    str12 = str25;
                                    z5 = z11;
                                    str18 = str20;
                                    str13 = str19;
                                    hVar3 = hVar4;
                                    z7 = z10;
                                    gVar3 = gVar5;
                                    iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                                    i5 = i6;
                                    j8 = j9;
                                } else {
                                    str17 = str21;
                                    i5 = i6;
                                    j8 = j9;
                                    str16 = str23;
                                    str12 = str25;
                                    z5 = z11;
                                    str18 = str20;
                                    str13 = str19;
                                    hVar3 = hVar4;
                                    z7 = z10;
                                    gVar3 = gVar5;
                                    iF = 0;
                                }
                            } else {
                                str23 = str22;
                            }
                            str24 = null;
                            if ((j9 & 416) != 0) {
                                if (eVar != null) {
                                    observableBoolean3 = eVar.z;
                                } else {
                                    observableBoolean3 = null;
                                }
                                str25 = str24;
                                R(5, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j9 & 448) != 0) {
                                    if (eVar != null) {
                                        observableField2 = eVar.E;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(6, observableField2);
                                    str17 = str21;
                                    str16 = str23;
                                    str12 = str25;
                                    z5 = z11;
                                    str18 = str20;
                                    str13 = str19;
                                    hVar3 = hVar4;
                                    z7 = z10;
                                    gVar3 = gVar5;
                                    iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                                    i5 = i6;
                                    j8 = j9;
                                } else {
                                    str17 = str21;
                                    i5 = i6;
                                    j8 = j9;
                                    str16 = str23;
                                    str12 = str25;
                                    z5 = z11;
                                    str18 = str20;
                                    str13 = str19;
                                    hVar3 = hVar4;
                                    z7 = z10;
                                    gVar3 = gVar5;
                                    iF = 0;
                                }
                            } else {
                                str25 = str24;
                            }
                            if ((j9 & 448) != 0) {
                                if (eVar != null) {
                                    observableField2 = eVar.E;
                                } else {
                                    observableField2 = null;
                                }
                                R(6, observableField2);
                                str17 = str21;
                                str16 = str23;
                                str12 = str25;
                                z5 = z11;
                                str18 = str20;
                                str13 = str19;
                                hVar3 = hVar4;
                                z7 = z10;
                                gVar3 = gVar5;
                                iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                                i5 = i6;
                                j8 = j9;
                            } else {
                                str17 = str21;
                                i5 = i6;
                                j8 = j9;
                                str16 = str23;
                                str12 = str25;
                                z5 = z11;
                                str18 = str20;
                                str13 = str19;
                                hVar3 = hVar4;
                                z7 = z10;
                                gVar3 = gVar5;
                                iF = 0;
                            }
                        } else {
                            gVar5 = gVar4;
                        }
                        str22 = null;
                        if ((j9 & 400) != 0) {
                            if (eVar != null) {
                                observableField3 = eVar.x;
                            } else {
                                observableField3 = null;
                            }
                            str23 = str22;
                            R(4, observableField3);
                            if (observableField3 != null) {
                                str24 = (String) observableField3.e();
                            }
                            if ((j9 & 416) != 0) {
                                if (eVar != null) {
                                    observableBoolean3 = eVar.z;
                                } else {
                                    observableBoolean3 = null;
                                }
                                str25 = str24;
                                R(5, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j9 & 448) != 0) {
                                    if (eVar != null) {
                                        observableField2 = eVar.E;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(6, observableField2);
                                    str17 = str21;
                                    str16 = str23;
                                    str12 = str25;
                                    z5 = z11;
                                    str18 = str20;
                                    str13 = str19;
                                    hVar3 = hVar4;
                                    z7 = z10;
                                    gVar3 = gVar5;
                                    iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                                    i5 = i6;
                                    j8 = j9;
                                } else {
                                    str17 = str21;
                                    i5 = i6;
                                    j8 = j9;
                                    str16 = str23;
                                    str12 = str25;
                                    z5 = z11;
                                    str18 = str20;
                                    str13 = str19;
                                    hVar3 = hVar4;
                                    z7 = z10;
                                    gVar3 = gVar5;
                                    iF = 0;
                                }
                            } else {
                                str25 = str24;
                            }
                            if ((j9 & 448) != 0) {
                                if (eVar != null) {
                                    observableField2 = eVar.E;
                                } else {
                                    observableField2 = null;
                                }
                                R(6, observableField2);
                                str17 = str21;
                                str16 = str23;
                                str12 = str25;
                                z5 = z11;
                                str18 = str20;
                                str13 = str19;
                                hVar3 = hVar4;
                                z7 = z10;
                                gVar3 = gVar5;
                                iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                                i5 = i6;
                                j8 = j9;
                            } else {
                                str17 = str21;
                                i5 = i6;
                                j8 = j9;
                                str16 = str23;
                                str12 = str25;
                                z5 = z11;
                                str18 = str20;
                                str13 = str19;
                                hVar3 = hVar4;
                                z7 = z10;
                                gVar3 = gVar5;
                                iF = 0;
                            }
                        } else {
                            str23 = str22;
                        }
                        str24 = null;
                        if ((j9 & 416) != 0) {
                            if (eVar != null) {
                                observableBoolean3 = eVar.z;
                            } else {
                                observableBoolean3 = null;
                            }
                            str25 = str24;
                            R(5, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j9 & 448) != 0) {
                                if (eVar != null) {
                                    observableField2 = eVar.E;
                                } else {
                                    observableField2 = null;
                                }
                                R(6, observableField2);
                                str17 = str21;
                                str16 = str23;
                                str12 = str25;
                                z5 = z11;
                                str18 = str20;
                                str13 = str19;
                                hVar3 = hVar4;
                                z7 = z10;
                                gVar3 = gVar5;
                                iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                                i5 = i6;
                                j8 = j9;
                            } else {
                                str17 = str21;
                                i5 = i6;
                                j8 = j9;
                                str16 = str23;
                                str12 = str25;
                                z5 = z11;
                                str18 = str20;
                                str13 = str19;
                                hVar3 = hVar4;
                                z7 = z10;
                                gVar3 = gVar5;
                                iF = 0;
                            }
                        } else {
                            str25 = str24;
                        }
                        if ((j9 & 448) != 0) {
                            if (eVar != null) {
                                observableField2 = eVar.E;
                            } else {
                                observableField2 = null;
                            }
                            R(6, observableField2);
                            str17 = str21;
                            str16 = str23;
                            str12 = str25;
                            z5 = z11;
                            str18 = str20;
                            str13 = str19;
                            hVar3 = hVar4;
                            z7 = z10;
                            gVar3 = gVar5;
                            iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                            i5 = i6;
                            j8 = j9;
                        } else {
                            str17 = str21;
                            i5 = i6;
                            j8 = j9;
                            str16 = str23;
                            str12 = str25;
                            z5 = z11;
                            str18 = str20;
                            str13 = str19;
                            hVar3 = hVar4;
                            z7 = z10;
                            gVar3 = gVar5;
                            iF = 0;
                        }
                    } else {
                        j9 = j7;
                    }
                    gVar4 = null;
                    if ((j9 & 388) == 0) {
                        z10 = false;
                    } else {
                        if (eVar != null) {
                            observableBoolean4 = eVar.y;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(2, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z10 = observableBoolean4.b;
                        } else {
                            z10 = false;
                        }
                    }
                    if ((j9 & 392) != 0) {
                        if (eVar != null) {
                            observableField4 = eVar.F;
                        } else {
                            observableField4 = null;
                        }
                        gVar5 = gVar4;
                        R(3, observableField4);
                        if (observableField4 != null) {
                            str22 = (String) observableField4.e();
                        }
                        if ((j9 & 400) != 0) {
                            if (eVar != null) {
                                observableField3 = eVar.x;
                            } else {
                                observableField3 = null;
                            }
                            str23 = str22;
                            R(4, observableField3);
                            if (observableField3 != null) {
                                str24 = (String) observableField3.e();
                            }
                            if ((j9 & 416) != 0) {
                                if (eVar != null) {
                                    observableBoolean3 = eVar.z;
                                } else {
                                    observableBoolean3 = null;
                                }
                                str25 = str24;
                                R(5, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j9 & 448) != 0) {
                                    if (eVar != null) {
                                        observableField2 = eVar.E;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(6, observableField2);
                                    str17 = str21;
                                    str16 = str23;
                                    str12 = str25;
                                    z5 = z11;
                                    str18 = str20;
                                    str13 = str19;
                                    hVar3 = hVar4;
                                    z7 = z10;
                                    gVar3 = gVar5;
                                    iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                                    i5 = i6;
                                    j8 = j9;
                                } else {
                                    str17 = str21;
                                    i5 = i6;
                                    j8 = j9;
                                    str16 = str23;
                                    str12 = str25;
                                    z5 = z11;
                                    str18 = str20;
                                    str13 = str19;
                                    hVar3 = hVar4;
                                    z7 = z10;
                                    gVar3 = gVar5;
                                    iF = 0;
                                }
                            } else {
                                str25 = str24;
                            }
                            if ((j9 & 448) != 0) {
                                if (eVar != null) {
                                    observableField2 = eVar.E;
                                } else {
                                    observableField2 = null;
                                }
                                R(6, observableField2);
                                str17 = str21;
                                str16 = str23;
                                str12 = str25;
                                z5 = z11;
                                str18 = str20;
                                str13 = str19;
                                hVar3 = hVar4;
                                z7 = z10;
                                gVar3 = gVar5;
                                iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                                i5 = i6;
                                j8 = j9;
                            } else {
                                str17 = str21;
                                i5 = i6;
                                j8 = j9;
                                str16 = str23;
                                str12 = str25;
                                z5 = z11;
                                str18 = str20;
                                str13 = str19;
                                hVar3 = hVar4;
                                z7 = z10;
                                gVar3 = gVar5;
                                iF = 0;
                            }
                        } else {
                            str23 = str22;
                        }
                        str24 = null;
                        if ((j9 & 416) != 0) {
                            if (eVar != null) {
                                observableBoolean3 = eVar.z;
                            } else {
                                observableBoolean3 = null;
                            }
                            str25 = str24;
                            R(5, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j9 & 448) != 0) {
                                if (eVar != null) {
                                    observableField2 = eVar.E;
                                } else {
                                    observableField2 = null;
                                }
                                R(6, observableField2);
                                str17 = str21;
                                str16 = str23;
                                str12 = str25;
                                z5 = z11;
                                str18 = str20;
                                str13 = str19;
                                hVar3 = hVar4;
                                z7 = z10;
                                gVar3 = gVar5;
                                iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                                i5 = i6;
                                j8 = j9;
                            } else {
                                str17 = str21;
                                i5 = i6;
                                j8 = j9;
                                str16 = str23;
                                str12 = str25;
                                z5 = z11;
                                str18 = str20;
                                str13 = str19;
                                hVar3 = hVar4;
                                z7 = z10;
                                gVar3 = gVar5;
                                iF = 0;
                            }
                        } else {
                            str25 = str24;
                        }
                        if ((j9 & 448) != 0) {
                            if (eVar != null) {
                                observableField2 = eVar.E;
                            } else {
                                observableField2 = null;
                            }
                            R(6, observableField2);
                            str17 = str21;
                            str16 = str23;
                            str12 = str25;
                            z5 = z11;
                            str18 = str20;
                            str13 = str19;
                            hVar3 = hVar4;
                            z7 = z10;
                            gVar3 = gVar5;
                            iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                            i5 = i6;
                            j8 = j9;
                        } else {
                            str17 = str21;
                            i5 = i6;
                            j8 = j9;
                            str16 = str23;
                            str12 = str25;
                            z5 = z11;
                            str18 = str20;
                            str13 = str19;
                            hVar3 = hVar4;
                            z7 = z10;
                            gVar3 = gVar5;
                            iF = 0;
                        }
                    } else {
                        gVar5 = gVar4;
                    }
                    str22 = null;
                    if ((j9 & 400) != 0) {
                        if (eVar != null) {
                            observableField3 = eVar.x;
                        } else {
                            observableField3 = null;
                        }
                        str23 = str22;
                        R(4, observableField3);
                        if (observableField3 != null) {
                            str24 = (String) observableField3.e();
                        }
                        if ((j9 & 416) != 0) {
                            if (eVar != null) {
                                observableBoolean3 = eVar.z;
                            } else {
                                observableBoolean3 = null;
                            }
                            str25 = str24;
                            R(5, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j9 & 448) != 0) {
                                if (eVar != null) {
                                    observableField2 = eVar.E;
                                } else {
                                    observableField2 = null;
                                }
                                R(6, observableField2);
                                str17 = str21;
                                str16 = str23;
                                str12 = str25;
                                z5 = z11;
                                str18 = str20;
                                str13 = str19;
                                hVar3 = hVar4;
                                z7 = z10;
                                gVar3 = gVar5;
                                iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                                i5 = i6;
                                j8 = j9;
                            } else {
                                str17 = str21;
                                i5 = i6;
                                j8 = j9;
                                str16 = str23;
                                str12 = str25;
                                z5 = z11;
                                str18 = str20;
                                str13 = str19;
                                hVar3 = hVar4;
                                z7 = z10;
                                gVar3 = gVar5;
                                iF = 0;
                            }
                        } else {
                            str25 = str24;
                        }
                        if ((j9 & 448) != 0) {
                            if (eVar != null) {
                                observableField2 = eVar.E;
                            } else {
                                observableField2 = null;
                            }
                            R(6, observableField2);
                            str17 = str21;
                            str16 = str23;
                            str12 = str25;
                            z5 = z11;
                            str18 = str20;
                            str13 = str19;
                            hVar3 = hVar4;
                            z7 = z10;
                            gVar3 = gVar5;
                            iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                            i5 = i6;
                            j8 = j9;
                        } else {
                            str17 = str21;
                            i5 = i6;
                            j8 = j9;
                            str16 = str23;
                            str12 = str25;
                            z5 = z11;
                            str18 = str20;
                            str13 = str19;
                            hVar3 = hVar4;
                            z7 = z10;
                            gVar3 = gVar5;
                            iF = 0;
                        }
                    } else {
                        str23 = str22;
                    }
                    str24 = null;
                    if ((j9 & 416) != 0) {
                        if (eVar != null) {
                            observableBoolean3 = eVar.z;
                        } else {
                            observableBoolean3 = null;
                        }
                        str25 = str24;
                        R(5, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j9 & 448) != 0) {
                            if (eVar != null) {
                                observableField2 = eVar.E;
                            } else {
                                observableField2 = null;
                            }
                            R(6, observableField2);
                            str17 = str21;
                            str16 = str23;
                            str12 = str25;
                            z5 = z11;
                            str18 = str20;
                            str13 = str19;
                            hVar3 = hVar4;
                            z7 = z10;
                            gVar3 = gVar5;
                            iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                            i5 = i6;
                            j8 = j9;
                        } else {
                            str17 = str21;
                            i5 = i6;
                            j8 = j9;
                            str16 = str23;
                            str12 = str25;
                            z5 = z11;
                            str18 = str20;
                            str13 = str19;
                            hVar3 = hVar4;
                            z7 = z10;
                            gVar3 = gVar5;
                            iF = 0;
                        }
                    } else {
                        str25 = str24;
                    }
                    if ((j9 & 448) != 0) {
                        if (eVar != null) {
                            observableField2 = eVar.E;
                        } else {
                            observableField2 = null;
                        }
                        R(6, observableField2);
                        str17 = str21;
                        str16 = str23;
                        str12 = str25;
                        z5 = z11;
                        str18 = str20;
                        str13 = str19;
                        hVar3 = hVar4;
                        z7 = z10;
                        gVar3 = gVar5;
                        iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
                        i5 = i6;
                        j8 = j9;
                    } else {
                        str17 = str21;
                        i5 = i6;
                        j8 = j9;
                        str16 = str23;
                        str12 = str25;
                        z5 = z11;
                        str18 = str20;
                        str13 = str19;
                        hVar3 = hVar4;
                        z7 = z10;
                        gVar3 = gVar5;
                        iF = 0;
                    }
                } else {
                    str12 = null;
                    hVar3 = null;
                    str13 = null;
                    str14 = null;
                    str15 = null;
                    str16 = null;
                    str17 = null;
                    i5 = 0;
                    z4 = false;
                    z5 = false;
                    z6 = false;
                    z7 = false;
                    z8 = false;
                    z9 = false;
                    f15 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    iF = 0;
                    j8 = j7;
                    str18 = null;
                    gVar3 = null;
                }
                boolean z16 = z7;
                if ((j8 & 384) != 0) {
                    com.facebook.appevents.c.z0((AddItemButtonV2) this.B, z4);
                    ((LinearLayout) this.H).setAlpha(f15);
                    in.swiggy.android.commonsui.bindingadapters.u.f(this.z, str15, hVar3, BucketKey$BucketKeyValue.AGGRESSIVE);
                    com.facebook.appevents.c.z0((DlsTextView) this.I, z6);
                    com.bumptech.glide.d.y0((DlsTextView) this.K, str13);
                    com.bumptech.glide.d.y0((DlsTextView) this.L, str14);
                    com.facebook.appevents.c.z0((DlsTextView) this.L, z9);
                    com.bumptech.glide.d.y0((DlsStrikethroughTextView) this.D, str18);
                    com.facebook.appevents.c.z0((DlsStrikethroughTextView) this.D, z8);
                    kotlin.jvm.internal.m.d((AppCompatImageView) this.F, i5);
                }
                if ((j8 & 386) != 0) {
                    ((AddItemButtonV2) this.B).setDataModel(gVar3);
                }
                if ((j8 & 416) != 0) {
                    com.facebook.appevents.c.z0((AppCompatImageView) this.C, z5);
                }
                if ((j8 & 256) != 0) {
                    LinearLayout linearLayout = (LinearLayout) this.H;
                    linearLayout.getClass();
                    linearLayout.setClipToOutline(true);
                }
                if ((j8 & 400) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.J, str12);
                }
                if ((j8 & 388) != 0) {
                    com.facebook.appevents.c.z0((DlsTextView) this.J, z16);
                    com.facebook.appevents.c.z0((DiscountRibbon) this.E, z16);
                }
                if ((j8 & 392) != 0) {
                    com.bumptech.glide.d.y0(this.x, str16);
                }
                if ((j8 & 448) != 0) {
                    kotlin.jvm.internal.m.X(this.x, iF);
                }
                if ((j8 & 385) != 0) {
                    com.bumptech.glide.d.y0(this.y, str17);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j10 = this.A;
                    this.A = 0L;
                    break;
                }
                in.swiggy.android.widget.instamart.item.grid.viewModel.a2 a2Var = (in.swiggy.android.widget.instamart.item.grid.viewModel.a2) this.J;
                if ((511 & j10) != 0) {
                    if ((j10 & 385) == 0) {
                        str32 = null;
                    } else {
                        ObservableField observableField11 = a2Var != null ? a2Var.o : null;
                        R(0, observableField11);
                        if (observableField11 != null) {
                            str32 = (String) observableField11.e();
                        } else {
                            str32 = null;
                        }
                    }
                    if ((j10 & 386) != 0) {
                        qVar = a2Var != null ? a2Var.v : null;
                        T(1, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j10 & 388) == 0) {
                        str33 = null;
                    } else {
                        ObservableField observableField12 = a2Var != null ? a2Var.q : null;
                        R(2, observableField12);
                        if (observableField12 != null) {
                            str33 = (String) observableField12.e();
                        } else {
                            str33 = null;
                        }
                    }
                    if ((j10 & 416) != 0) {
                        if (a2Var != null) {
                            hVar6 = (in.swiggy.android.dls.imageloading.h) a2Var.u.getF87262a();
                            observableField5 = a2Var.s;
                        } else {
                            observableField5 = null;
                            hVar6 = null;
                        }
                        R(5, observableField5);
                        str28 = observableField5 != null ? (String) observableField5.e() : null;
                    } else {
                        str28 = null;
                        hVar6 = null;
                    }
                    long j19 = j10 & 384;
                    if (j19 != 0) {
                        if (a2Var != null) {
                            aVar3 = a2Var.x;
                            zIsAvailable = a2Var.f74153c.getItem().isAvailable();
                            map2 = (HashMap) a2Var.y.getF87262a();
                            float fFloatValue = ((Number) a2Var.z.getF87262a()).floatValue();
                            cVar = (in.swiggy.android.splash_revamped.databinding.c) this.L;
                            if (cVar == null) {
                                cVar = new in.swiggy.android.splash_revamped.databinding.c(25);
                                this.L = cVar;
                            }
                            cVar.b = a2Var;
                            f17 = fFloatValue;
                        } else {
                            aVar3 = null;
                            cVar = null;
                            map2 = null;
                            zIsAvailable = false;
                            f17 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (j19 != 0) {
                            j10 |= zIsAvailable ? 5120L : 2560L;
                        }
                        i8 = zIsAvailable ? 4 : 0;
                    } else {
                        j12 = 0;
                        aVar3 = null;
                        cVar = null;
                        map2 = null;
                        i8 = 0;
                        zIsAvailable = false;
                        f17 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j10 & 392) == j12) {
                        str30 = null;
                    } else {
                        ObservableField observableField13 = a2Var != null ? a2Var.p : null;
                        R(3, observableField13);
                        if (observableField13 != null) {
                            str30 = (String) observableField13.e();
                        } else {
                            str30 = null;
                        }
                    }
                    if ((j10 & 400) != j12) {
                        ObservableField observableField14 = a2Var != null ? a2Var.r : null;
                        aVar4 = aVar3;
                        R(4, observableField14);
                        if (observableField14 != null) {
                            drawable2 = (Drawable) observableField14.e();
                        }
                        if ((j10 & 448) != j12) {
                            if (a2Var != null) {
                                observableArrayList = a2Var.w;
                            } else {
                                observableArrayList = null;
                            }
                            Drawable drawable3 = drawable2;
                            T(6, observableArrayList);
                            if (observableArrayList != null) {
                                zIsEmpty = observableArrayList.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z14 = zIsAvailable;
                            map = map2;
                            i7 = i8;
                            str31 = str32;
                            drawable = drawable3;
                            str29 = str33;
                            hVar5 = hVar6;
                            f16 = f17;
                            long j20 = j10;
                            z13 = !zIsEmpty;
                            aVar2 = aVar4;
                            j11 = j20;
                        } else {
                            Drawable drawable4 = drawable2;
                            map = map2;
                            observableArrayList = null;
                            aVar2 = aVar4;
                            i7 = i8;
                            z14 = zIsAvailable;
                            str29 = str33;
                            str31 = str32;
                            hVar5 = hVar6;
                            drawable = drawable4;
                            f16 = f17;
                            j11 = j10;
                            z13 = false;
                        }
                    } else {
                        aVar4 = aVar3;
                    }
                    drawable2 = null;
                    if ((j10 & 448) != j12) {
                        if (a2Var != null) {
                            observableArrayList = a2Var.w;
                        } else {
                            observableArrayList = null;
                        }
                        Drawable drawable5 = drawable2;
                        T(6, observableArrayList);
                        if (observableArrayList != null) {
                            zIsEmpty = observableArrayList.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z14 = zIsAvailable;
                        map = map2;
                        i7 = i8;
                        str31 = str32;
                        drawable = drawable5;
                        str29 = str33;
                        hVar5 = hVar6;
                        f16 = f17;
                        long j21 = j10;
                        z13 = !zIsEmpty;
                        aVar2 = aVar4;
                        j11 = j21;
                    } else {
                        Drawable drawable6 = drawable2;
                        map = map2;
                        observableArrayList = null;
                        aVar2 = aVar4;
                        i7 = i8;
                        z14 = zIsAvailable;
                        str29 = str33;
                        str31 = str32;
                        hVar5 = hVar6;
                        drawable = drawable6;
                        f16 = f17;
                        j11 = j10;
                        z13 = false;
                    }
                } else {
                    j12 = 0;
                    j11 = j10;
                    aVar2 = null;
                    str28 = null;
                    cVar = null;
                    hVar5 = null;
                    str29 = null;
                    str30 = null;
                    observableArrayList = null;
                    drawable = null;
                    qVar = null;
                    str31 = null;
                    map = null;
                    z13 = false;
                    f16 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    i7 = 0;
                    z14 = false;
                }
                if ((j11 & 4096) != j12) {
                    z15 = !(a2Var != null ? a2Var.f74153c.getItem().getInStock() : false);
                } else {
                    z15 = false;
                }
                long j22 = j11 & 384;
                if (j22 == j12 || !z14) {
                    z15 = false;
                }
                if (j22 != j12) {
                    ((FrameLayout) this.B).setAlpha(f16);
                    com.facebook.appevents.c.o0((FrameLayout) this.B, cVar);
                    ((LinearLayout) this.D).setAlpha(f16);
                    this.C.setAlpha(f16);
                    ((SwiggyCommonRecyclerView) this.E).setAlpha(f16);
                    in.swiggy.android.commonsui.bindingadapters.g.v0((SwiggyCommonRecyclerView) this.E, aVar2);
                    in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.E, map, true, false, null, null, 0, 0, null, false, null);
                    this.z.setAlpha(f16);
                    ((SwiggyCommonRecyclerView) this.F).setAlpha(f16);
                    in.swiggy.android.commonsui.bindingadapters.g.v0((SwiggyCommonRecyclerView) this.F, aVar2);
                    in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.F, map, true, false, null, null, 0, 0, null, false, null);
                    ((CommonImageView) this.H).setAlpha(f16);
                    com.facebook.appevents.c.z0((CommonImageView) this.H, z15);
                    kotlin.jvm.internal.m.d((LinearLayout) this.I, i7);
                }
                if ((j11 & 392) != j12) {
                    com.bumptech.glide.d.y0(this.x, str30);
                }
                if ((j11 & 448) != j12) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.E, observableArrayList);
                    com.facebook.appevents.c.z0((SwiggyCommonRecyclerView) this.E, z13);
                }
                if ((j11 & 416) != j12) {
                    in.swiggy.android.commonsui.bindingadapters.u.f(this.z, str28, hVar5, BucketKey$BucketKeyValue.AGGRESSIVE);
                }
                if ((j11 & 388) != j12) {
                    com.bumptech.glide.d.y0((DlsTextView) this.K, str29);
                }
                if ((j11 & 400) != j12) {
                    ((ConstraintLayout) this.G).setBackground(drawable);
                }
                if ((j11 & 386) != j12) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.F, qVar);
                }
                if ((j11 & 385) != j12) {
                    com.bumptech.glide.d.y0(this.y, str31);
                    return;
                }
                return;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    try {
                        return this.A != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.A != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.A != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.A = 256L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.A = 256L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.A = 256L;
                    break;
                }
                C();
                return;
        }
    }
}
