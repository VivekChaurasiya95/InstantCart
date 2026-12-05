package in.swiggy.android.commonapp.databinding;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.commonsui.view.AspectRatioImageViewNew;
import in.swiggy.android.commonsui.view.shimmer.ShimmerFrameLayout;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.onelabel.OneBanner;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.InventoryStatus;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardData;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaImageCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaVideoCard;
import in.swiggy.android.view.SwiggyButton;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.view.SwiggyTextView;
import in.swiggy.dls.common_component_kit.view.hump.DineoutHumpShapeView;
import in.swiggy.dls.componentkit.overlay.Overlay;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends androidx.databinding.z implements in.swiggy.android.instamart_widgets.generated.callback.a {
    public final View A;
    public final View B;
    public Object C;
    public Object D;
    public Object E;
    public Object F;
    public Object G;
    public final /* synthetic */ int w;
    public final View x;
    public long y;
    public final View z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(androidx.databinding.g gVar, View view, int i2) {
        super(8, view, gVar);
        this.w = i2;
        int i3 = 6;
        switch (i2) {
            case 1:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, null);
                View view2 = (View) objArrX[1];
                DlsTextView dlsTextView = (DlsTextView) objArrX[5];
                AspectRatioImageViewNew aspectRatioImageViewNew = (AspectRatioImageViewNew) objArrX[2];
                View view3 = (View) objArrX[6];
                DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
                DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
                super(1, view, gVar);
                this.z = view2;
                this.x = dlsTextView;
                this.A = aspectRatioImageViewNew;
                this.B = view3;
                this.C = dlsTextView2;
                this.D = dlsTextView3;
                this.y = -1L;
                view2.setTag(null);
                dlsTextView.setTag(null);
                aspectRatioImageViewNew.setTag(null);
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
                this.F = constraintLayout;
                constraintLayout.setTag(null);
                view3.setTag(null);
                dlsTextView2.setTag(null);
                dlsTextView3.setTag(null);
                K(view);
                t();
                break;
            case 2:
                Object[] objArrX2 = androidx.databinding.z.x(gVar, view, 7, null, null);
                View view4 = (View) objArrX2[1];
                DlsTextView dlsTextView4 = (DlsTextView) objArrX2[5];
                ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) objArrX2[2];
                View view5 = (View) objArrX2[6];
                DlsTextView dlsTextView5 = (DlsTextView) objArrX2[4];
                DlsTextView dlsTextView6 = (DlsTextView) objArrX2[3];
                super(2, view, gVar);
                this.z = view4;
                this.x = dlsTextView4;
                this.A = exoPlayerCustomVideoView;
                this.B = view5;
                this.C = dlsTextView5;
                this.D = dlsTextView6;
                this.y = -1L;
                view4.setTag(null);
                dlsTextView4.setTag(null);
                exoPlayerCustomVideoView.setTag(null);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX2[0];
                this.F = constraintLayout2;
                constraintLayout2.setTag(null);
                view5.setTag(null);
                dlsTextView5.setTag(null);
                dlsTextView6.setTag(null);
                K(view);
                t();
                break;
            case 3:
                Object[] objArrX3 = androidx.databinding.z.x(gVar, view, 8, null, null);
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX3[5];
                MaterialCardView materialCardView = (MaterialCardView) objArrX3[4];
                MaterialCardView materialCardView2 = (MaterialCardView) objArrX3[1];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX3[0];
                DineoutHumpShapeView dineoutHumpShapeView = (DineoutHumpShapeView) objArrX3[3];
                ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX3[2];
                DlsTextView dlsTextView7 = (DlsTextView) objArrX3[7];
                DlsTextView dlsTextView8 = (DlsTextView) objArrX3[6];
                super(0, view, gVar);
                this.z = appCompatImageView;
                this.A = materialCardView;
                this.B = materialCardView2;
                this.C = constraintLayout3;
                this.D = dineoutHumpShapeView;
                this.E = shapeableImageView;
                this.x = dlsTextView7;
                this.F = dlsTextView8;
                this.y = -1L;
                appCompatImageView.setTag(null);
                materialCardView.setTag(null);
                materialCardView2.setTag(null);
                constraintLayout3.setTag(null);
                dineoutHumpShapeView.setTag(null);
                shapeableImageView.setTag(null);
                dlsTextView7.setTag(null);
                dlsTextView8.setTag(null);
                K(view);
                t();
                break;
            case 4:
                Object[] objArrX4 = androidx.databinding.z.x(gVar, view, 8, null, null);
                DlsTextView dlsTextView9 = (DlsTextView) objArrX4[7];
                MaterialCardView materialCardView3 = (MaterialCardView) objArrX4[2];
                View view6 = (View) objArrX4[1];
                DlsTextView dlsTextView10 = (DlsTextView) objArrX4[6];
                super(0, view, gVar);
                this.x = dlsTextView9;
                this.z = materialCardView3;
                this.A = view6;
                this.B = dlsTextView10;
                this.y = -1L;
                dlsTextView9.setTag(null);
                ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX4[0];
                this.D = constraintLayout4;
                constraintLayout4.setTag(null);
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX4[3];
                this.E = appCompatImageView2;
                appCompatImageView2.setTag(null);
                View view7 = (View) objArrX4[4];
                this.F = view7;
                view7.setTag(null);
                View view8 = (View) objArrX4[5];
                this.G = view8;
                view8.setTag(null);
                materialCardView3.setTag(null);
                view6.setTag(null);
                dlsTextView10.setTag(null);
                K(view);
                t();
                break;
            case 5:
                Object[] objArrX5 = androidx.databinding.z.x(gVar, view, 7, null, null);
                DlsTextView dlsTextView11 = (DlsTextView) objArrX5[5];
                ImageCard imageCard = (ImageCard) objArrX5[2];
                FrameLayout frameLayout = (FrameLayout) objArrX5[0];
                DlsTextView dlsTextView12 = (DlsTextView) objArrX5[6];
                super(5, view, gVar);
                this.x = dlsTextView11;
                this.z = imageCard;
                this.A = frameLayout;
                this.B = dlsTextView12;
                this.y = -1L;
                dlsTextView11.setTag(null);
                imageCard.setTag(null);
                frameLayout.setTag(null);
                ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrX5[1];
                this.D = constraintLayout5;
                constraintLayout5.setTag(null);
                ImageView imageView = (ImageView) objArrX5[3];
                this.E = imageView;
                imageView.setTag(null);
                DlsTextView dlsTextView13 = (DlsTextView) objArrX5[4];
                this.F = dlsTextView13;
                dlsTextView13.setTag(null);
                dlsTextView12.setTag(null);
                K(view);
                this.G = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, i3);
                t();
                break;
            case 6:
                Object[] objArrX6 = androidx.databinding.z.x(gVar, view, 6, null, null);
                ImageButton imageButton = (ImageButton) objArrX6[1];
                SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX6[3];
                FullWidthButton fullWidthButton = (FullWidthButton) objArrX6[5];
                DlsTextView dlsTextView14 = (DlsTextView) objArrX6[4];
                DlsTextView dlsTextView15 = (DlsTextView) objArrX6[2];
                super(5, view, gVar);
                this.z = imageButton;
                this.A = swiggyImageView;
                this.B = fullWidthButton;
                this.x = dlsTextView14;
                this.C = dlsTextView15;
                this.y = -1L;
                imageButton.setTag(null);
                swiggyImageView.setTag(null);
                ScrollView scrollView = (ScrollView) objArrX6[0];
                this.E = scrollView;
                scrollView.setTag(null);
                fullWidthButton.setTag(null);
                dlsTextView14.setTag(null);
                dlsTextView15.setTag(null);
                K(view);
                t();
                break;
            case 7:
                Object[] objArrX7 = androidx.databinding.z.x(gVar, view, 6, null, null);
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX7[1];
                SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX7[3];
                SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX7[5];
                SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX7[2];
                ConstraintLayout constraintLayout6 = (ConstraintLayout) objArrX7[0];
                SwiggyButton swiggyButton = (SwiggyButton) objArrX7[4];
                super(7, view, gVar);
                this.B = dLSLottieAnimationView;
                this.z = swiggyTextView;
                this.A = swiggyTextView2;
                this.C = swiggyTextView3;
                this.x = constraintLayout6;
                this.D = swiggyButton;
                this.y = -1L;
                dLSLottieAnimationView.setTag(null);
                swiggyTextView.setTag(null);
                swiggyTextView2.setTag(null);
                swiggyTextView3.setTag(null);
                constraintLayout6.setTag(null);
                swiggyButton.setTag(null);
                K(view);
                t();
                break;
            case 8:
                Object[] objArrX8 = androidx.databinding.z.x(gVar, view, 8, null, null);
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX8[7];
                ConstraintLayout constraintLayout7 = (ConstraintLayout) objArrX8[0];
                ImageView imageView2 = (ImageView) objArrX8[2];
                CardView cardView = (CardView) objArrX8[1];
                DlsTextView dlsTextView16 = (DlsTextView) objArrX8[5];
                OneBanner oneBanner = (OneBanner) objArrX8[4];
                Overlay overlay = (Overlay) objArrX8[3];
                DlsTextView dlsTextView17 = (DlsTextView) objArrX8[6];
                super(0, view, gVar);
                this.z = appCompatImageView3;
                this.A = constraintLayout7;
                this.B = imageView2;
                this.C = cardView;
                this.x = dlsTextView16;
                this.D = oneBanner;
                this.E = overlay;
                this.F = dlsTextView17;
                this.y = -1L;
                appCompatImageView3.setTag(null);
                constraintLayout7.setTag(null);
                imageView2.setTag(null);
                cardView.setTag(null);
                dlsTextView16.setTag(null);
                oneBanner.setTag(null);
                overlay.setTag(null);
                dlsTextView17.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX9 = androidx.databinding.z.x(gVar, view, 5, null, null);
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX9[3];
                LinearLayout linearLayout = (LinearLayout) objArrX9[0];
                DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX9[2];
                DlsTextView dlsTextView18 = (DlsTextView) objArrX9[4];
                DLSLottieAnimationView dLSLottieAnimationView3 = (DLSLottieAnimationView) objArrX9[1];
                this.z = shimmerFrameLayout;
                this.A = linearLayout;
                this.B = dLSLottieAnimationView2;
                this.x = dlsTextView18;
                this.C = dLSLottieAnimationView3;
                this.y = -1L;
                shimmerFrameLayout.setTag(null);
                linearLayout.setTag(null);
                dLSLottieAnimationView2.setTag(null);
                dlsTextView18.setTag(null);
                dLSLottieAnimationView3.setTag(null);
                K(view);
                t();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fe  */
    private final void Z() {
        long j2;
        long j3;
        long j4;
        long j5;
        in.swiggy.android.ratingpage.databinding.a aVar;
        int iF;
        String str;
        String str2;
        String str3;
        in.swiggy.android.ratingpage.databinding.a aVar2;
        String str4;
        String str5;
        String str6;
        String str7;
        in.swiggy.android.ratingpage.databinding.a aVar3;
        String str8;
        String str9;
        ObservableField observableField;
        Integer num;
        ObservableField observableField2;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.ratingpage.viewmodels.a aVar4 = (in.swiggy.android.ratingpage.viewmodels.a) this.E;
        if ((255 & j2) != 0) {
            if ((j2 & 133) == 0) {
                str6 = null;
            } else {
                ObservableField observableField4 = aVar4 != null ? aVar4.I : null;
                R(0, observableField4);
                if (observableField4 != null) {
                    str6 = (String) observableField4.e();
                } else {
                    str6 = null;
                }
            }
            j4 = 196;
            if ((j2 & 134) == 0) {
                str7 = null;
            } else {
                ObservableField observableField5 = aVar4 != null ? aVar4.K : null;
                R(1, observableField5);
                if (observableField5 != null) {
                    str7 = (String) observableField5.e();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & 132) == 0 || aVar4 == null) {
                aVar3 = null;
                aVar2 = null;
            } else {
                aVar2 = (in.swiggy.android.ratingpage.databinding.a) this.F;
                if (aVar2 == null) {
                    aVar2 = new in.swiggy.android.ratingpage.databinding.a(1);
                    this.F = aVar2;
                }
                aVar2.b = aVar4;
                aVar3 = (in.swiggy.android.ratingpage.databinding.a) this.G;
                if (aVar3 == null) {
                    aVar3 = new in.swiggy.android.ratingpage.databinding.a(0);
                    this.G = aVar3;
                }
                aVar3.b = aVar4;
            }
            if ((j2 & 140) != 0) {
                ObservableField observableField6 = aVar4 != null ? aVar4.H : null;
                j5 = 164;
                R(3, observableField6);
                str8 = observableField6 != null ? (String) observableField6.e() : null;
                if ((j2 & 148) == 0) {
                    str4 = null;
                } else {
                    if (aVar4 != null) {
                        observableField3 = aVar4.F;
                    } else {
                        observableField3 = null;
                    }
                    R(4, observableField3);
                    if (observableField3 != null) {
                        str4 = (String) observableField3.e();
                    } else {
                        str4 = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (aVar4 != null) {
                        observableField2 = aVar4.G;
                    } else {
                        observableField2 = null;
                    }
                    j3 = 148;
                    R(5, observableField2);
                    str9 = observableField2 != null ? (String) observableField2.e() : null;
                    if ((j2 & 196) != 0) {
                        if (aVar4 != null) {
                            observableField = aVar4.J;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        str5 = str7;
                        str3 = str6;
                        str2 = str8;
                        iF = androidx.databinding.z.F(num);
                        aVar = aVar3;
                        str = str9;
                    } else {
                        aVar = aVar3;
                        str5 = str7;
                        str = str9;
                        str3 = str6;
                        str2 = str8;
                        iF = 0;
                    }
                } else {
                    j3 = 148;
                }
                if ((j2 & 196) != 0) {
                    if (aVar4 != null) {
                        observableField = aVar4.J;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    str5 = str7;
                    str3 = str6;
                    str2 = str8;
                    iF = androidx.databinding.z.F(num);
                    aVar = aVar3;
                    str = str9;
                } else {
                    aVar = aVar3;
                    str5 = str7;
                    str = str9;
                    str3 = str6;
                    str2 = str8;
                    iF = 0;
                }
            } else {
                j5 = 164;
            }
            if ((j2 & 148) == 0) {
                str4 = null;
            } else {
                if (aVar4 != null) {
                    observableField3 = aVar4.F;
                } else {
                    observableField3 = null;
                }
                R(4, observableField3);
                if (observableField3 != null) {
                    str4 = (String) observableField3.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & j5) != 0) {
                if (aVar4 != null) {
                    observableField2 = aVar4.G;
                } else {
                    observableField2 = null;
                }
                j3 = 148;
                R(5, observableField2);
                if (observableField2 != null) {
                }
                if ((j2 & 196) != 0) {
                    if (aVar4 != null) {
                        observableField = aVar4.J;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    str5 = str7;
                    str3 = str6;
                    str2 = str8;
                    iF = androidx.databinding.z.F(num);
                    aVar = aVar3;
                    str = str9;
                } else {
                    aVar = aVar3;
                    str5 = str7;
                    str = str9;
                    str3 = str6;
                    str2 = str8;
                    iF = 0;
                }
            } else {
                j3 = 148;
            }
            if ((j2 & 196) != 0) {
                if (aVar4 != null) {
                    observableField = aVar4.J;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                str5 = str7;
                str3 = str6;
                str2 = str8;
                iF = androidx.databinding.z.F(num);
                aVar = aVar3;
                str = str9;
            } else {
                aVar = aVar3;
                str5 = str7;
                str = str9;
                str3 = str6;
                str2 = str8;
                iF = 0;
            }
        } else {
            j3 = 148;
            j4 = 196;
            j5 = 164;
            aVar = null;
            iF = 0;
            str = null;
            str2 = null;
            str3 = null;
            aVar2 = null;
            str4 = null;
            str5 = null;
        }
        if ((j2 & 134) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v((DLSLottieAnimationView) this.B, str5, 0, 0, null, null, null, null, null, null, null, null);
        }
        if ((j2 & j5) != 0) {
            com.bumptech.glide.d.y0((SwiggyTextView) this.z, str);
        }
        if ((j2 & 132) != 0) {
            com.facebook.appevents.c.o0((SwiggyTextView) this.A, aVar2);
            com.facebook.appevents.c.o0((SwiggyButton) this.D, aVar);
        }
        if ((j2 & 140) != 0) {
            com.bumptech.glide.d.y0((SwiggyTextView) this.A, str2);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0((SwiggyTextView) this.C, str4);
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.Y((ConstraintLayout) this.x, iF);
        }
        if ((j2 & 133) != 0) {
            com.bumptech.glide.d.y0((SwiggyButton) this.D, str3);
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
                                this.y |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 7:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 128;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 1:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 2:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 3:
                return false;
            case 4:
                return false;
            case 5:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 6:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 7:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 == i2) {
                    this.G = (in.swiggy.android.lottieloader.l) obj;
                    synchronized (this) {
                        this.y |= 256;
                        break;
                    }
                    c(225);
                    C();
                    return true;
                }
                if (148 == i2) {
                    this.E = (Boolean) obj;
                    synchronized (this) {
                        this.y |= 512;
                        break;
                    }
                    c(148);
                    C();
                    return true;
                }
                if (149 == i2) {
                    this.F = (Boolean) obj;
                    synchronized (this) {
                        this.y |= FileUtils.ONE_KB;
                        break;
                    }
                    c(149);
                    C();
                    return true;
                }
                if (179 != i2) {
                    return false;
                }
                this.D = (Boolean) obj;
                synchronized (this) {
                    this.y |= 2048;
                    break;
                }
                c(179);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.E = (in.swiggy.android.dash.tracking.cards.viewmodels.k) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 != i2) {
                    return false;
                }
                this.E = (in.swiggy.android.dash.tracking.cards.viewmodels.m) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 3:
                if (225 != i2) {
                    return false;
                }
                this.G = (in.swiggy.android.dodineoutwidgets.viewmodels.c) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.dogallery.viewmodels.menu.b) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.instamart_widgets.imagevariant.e) obj;
                synchronized (this) {
                    this.y |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) obj;
                synchronized (this) {
                    this.y |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.ratingpage.viewmodels.a aVar = (in.swiggy.android.ratingpage.viewmodels.a) obj;
                R(2, aVar);
                this.E = aVar;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.G = (in.swiggy.android.widget.rxcards.viewmodels.item.f) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    @Override // in.swiggy.android.instamart_widgets.generated.callback.a
    public Unit a() {
        in.swiggy.android.instamart_widgets.imagevariant.e eVar = (in.swiggy.android.instamart_widgets.imagevariant.e) this.C;
        if (eVar == null) {
            return null;
        }
        in.swiggy.android.tejas.commons.feature.g gVar = eVar.f54607a;
        if ((gVar.getInventoryStatus() != InventoryStatus.INVENTORY_STATUS_SOLD_OUT && gVar.getInventoryStatus() != InventoryStatus.INVENTORY_STATUS_IN_STOCK) || eVar.f54612g.b) {
            return null;
        }
        eVar.f54611f.invoke(eVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x033c  */
    /* JADX WARN: Code duplicated, block: B:374:0x0857  */
    /* JADX WARN: Code duplicated, block: B:451:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:453:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:487:0x0ab4  */
    /* JADX WARN: Code duplicated, block: B:496:0x0acf  */
    /* JADX WARN: Code duplicated, block: B:510:0x0af5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:511:0x0af7  */
    /* JADX WARN: Code duplicated, block: B:513:0x0afb  */
    /* JADX WARN: Code duplicated, block: B:516:0x0b02  */
    /* JADX WARN: Code duplicated, block: B:517:0x0b05  */
    /* JADX WARN: Code duplicated, block: B:520:0x0b0e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:521:0x0b10  */
    /* JADX WARN: Code duplicated, block: B:523:0x0b15  */
    /* JADX WARN: Code duplicated, block: B:526:0x0b1d  */
    /* JADX WARN: Code duplicated, block: B:527:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:531:0x0b2b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:532:0x0b2d  */
    /* JADX WARN: Code duplicated, block: B:533:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:536:0x0b37  */
    /* JADX WARN: Code duplicated, block: B:537:0x0b40  */
    /* JADX WARN: Code duplicated, block: B:539:0x0b49  */
    /* JADX WARN: Code duplicated, block: B:602:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:84:0x020c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0227  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        String str;
        String str2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iF;
        int i2;
        int iF2;
        ObservableField observableField;
        Integer num;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableField observableField2;
        ObservableField observableField3;
        long j6;
        int i3;
        boolean z5;
        in.swiggy.android.dash.databinding.h1 h1Var;
        String title;
        String str3;
        boolean z6;
        boolean z7;
        String str4;
        String title2;
        MediaImageCard mediaImageCard;
        in.swiggy.android.dash.databinding.h1 h1Var2;
        boolean z8;
        String subtitle;
        CTA cta;
        long j7;
        long j8;
        long j9;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel;
        String str5;
        String title3;
        boolean z9;
        boolean z10;
        in.swiggy.android.dash.databinding.h1 h1Var3;
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants;
        int i4;
        String title4;
        boolean z11;
        in.swiggy.android.dash.databinding.h1 h1Var4;
        boolean z12;
        MediaVideoCard mediaVideoCard;
        in.swiggy.android.dash.databinding.h1 h1Var5;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2;
        int i5;
        CTA cta2;
        String subtitle2;
        long j10;
        long j11;
        float f2;
        float f3;
        String str6;
        String str7;
        in.swiggy.dls.common_component_kit.view.hump.a aVar;
        String str8;
        TextColor textColor;
        int i6;
        int i7;
        int i8;
        String str9;
        TextColor textColor2;
        TextStyleV2 textStyleV2;
        TextStyleV2 textStyleV3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        Float f4;
        float f5;
        float f6;
        in.swiggy.dls.common_component_kit.view.hump.a aVar2;
        String str10;
        TextColor textColor3;
        int i17;
        String str11;
        boolean z13;
        int i18;
        TextColor textColor4;
        TextStyleV2 textStyleV4;
        boolean z14;
        String str12;
        String str13;
        long j12;
        float f7;
        float f8;
        float f9;
        float f10;
        int i19;
        int i20;
        boolean z15;
        int i21;
        in.swiggy.android.dogallery.viewmodels.menu.a aVar3;
        String str14;
        String countDescription;
        Drawable drawable;
        com.google.android.material.shape.o oVar;
        String title5;
        in.swiggy.android.dogallery.viewmodels.menu.a aVar4;
        String str15;
        in.swiggy.dls.common_component_kit.model.l lVar;
        boolean z16;
        MediaCardData mediaCardData;
        long j13;
        long j14;
        long j15;
        float fD;
        float f11;
        String str16;
        String str17;
        TextColor textColor5;
        TextColor textColor6;
        boolean z17;
        String str18;
        int i22;
        boolean z18;
        int i23;
        String subtext;
        boolean z19;
        in.swiggy.android.dls.imageloading.h hVar;
        int iN;
        boolean z20;
        boolean z21;
        String text;
        TextColor textColor7;
        String str19;
        int iF3;
        int i24;
        ObservableBoolean observableBoolean3;
        in.swiggy.android.tejas.commons.feature.g gVar;
        in.swiggy.android.dls.imageloading.e eVar;
        long j16;
        long j17;
        String str20;
        String str21;
        String str22;
        in.swiggy.android.dls.button.c cVar;
        in.swiggy.android.nux.databinding.i iVar;
        Drawable drawable2;
        in.swiggy.android.nux.databinding.i iVar2;
        in.swiggy.android.nux.databinding.i iVar3;
        ObservableField observableField4;
        long j18;
        int i25;
        int i26;
        int i27;
        boolean z22;
        boolean z23;
        long j19;
        float f12;
        String str23;
        Function0 function0;
        in.swiggy.android.dls.onelabel.e eVar2;
        Drawable drawable3;
        in.swiggy.dls.componentkit.overlay.f fVar;
        in.swiggy.android.dls.span.e eVarH1;
        String strR0;
        int i28;
        int i29;
        int i30;
        boolean z24;
        Function0 function0A1;
        in.swiggy.android.dls.onelabel.e eVarF1;
        in.swiggy.dls.componentkit.overlay.f fVar2;
        String strX0;
        long j20;
        int i31 = this.w;
        int i32 = 5;
        long j21 = 112;
        float f13 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        int iF4 = 0;
        boolean z25 = false;
        boolean z26 = false;
        iF4 = 0;
        long j22 = 0;
        switch (i31) {
            case 0:
                synchronized (this) {
                    j2 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.lottieloader.l lVar2 = (in.swiggy.android.lottieloader.l) this.G;
                Boolean bool = (Boolean) this.E;
                Boolean bool2 = (Boolean) this.F;
                Boolean bool3 = (Boolean) this.D;
                if ((6143 & j2) != 0) {
                    if ((j2 & 4385) != 0) {
                        if (lVar2 != null) {
                            observableField2 = lVar2.f55617g;
                            j4 = 4480;
                            observableField3 = lVar2.f55619i;
                        } else {
                            j4 = 4480;
                            observableField2 = null;
                            observableField3 = null;
                        }
                        R(0, observableField2);
                        R(5, observableField3);
                        str = observableField2 != null ? (String) observableField2.e() : null;
                        iF2 = androidx.databinding.z.F(observableField3 != null ? (Integer) observableField3.e() : null);
                    } else {
                        j4 = 4480;
                        iF2 = 0;
                        str = null;
                    }
                    if ((j2 & 4354) == 0) {
                        z2 = false;
                    } else {
                        ObservableBoolean observableBoolean4 = lVar2 != null ? lVar2.n : null;
                        R(1, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z2 = observableBoolean4.b;
                        } else {
                            z2 = false;
                        }
                    }
                    if ((j2 & 4356) == 0) {
                        str2 = null;
                    } else {
                        ObservableField observableField5 = lVar2 != null ? lVar2.q : null;
                        R(2, observableField5);
                        if (observableField5 != null) {
                            str2 = (String) observableField5.e();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j2 & 4360) != 0) {
                        ObservableBoolean observableBoolean5 = lVar2 != null ? lVar2.f55621k : null;
                        j5 = 4416;
                        R(3, observableBoolean5);
                        z = observableBoolean5 != null ? observableBoolean5.b : false;
                        if ((j2 & 4368) == 0) {
                            z3 = false;
                        } else {
                            if (lVar2 != null) {
                                observableBoolean2 = lVar2.f55620j;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(4, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z3 = observableBoolean2.b;
                            } else {
                                z3 = false;
                            }
                        }
                        if ((j2 & j5) != 0) {
                            if (lVar2 != null) {
                                observableBoolean = lVar2.f55622l;
                            } else {
                                observableBoolean = null;
                            }
                            j3 = 4368;
                            R(6, observableBoolean);
                            z4 = observableBoolean != null ? observableBoolean.b : false;
                            if ((j2 & j4) != 0) {
                                if (lVar2 != null) {
                                    observableField = lVar2.f55618h;
                                } else {
                                    observableField = null;
                                }
                                R(7, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                iF = androidx.databinding.z.F(num);
                                i2 = iF2;
                            } else {
                                i2 = iF2;
                                iF = 0;
                            }
                        } else {
                            j3 = 4368;
                        }
                        if ((j2 & j4) != 0) {
                            if (lVar2 != null) {
                                observableField = lVar2.f55618h;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                            i2 = iF2;
                        } else {
                            i2 = iF2;
                            iF = 0;
                        }
                    } else {
                        j5 = 4416;
                    }
                    if ((j2 & 4368) == 0) {
                        z3 = false;
                    } else {
                        if (lVar2 != null) {
                            observableBoolean2 = lVar2.f55620j;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(4, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z3 = observableBoolean2.b;
                        } else {
                            z3 = false;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (lVar2 != null) {
                            observableBoolean = lVar2.f55622l;
                        } else {
                            observableBoolean = null;
                        }
                        j3 = 4368;
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (lVar2 != null) {
                                observableField = lVar2.f55618h;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                            i2 = iF2;
                        } else {
                            i2 = iF2;
                            iF = 0;
                        }
                    } else {
                        j3 = 4368;
                    }
                    if ((j2 & j4) != 0) {
                        if (lVar2 != null) {
                            observableField = lVar2.f55618h;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                        i2 = iF2;
                    } else {
                        i2 = iF2;
                        iF = 0;
                    }
                } else {
                    j3 = 4368;
                    j4 = 4480;
                    j5 = 4416;
                    str = null;
                    str2 = null;
                    z = false;
                    z2 = false;
                    z3 = false;
                    z4 = false;
                    iF = 0;
                    i2 = 0;
                }
                long j23 = 5888 & j2;
                long j24 = 6144 & j2;
                if ((j2 & j5) != 0) {
                    com.facebook.appevents.c.z0((ShimmerFrameLayout) this.z, z4);
                }
                if ((j2 & 4096) != 0) {
                    ((ShimmerFrameLayout) this.z).setContentLoading(true);
                }
                if ((j2 & 4354) != 0) {
                    ((ShimmerFrameLayout) this.z).setClearAnimationListeners(z2);
                }
                if (j24 != 0) {
                    kotlin.jvm.internal.m.e((LinearLayout) this.A, bool3);
                }
                if ((j2 & 4360) != 0) {
                    com.facebook.appevents.c.z0((DLSLottieAnimationView) this.B, z);
                }
                if ((j2 & j4) != 0) {
                    DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) this.B;
                    int i33 = in.swiggy.android.n.f60174a;
                    dLSLottieAnimationView.getClass();
                    if (iF > 0) {
                        dLSLottieAnimationView.setAnimation(iF);
                    }
                }
                if ((4384 & j2) != 0) {
                    DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) this.B;
                    in.swiggy.android.commonsui.bindingadapters.u.v(dLSLottieAnimationView2, null, i2, 0, com.bumptech.glide.e.q(dLSLottieAnimationView2.getContext(), in.swiggy.android.commonsui.ui.h.image_placeholder), "LottieLoaderViewModel", null, null, null, null, null, null);
                }
                if ((j2 & 4356) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str2);
                }
                if ((j2 & j3) != 0) {
                    com.facebook.appevents.c.z0((DLSLottieAnimationView) this.C, z3);
                }
                if ((j2 & 4385) != 0) {
                    DLSLottieAnimationView dLSLottieAnimationView3 = (DLSLottieAnimationView) this.C;
                    in.swiggy.android.commonsui.bindingadapters.u.v(dLSLottieAnimationView3, str, i2, 0, com.bumptech.glide.e.q(dLSLottieAnimationView3.getContext(), in.swiggy.android.commonsui.ui.h.image_placeholder), "LottieLoaderViewModel", null, null, null, null, null, null);
                }
                if (j23 != 0) {
                    in.swiggy.android.widgetlist.menufooter.di.a.k((DLSLottieAnimationView) this.C, lVar2, bool, bool2);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j6 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.dash.tracking.cards.viewmodels.k kVar = (in.swiggy.android.dash.tracking.cards.viewmodels.k) this.E;
                long j25 = 7 & j6;
                if (j25 != 0) {
                    ObservableBoolean observableBoolean6 = kVar != null ? kVar.f41219g : null;
                    R(0, observableBoolean6);
                    z6 = observableBoolean6 != null ? observableBoolean6.b : false;
                    if ((j6 & 6) != 0) {
                        if (kVar != null) {
                            mediaImageCard = kVar.f41256j;
                            str3 = kVar.f41221i;
                            boolean z27 = kVar.f41217e;
                            h1Var2 = (in.swiggy.android.dash.databinding.h1) this.G;
                            if (h1Var2 == null) {
                                h1Var2 = new in.swiggy.android.dash.databinding.h1(4);
                                this.G = h1Var2;
                            }
                            h1Var2.b = kVar;
                            z7 = kVar.f41218f;
                            i3 = kVar.f41220h;
                            z8 = z27;
                        } else {
                            i3 = 0;
                            mediaImageCard = null;
                            str3 = null;
                            h1Var2 = null;
                            z7 = false;
                            z8 = false;
                        }
                        if (mediaImageCard != null) {
                            cta = mediaImageCard.getCta();
                            title2 = mediaImageCard.getTitle();
                            subtitle = mediaImageCard.getSubtitle();
                        } else {
                            subtitle = null;
                            cta = null;
                            title2 = null;
                        }
                        if (cta != null) {
                            title = cta.getTitle();
                            h1Var = h1Var2;
                        } else {
                            h1Var = h1Var2;
                            title = null;
                        }
                        str4 = subtitle;
                        z5 = z8;
                    } else {
                        i3 = 0;
                        z5 = false;
                        h1Var = null;
                        title = null;
                        str3 = null;
                    }
                    if ((j6 & 6) != 0) {
                        com.google.android.gms.common.wrappers.b.e(this.z, z5);
                        com.facebook.appevents.c.o0((DlsTextView) this.x, h1Var);
                        com.bumptech.glide.d.y0((DlsTextView) this.x, title);
                        com.google.android.play.core.splitinstall.l.K((AspectRatioImageViewNew) this.A, str3, BucketKey$BucketKeyValue.MODERATE_LOW);
                        kotlin.jvm.internal.m.k0(i3, (ConstraintLayout) this.F);
                        com.google.android.gms.common.wrappers.b.e(this.B, z7);
                        com.bumptech.glide.d.y0((DlsTextView) this.C, str4);
                        com.bumptech.glide.d.y0((DlsTextView) this.D, title2);
                    }
                    if (j25 != 0) {
                        com.google.android.gms.common.wrappers.b.e((DlsTextView) this.x, z6);
                        return;
                    }
                    return;
                }
                i3 = 0;
                z5 = false;
                h1Var = null;
                title = null;
                str3 = null;
                z6 = false;
                z7 = false;
                str4 = null;
                title2 = null;
                if ((j6 & 6) != 0) {
                    com.google.android.gms.common.wrappers.b.e(this.z, z5);
                    com.facebook.appevents.c.o0((DlsTextView) this.x, h1Var);
                    com.bumptech.glide.d.y0((DlsTextView) this.x, title);
                    com.google.android.play.core.splitinstall.l.K((AspectRatioImageViewNew) this.A, str3, BucketKey$BucketKeyValue.MODERATE_LOW);
                    kotlin.jvm.internal.m.k0(i3, (ConstraintLayout) this.F);
                    com.google.android.gms.common.wrappers.b.e(this.B, z7);
                    com.bumptech.glide.d.y0((DlsTextView) this.C, str4);
                    com.bumptech.glide.d.y0((DlsTextView) this.D, title2);
                }
                if (j25 != 0) {
                    com.google.android.gms.common.wrappers.b.e((DlsTextView) this.x, z6);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j7 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.dash.tracking.cards.viewmodels.m mVar = (in.swiggy.android.dash.tracking.cards.viewmodels.m) this.E;
                if ((15 & j7) != 0) {
                    if ((j7 & 13) == 0) {
                        z9 = false;
                    } else {
                        ObservableBoolean observableBoolean7 = mVar != null ? mVar.f41219g : null;
                        R(0, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z9 = observableBoolean7.b;
                        } else {
                            z9 = false;
                        }
                    }
                    if ((j7 & 12) != 0) {
                        if (mVar != null) {
                            MediaVideoCard mediaVideoCard2 = mVar.f41259j;
                            boolean z28 = mVar.f41217e;
                            in.swiggy.android.dash.databinding.h1 h1Var6 = (in.swiggy.android.dash.databinding.h1) this.G;
                            if (h1Var6 == null) {
                                h1Var6 = new in.swiggy.android.dash.databinding.h1(i32);
                                this.G = h1Var6;
                            }
                            in.swiggy.android.dash.databinding.h1 h1Var7 = h1Var6;
                            h1Var7.b = mVar;
                            z11 = mVar.f41218f;
                            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel3 = mVar.f41260k;
                            j9 = 14;
                            i5 = mVar.f41220h;
                            z12 = z28;
                            exoPlayerCustomVideoModel2 = exoPlayerCustomVideoModel3;
                            h1Var5 = h1Var7;
                            mediaVideoCard = mediaVideoCard2;
                        } else {
                            j9 = 14;
                            mediaVideoCard = null;
                            h1Var5 = null;
                            exoPlayerCustomVideoModel2 = null;
                            i5 = 0;
                            z11 = false;
                            z12 = false;
                        }
                        if (mediaVideoCard != null) {
                            CTA cta3 = mediaVideoCard.getCta();
                            title4 = mediaVideoCard.getTitle();
                            subtitle2 = mediaVideoCard.getSubtitle();
                            cta2 = cta3;
                        } else {
                            cta2 = null;
                            subtitle2 = null;
                            title4 = null;
                        }
                        if (cta2 != null) {
                            in.swiggy.android.dash.databinding.h1 h1Var8 = h1Var5;
                            title3 = cta2.getTitle();
                            str5 = subtitle2;
                            i4 = i5;
                            exoPlayerCustomVideoModel = exoPlayerCustomVideoModel2;
                            h1Var4 = h1Var8;
                        } else {
                            str5 = subtitle2;
                            i4 = i5;
                            exoPlayerCustomVideoModel = exoPlayerCustomVideoModel2;
                            h1Var4 = h1Var5;
                            title3 = null;
                        }
                    } else {
                        j9 = 14;
                        str5 = null;
                        title3 = null;
                        h1Var4 = null;
                        exoPlayerCustomVideoModel = null;
                        i4 = 0;
                        title4 = null;
                        z11 = false;
                        z12 = false;
                    }
                    if ((j7 & j9) != 0) {
                        ObservableField observableField6 = mVar != null ? mVar.f41261l : null;
                        j8 = 12;
                        R(1, observableField6);
                        lifeCycleVideoViewConstants = observableField6 != null ? (LifeCycleVideoViewConstants) observableField6.e() : null;
                        h1Var3 = h1Var4;
                        z10 = z12;
                    } else {
                        j8 = 12;
                    }
                    h1Var3 = h1Var4;
                    z10 = z12;
                } else {
                    j8 = 12;
                    j9 = 14;
                    exoPlayerCustomVideoModel = null;
                    str5 = null;
                    title3 = null;
                    z9 = false;
                    z10 = false;
                    h1Var3 = null;
                    lifeCycleVideoViewConstants = null;
                    i4 = 0;
                    title4 = null;
                    z11 = false;
                }
                if ((j7 & j8) != 0) {
                    com.google.android.gms.common.wrappers.b.e(this.z, z10);
                    com.facebook.appevents.c.o0((DlsTextView) this.x, h1Var3);
                    com.bumptech.glide.d.y0((DlsTextView) this.x, title3);
                    ((ExoPlayerCustomVideoView) this.A).bindViewModel(exoPlayerCustomVideoModel);
                    kotlin.jvm.internal.m.k0(i4, (ConstraintLayout) this.F);
                    com.google.android.gms.common.wrappers.b.e(this.B, z11);
                    com.bumptech.glide.d.y0((DlsTextView) this.C, str5);
                    com.bumptech.glide.d.y0((DlsTextView) this.D, title4);
                }
                if ((j7 & 13) != 0) {
                    com.google.android.gms.common.wrappers.b.e((DlsTextView) this.x, z9);
                }
                if ((j7 & j9) != 0) {
                    ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) this.A;
                    exoPlayerCustomVideoView.getClass();
                    lifeCycleVideoViewConstants.getClass();
                    if (exoPlayerCustomVideoView.getVisibility() == 0) {
                        exoPlayerCustomVideoView.onVideoViewStateChanged(lifeCycleVideoViewConstants);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j10 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.dodineoutwidgets.viewmodels.c cVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.c) this.G;
                long j26 = j10 & 3;
                if (j26 != 0) {
                    if (cVar2 != null) {
                        str10 = cVar2.t;
                        int i34 = cVar2.f46715l;
                        int i35 = cVar2.n;
                        str11 = cVar2.s;
                        z13 = cVar2.f46714k;
                        int i36 = cVar2.f46716m;
                        textColor4 = cVar2.u;
                        f6 = cVar2.f46713j;
                        textStyleV4 = cVar2.v;
                        z14 = cVar2.x;
                        textStyleV3 = cVar2.z;
                        String str24 = cVar2.A;
                        aVar2 = cVar2.q;
                        str12 = str24;
                        int i37 = cVar2.f46711h;
                        float f14 = cVar2.o;
                        str13 = cVar2.w;
                        i11 = cVar2.p;
                        i12 = cVar2.r;
                        i13 = cVar2.f46712i;
                        i14 = cVar2.f46709f;
                        i15 = cVar2.f46710g;
                        textColor3 = cVar2.y;
                        f5 = f14;
                        i10 = i37;
                        i9 = i36;
                        i18 = i35;
                        i17 = i34;
                    } else {
                        f5 = 0.0f;
                        f6 = 0.0f;
                        aVar2 = null;
                        str10 = null;
                        textColor3 = null;
                        i17 = 0;
                        str11 = null;
                        z13 = false;
                        i18 = 0;
                        textColor4 = null;
                        textStyleV4 = null;
                        z14 = false;
                        textStyleV3 = null;
                        str12 = null;
                        i9 = 0;
                        i10 = 0;
                        str13 = null;
                        i11 = 0;
                        i12 = 0;
                        i13 = 0;
                        i14 = 0;
                        i15 = 0;
                    }
                    if (j26 != 0) {
                        j10 |= z13 ? 32L : 16L;
                    }
                    if ((j10 & 3) != 0) {
                        j11 = z14 ? j10 | 8 : j10 | 4;
                    } else {
                        j11 = j10;
                    }
                    i7 = z13 ? 0 : 8;
                    int i38 = z14 ? 0 : 8;
                    i16 = i18;
                    textStyleV2 = textStyleV4;
                    i8 = i38;
                    f3 = f6;
                    f2 = f5;
                    textColor2 = textColor4;
                    str6 = str12;
                    str9 = str11;
                    i6 = i17;
                    textColor = textColor3;
                    str8 = str10;
                    aVar = aVar2;
                    str7 = str13;
                } else {
                    j11 = j10;
                    f2 = 0.0f;
                    f3 = 0.0f;
                    str6 = null;
                    str7 = null;
                    aVar = null;
                    str8 = null;
                    textColor = null;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                    str9 = null;
                    textColor2 = null;
                    textStyleV2 = null;
                    textStyleV3 = null;
                    i9 = 0;
                    i10 = 0;
                    i11 = 0;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    i15 = 0;
                    i16 = 0;
                }
                if ((j11 & 3) != 0) {
                    float f15 = f2;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) this.z;
                    appCompatImageView.getClass();
                    if (str6 == null || StringsKt.T(str6)) {
                        appCompatImageView.setImageDrawable(null);
                    } else {
                        androidx.compose.foundation.text.contextmenu.internal.z.D(appCompatImageView, str6);
                    }
                    kotlin.jvm.internal.m.d((MaterialCardView) this.A, i7);
                    MaterialCardView materialCardView = (MaterialCardView) this.A;
                    Float fValueOf = Float.valueOf(f15);
                    materialCardView.getClass();
                    if (f15 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fValueOf = null;
                    }
                    if (fValueOf != null) {
                        materialCardView.setRadius(fValueOf.floatValue() * materialCardView.getResources().getDisplayMetrics().density);
                    }
                    in.swiggy.android.dodineoutwidgets.bindingadapters.c.c((MaterialCardView) this.A, Integer.valueOf(i16));
                    in.swiggy.android.dodineoutwidgets.bindingadapters.c.b((MaterialCardView) this.A, Integer.valueOf(i6), Integer.valueOf(i9));
                    MaterialCardView materialCardView2 = (MaterialCardView) this.B;
                    Float fValueOf2 = Float.valueOf(f3);
                    materialCardView2.getClass();
                    if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fValueOf2 = null;
                    }
                    if (fValueOf2 != null) {
                        materialCardView2.setShapeAppearanceModel(in.swiggy.android.dodineoutwidgets.bindingadapters.c.j(fValueOf2.floatValue() * materialCardView2.getResources().getDisplayMetrics().density));
                    }
                    in.swiggy.android.dodineoutwidgets.bindingadapters.c.b((MaterialCardView) this.B, Integer.valueOf(i10), Integer.valueOf(i13));
                    ConstraintLayout constraintLayout = (ConstraintLayout) this.C;
                    constraintLayout.getClass();
                    constraintLayout.setOnClickListener(new com.google.android.exoplayer2.ui.b0(cVar2, 26));
                    in.swiggy.android.dodineoutwidgets.bindingadapters.c.b((ConstraintLayout) this.C, Integer.valueOf(i15), Integer.valueOf(i14));
                    DineoutHumpShapeView dineoutHumpShapeView = (DineoutHumpShapeView) this.D;
                    dineoutHumpShapeView.getClass();
                    if (aVar != null) {
                        dineoutHumpShapeView.setDataModel(aVar);
                    }
                    in.swiggy.android.dodineoutwidgets.bindingadapters.c.c((DineoutHumpShapeView) this.D, Integer.valueOf(i12));
                    ShapeableImageView shapeableImageView = (ShapeableImageView) this.E;
                    shapeableImageView.getClass();
                    if (str9 == null || StringsKt.T(str9)) {
                        f4 = null;
                        shapeableImageView.setImageDrawable(null);
                    } else {
                        androidx.compose.foundation.text.contextmenu.internal.z.D(shapeableImageView, str9);
                        f4 = null;
                    }
                    ShapeableImageView shapeableImageView2 = (ShapeableImageView) this.E;
                    Float fValueOf3 = Float.valueOf(f3);
                    shapeableImageView2.getClass();
                    Float f16 = f3 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fValueOf3 : f4;
                    if (f16 != null) {
                        shapeableImageView2.setShapeAppearanceModel(in.swiggy.android.dodineoutwidgets.bindingadapters.c.j(f16.floatValue() * shapeableImageView2.getResources().getDisplayMetrics().density));
                    }
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str7);
                    kotlin.jvm.internal.m.d((DlsTextView) this.x, i8);
                    in.swiggy.android.commonsui.bindingadapters.u.p((DlsTextView) this.x, textStyleV3);
                    com.facebook.appevents.c.e0((DlsTextView) this.x, textColor);
                    com.bumptech.glide.d.y0((DlsTextView) this.F, str8);
                    in.swiggy.android.commonsui.bindingadapters.u.p((DlsTextView) this.F, textStyleV2);
                    in.swiggy.android.dodineoutwidgets.bindingadapters.c.c((DlsTextView) this.F, Integer.valueOf(i11));
                    com.facebook.appevents.c.e0((DlsTextView) this.F, textColor2);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j12 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.dogallery.viewmodels.menu.b bVar = (in.swiggy.android.dogallery.viewmodels.menu.b) this.C;
                long j27 = j12 & 3;
                if (j27 != 0) {
                    if (bVar != null) {
                        aVar4 = bVar.f47175j;
                        str15 = (String) bVar.f47174i.getF87262a();
                        int i39 = bVar.f47176k;
                        i20 = bVar.f47177l;
                        lVar = bVar.o;
                        boolean z29 = bVar.p;
                        mediaCardData = bVar.f47167a;
                        oVar = bVar.n;
                        drawable = (Drawable) bVar.f47173h.getF87262a();
                        i19 = bVar.f47178m;
                        i21 = i39;
                        z16 = z29;
                    } else {
                        i19 = 0;
                        aVar4 = null;
                        str15 = null;
                        i20 = 0;
                        lVar = null;
                        z16 = false;
                        mediaCardData = null;
                        oVar = null;
                        drawable = null;
                        i21 = 0;
                    }
                    if (lVar != null) {
                        float f17 = lVar.f79673d;
                        float f18 = lVar.f79671a;
                        f9 = lVar.b;
                        f10 = lVar.f79672c;
                        f7 = f17;
                        f13 = f18;
                    } else {
                        f7 = 0.0f;
                        f10 = 0.0f;
                        f9 = 0.0f;
                    }
                    z15 = !z16;
                    if (mediaCardData != null) {
                        countDescription = mediaCardData.getCountDescription();
                        str14 = str15;
                        title5 = mediaCardData.getTitle();
                    } else {
                        str14 = str15;
                        countDescription = null;
                        title5 = null;
                    }
                    aVar3 = aVar4;
                    f8 = f13;
                } else {
                    f7 = 0.0f;
                    f8 = 0.0f;
                    f9 = 0.0f;
                    f10 = 0.0f;
                    i19 = 0;
                    i20 = 0;
                    z15 = false;
                    i21 = 0;
                    aVar3 = null;
                    str14 = null;
                    countDescription = null;
                    drawable = null;
                    oVar = null;
                    title5 = null;
                }
                if (j27 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.x, countDescription);
                    com.facebook.appevents.c.o0((ConstraintLayout) this.D, aVar3);
                    kotlin.jvm.internal.m.j0((ConstraintLayout) this.D, f9);
                    kotlin.jvm.internal.m.e0((ConstraintLayout) this.D, f7);
                    com.google.android.play.core.splitinstall.l.J((AppCompatImageView) this.E, str14, drawable, BucketKey$BucketKeyValue.AGGRESSIVE);
                    com.facebook.appevents.c.z0((View) this.F, z15);
                    com.facebook.appevents.c.z0((View) this.G, z15);
                    kotlin.jvm.internal.m.k0(i20, (MaterialCardView) this.z);
                    kotlin.jvm.internal.m.c0(i19, (MaterialCardView) this.z);
                    kotlin.jvm.internal.m.i0((MaterialCardView) this.z, f8);
                    kotlin.jvm.internal.m.f0((MaterialCardView) this.z, f10);
                    ((MaterialCardView) this.z).setShapeAppearanceModel(oVar);
                    kotlin.jvm.internal.m.X(this.A, i21);
                    com.facebook.appevents.c.z0(this.A, z15);
                    com.bumptech.glide.d.y0((DlsTextView) this.B, title5);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j13 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.instamart_widgets.imagevariant.e eVar3 = (in.swiggy.android.instamart_widgets.imagevariant.e) this.C;
                if ((j13 & 127) != 0) {
                    long j28 = j13 & 96;
                    if (j28 != 0) {
                        if (eVar3 != null) {
                            z18 = eVar3.f54618m;
                            i23 = eVar3.o;
                            j14 = FileUtils.ONE_KB;
                            gVar = eVar3.f54607a;
                            f11 = eVar3.f54616k;
                            eVar = eVar3.f54615j;
                        } else {
                            j14 = FileUtils.ONE_KB;
                            z18 = false;
                            i23 = 0;
                            f11 = 0.0f;
                            gVar = null;
                            eVar = null;
                        }
                        if (j28 != 0) {
                            j13 = z18 ? j13 | j14 : j13 | 512;
                        }
                        if (gVar != null) {
                            text = gVar.getText();
                            subtext = gVar.getSubtext();
                        } else {
                            text = null;
                            subtext = null;
                        }
                        if (eVar != null) {
                            str16 = eVar.f45173a;
                            hVar = eVar.b;
                        } else {
                            str16 = null;
                            hVar = null;
                        }
                        z21 = !(subtext != null ? subtext.isEmpty() : false);
                    } else {
                        j21 = 112;
                        j14 = FileUtils.ONE_KB;
                        z18 = false;
                        i23 = 0;
                        z21 = false;
                        f11 = 0.0f;
                        text = null;
                        str16 = null;
                        subtext = null;
                        hVar = null;
                    }
                    if ((j13 & 97) == 0) {
                        textColor7 = null;
                    } else {
                        ObservableField observableField7 = eVar3 != null ? eVar3.f54614i : null;
                        R(0, observableField7);
                        if (observableField7 != null) {
                            textColor7 = (TextColor) observableField7.e();
                        } else {
                            textColor7 = null;
                        }
                    }
                    if ((j13 & 98) != 0) {
                        ObservableField observableField8 = eVar3 != null ? eVar3.f54613h : null;
                        R(1, observableField8);
                        str19 = observableField8 != null ? (String) observableField8.e() : null;
                        z19 = !(str19 != null ? str19.isEmpty() : false);
                    } else {
                        str19 = null;
                        z19 = false;
                    }
                    if ((j13 & 100) != 0) {
                        ObservableField observableField9 = eVar3 != null ? eVar3.n : null;
                        R(2, observableField9);
                        iF3 = androidx.databinding.z.F(observableField9 != null ? (Integer) observableField9.e() : null);
                    } else {
                        iF3 = 0;
                    }
                    long j29 = j13 & 104;
                    if (j29 != 0) {
                        if (eVar3 != null) {
                            observableBoolean3 = eVar3.f54612g;
                            i24 = 3;
                        } else {
                            i24 = 3;
                            observableBoolean3 = null;
                        }
                        R(i24, observableBoolean3);
                        boolean z30 = observableBoolean3 != null ? observableBoolean3.b : false;
                        if (j29 != 0) {
                            j13 |= z30 ? 4352L : 2176L;
                        }
                        textColor6 = z30 ? TextColor.TEXT_COLOR_BUTTON_PRIMARY : TextColor.TEXT_COLOR_BUTTON_SECONDARY;
                        iN = androidx.databinding.z.n((DlsTextView) this.x, z30 ? in.swiggy.android.widget.commons.e.primary_blue : in.swiggy.android.instamart_widgets.b.color_f2f2f3);
                    } else {
                        text = text;
                        iN = 0;
                        textColor6 = null;
                    }
                    if ((j13 & j21) != 0) {
                        ObservableField observableField10 = eVar3 != null ? eVar3.f54617l : null;
                        R(4, observableField10);
                        fD = androidx.databinding.z.D(observableField10 != null ? (Float) observableField10.e() : null);
                    } else {
                        fD = 0.0f;
                    }
                    str18 = str19;
                    z17 = z21;
                    j15 = j13;
                    i22 = iF3;
                    textColor5 = textColor7;
                    str17 = text;
                } else {
                    j21 = 112;
                    j14 = FileUtils.ONE_KB;
                    j15 = j13;
                    fD = 0.0f;
                    f11 = 0.0f;
                    str16 = null;
                    str17 = null;
                    textColor5 = null;
                    textColor6 = null;
                    z17 = false;
                    str18 = null;
                    i22 = 0;
                    z18 = false;
                    i23 = 0;
                    subtext = null;
                    z19 = false;
                    hVar = null;
                    iN = 0;
                }
                boolean z31 = (j15 & j14) != 0 && i23 == 0;
                long j30 = j15 & 96;
                if (j30 != 0) {
                    z20 = z18 ? z31 : false;
                } else {
                    z20 = false;
                }
                if ((j15 & 98) != 0) {
                    com.facebook.appevents.c.z0((DlsTextView) this.x, z19);
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str18);
                }
                if ((j15 & 104) != 0) {
                    if (androidx.databinding.z.p >= 21) {
                        ((DlsTextView) this.x).setBackgroundTintList(ColorStateList.valueOf(iN));
                    }
                    in.swiggy.android.commonsui.bindingadapters.u.n((DlsTextView) this.x, textColor6);
                }
                if (j30 != 0) {
                    ((ImageCard) this.z).setAlpha(f11);
                    kotlin.jvm.internal.m.d((ImageCard) this.z, i23);
                    in.swiggy.android.commonsui.bindingadapters.u.f((ImageCard) this.z, str16, hVar, BucketKey$BucketKeyValue.MODERATE_HIGH);
                    com.facebook.appevents.c.z0((ImageView) this.E, z20);
                    com.bumptech.glide.d.y0((DlsTextView) this.F, str17);
                    com.facebook.appevents.c.z0((DlsTextView) this.B, z17);
                    com.bumptech.glide.d.y0((DlsTextView) this.B, subtext);
                }
                if ((j15 & 64) != 0) {
                    com.facebook.appevents.c.o0((FrameLayout) this.A, (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.G);
                }
                if ((j15 & 100) != 0) {
                    kotlin.jvm.internal.m.X((ConstraintLayout) this.D, i22);
                }
                if ((j15 & j21) != 0) {
                    ((DlsTextView) this.F).setAlpha(fD);
                    ((DlsTextView) this.B).setAlpha(fD);
                }
                if ((j15 & 97) != 0) {
                    com.facebook.appevents.c.e0((DlsTextView) this.F, textColor5);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j16 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar4 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) this.D;
                if ((j16 & 127) != 0) {
                    if ((j16 & 97) != 0) {
                        if (eVar4 != null) {
                            observableField4 = eVar4.G;
                            drawable2 = (Drawable) eVar4.J.getF87262a();
                        } else {
                            observableField4 = null;
                            drawable2 = null;
                        }
                        R(0, observableField4);
                        str20 = observableField4 != null ? (String) observableField4.e() : null;
                    } else {
                        str20 = null;
                        drawable2 = null;
                    }
                    if ((j16 & 98) == 0) {
                        cVar = null;
                    } else {
                        MutableLiveData mutableLiveData = eVar4 != null ? (MutableLiveData) eVar4.O.getF87262a() : null;
                        O(1, mutableLiveData);
                        if (mutableLiveData != null) {
                            cVar = (in.swiggy.android.dls.button.c) mutableLiveData.getValue();
                        } else {
                            cVar = null;
                        }
                    }
                    if ((j16 & 96) == 0 || eVar4 == null) {
                        j17 = 104;
                        iVar3 = null;
                        iVar2 = null;
                    } else {
                        iVar3 = (in.swiggy.android.nux.databinding.i) this.F;
                        if (iVar3 == null) {
                            iVar3 = new in.swiggy.android.nux.databinding.i(3);
                            this.F = iVar3;
                        }
                        iVar3.b = eVar4;
                        j17 = 104;
                        iVar2 = (in.swiggy.android.nux.databinding.i) this.G;
                        if (iVar2 == null) {
                            iVar2 = new in.swiggy.android.nux.databinding.i(2);
                            this.G = iVar2;
                        }
                        iVar2.b = eVar4;
                    }
                    if ((j16 & 100) == 0) {
                        str21 = null;
                    } else {
                        ObservableField observableField11 = eVar4 != null ? eVar4.H : null;
                        R(2, observableField11);
                        if (observableField11 != null) {
                            str21 = (String) observableField11.e();
                        } else {
                            str21 = null;
                        }
                    }
                    if ((j16 & j17) == 0) {
                        str22 = null;
                    } else {
                        ObservableField observableField12 = eVar4 != null ? eVar4.I : null;
                        R(3, observableField12);
                        if (observableField12 != null) {
                            str22 = (String) observableField12.e();
                        } else {
                            str22 = null;
                        }
                    }
                    if ((j16 & 112) != 0) {
                        ObservableField observableField13 = eVar4 != null ? eVar4.E : null;
                        R(4, observableField13);
                        iF4 = androidx.databinding.z.F(observableField13 != null ? (Integer) observableField13.e() : null);
                    }
                    iVar = iVar3;
                } else {
                    j17 = 104;
                    str20 = null;
                    str21 = null;
                    str22 = null;
                    cVar = null;
                    iVar = null;
                    drawable2 = null;
                    iVar2 = null;
                }
                if ((j16 & 96) != 0) {
                    com.facebook.appevents.c.o0((ImageButton) this.z, iVar);
                    com.facebook.appevents.c.o0((FullWidthButton) this.B, iVar2);
                }
                if ((j16 & 97) != 0) {
                    com.google.android.play.core.splitinstall.l.J((SwiggyImageView) this.A, str20, drawable2, BucketKey$BucketKeyValue.MODERATE_LOW);
                }
                if ((j16 & 112) != 0) {
                    kotlin.jvm.internal.m.d((ScrollView) this.E, iF4);
                }
                if ((j16 & 98) != 0) {
                    ((FullWidthButton) this.B).setDataModel(cVar);
                }
                if ((j16 & j17) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str22);
                }
                if ((j16 & 100) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.C, str21);
                    return;
                }
                return;
            case 7:
                Z();
                return;
            default:
                synchronized (this) {
                    j18 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.widget.rxcards.viewmodels.item.f fVar3 = (in.swiggy.android.widget.rxcards.viewmodels.item.f) this.G;
                long j31 = j18 & 3;
                if (j31 != 0) {
                    if (fVar3 != null) {
                        boolean z32 = fVar3.v;
                        in.swiggy.android.widget.commons.offers.b bVar2 = fVar3.G;
                        String str25 = bVar2.f69611h;
                        fVar2 = ((str25 == null || str25.length() == 0) && z32) ? new in.swiggy.dls.componentkit.overlay.f(new in.swiggy.dls.componentkit.overlay.k(in.swiggy.dls.componentkit.overlay.b.f81471a)) : new in.swiggy.dls.componentkit.overlay.f(new in.swiggy.dls.componentkit.overlay.o(new in.swiggy.dls.componentkit.overlay.i(Boolean.valueOf(z32)), bVar2.f69611h, bVar2.f69612i, null, null, 48));
                        function0A1 = fVar3.a1();
                        eVarF1 = fVar3.f1();
                        int i40 = fVar3.T;
                        boolean z33 = fVar3.A;
                        z22 = fVar3.D;
                        eVarH1 = fVar3.h1();
                        strR0 = fVar3.R0();
                        z23 = fVar3.c1;
                        strX0 = fVar3.X0();
                        z24 = fVar3.P;
                        drawable3 = (Drawable) fVar3.U.getF87262a();
                        i29 = fVar3.A0;
                        i30 = fVar3.C0;
                        i28 = i40;
                        z25 = z33;
                    } else {
                        i28 = 0;
                        i29 = 0;
                        i30 = 0;
                        z24 = false;
                        z22 = false;
                        z23 = false;
                        function0A1 = null;
                        eVarF1 = null;
                        fVar2 = null;
                        drawable3 = null;
                        eVarH1 = null;
                        strR0 = null;
                        strX0 = null;
                    }
                    if (j31 != 0) {
                        j20 = z25 ? j18 | 8 : j18 | 4;
                    } else {
                        j20 = j18;
                    }
                    float dimension = ((CardView) this.C).getResources().getDimension(z25 ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_0dp);
                    fVar = fVar2;
                    z26 = z24;
                    function0 = function0A1;
                    eVar2 = eVarF1;
                    i27 = i28;
                    i25 = i30;
                    f12 = dimension;
                    i26 = i29;
                    str23 = strX0;
                    j19 = j20;
                } else {
                    j22 = 0;
                    i25 = 0;
                    i26 = 0;
                    i27 = 0;
                    z22 = false;
                    z23 = false;
                    j19 = j18;
                    f12 = 0.0f;
                    str23 = null;
                    function0 = null;
                    eVar2 = null;
                    drawable3 = null;
                    fVar = null;
                    eVarH1 = null;
                    strR0 = null;
                }
                if ((j19 & 3) != j22) {
                    com.facebook.appevents.c.z0((AppCompatImageView) this.z, z26);
                    androidx.compose.foundation.text.contextmenu.internal.z.X((AppCompatImageView) this.z, i25);
                    com.facebook.appevents.c.o0((ConstraintLayout) this.A, function0);
                    com.facebook.appevents.c.k0((ConstraintLayout) this.A, i26);
                    com.google.android.play.core.splitinstall.l.J((ImageView) this.B, strR0, drawable3, BucketKey$BucketKeyValue.MODERATE_HIGH);
                    in.swiggy.android.widget.rxcards.viewmodels.rig.o.X((ImageView) this.B, i27);
                    kotlin.jvm.internal.m.j0((CardView) this.C, f12);
                    in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.x, eVarH1);
                    com.facebook.appevents.c.z0((OneBanner) this.D, z22);
                    ((OneBanner) this.D).setDataModel(eVar2);
                    com.facebook.appevents.c.z0((Overlay) this.E, z23);
                    ((Overlay) this.E).setDataModel(fVar);
                    com.bumptech.glide.d.y0((DlsTextView) this.F, str23);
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
                        return this.y != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.y = 4096L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.y = 64L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.y = 64L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.y = 128L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
        }
    }
}
