package in.swiggy.android.bottombar.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends z {
    public ShimmerFrameLayout A;
    public long B;
    public final /* synthetic */ int w;
    public final DLSLottieAnimationView x;
    public final AppCompatImageView y;
    public in.swiggy.android.bottombar.d z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view, int i2) {
        super(3, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                Object[] objArrX = z.x(gVar, view, 3, null, null);
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[1];
                FrameLayout frameLayout = (FrameLayout) objArrX[0];
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
                super(3, view, gVar);
                this.x = dLSLottieAnimationView;
                this.y = appCompatImageView;
                this.B = -1L;
                dLSLottieAnimationView.setTag(null);
                frameLayout.setTag(null);
                appCompatImageView.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX2 = z.x(gVar, view, 3, null, null);
                DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX2[1];
                FrameLayout frameLayout2 = (FrameLayout) objArrX2[0];
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX2[2];
                this.x = dLSLottieAnimationView2;
                this.y = appCompatImageView2;
                this.B = -1L;
                dLSLottieAnimationView2.setTag(null);
                frameLayout2.setTag(null);
                appCompatImageView2.setTag(null);
                K(view);
                t();
                break;
        }
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.B |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.B |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.B |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            default:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.B |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.B |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.B |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (165 == i2) {
                    this.A = (ShimmerFrameLayout) obj;
                    synchronized (this) {
                        this.B |= 8;
                        break;
                    }
                    c(165);
                    C();
                    return true;
                }
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.bottombar.d) obj;
                synchronized (this) {
                    this.B |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (165 == i2) {
                    this.A = (ShimmerFrameLayout) obj;
                    synchronized (this) {
                        this.B |= 8;
                        break;
                    }
                    c(165);
                    C();
                    return true;
                }
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.bottombar.d) obj;
                synchronized (this) {
                    this.B |= 16;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0198  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b6  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        int i3;
        in.swiggy.android.dls.imageloading.g gVar;
        List list;
        in.swiggy.android.dls.imageloading.h hVar;
        String str;
        String str2;
        String str3;
        int i4;
        String str4;
        String str5;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        int repeatCount;
        LottieRepeatMode repeatMode;
        long j3;
        int i5;
        in.swiggy.android.dls.imageloading.g gVar2;
        List list2;
        in.swiggy.android.dls.imageloading.h hVar2;
        String str6;
        String str7;
        String str8;
        int i6;
        String str9;
        String str10;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        int repeatCount2;
        LottieRepeatMode repeatMode2;
        int i7 = 0;
        long j4 = 59;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.B;
                    this.B = 0L;
                    break;
                }
                ShimmerFrameLayout shimmerFrameLayout = this.A;
                in.swiggy.android.bottombar.d dVar = this.z;
                if ((j2 & 63) != 0) {
                    long j5 = j2 & 59;
                    if (j5 != 0) {
                        if (dVar != null) {
                            observableField2 = dVar.f30790e;
                            observableField3 = dVar.o;
                            str5 = dVar.q;
                        } else {
                            observableField2 = null;
                            observableField3 = null;
                            str5 = null;
                        }
                        R(0, observableField2);
                        R(1, observableField3);
                        str4 = observableField2 != null ? (String) observableField2.e() : null;
                        LottieStyle lottieStyle = observableField3 != null ? (LottieStyle) observableField3.e() : null;
                        if (lottieStyle != null) {
                            repeatCount = lottieStyle.getRepeatCount();
                            repeatMode = lottieStyle.getRepeatMode();
                        } else {
                            repeatCount = 0;
                            repeatMode = null;
                        }
                        i7 = repeatMode == LottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE ? 1 : 0;
                        if (j5 != 0) {
                            j2 = i7 != 0 ? j2 | 128 : j2 | 64;
                        }
                        i4 = i7 != 0 ? 1 : 2;
                        i7 = repeatCount;
                    } else {
                        i4 = 0;
                        str4 = null;
                        str5 = null;
                    }
                    if ((j2 & 60) != 0) {
                        if (dVar != null) {
                            gVar = dVar.f30792g;
                            hVar = dVar.f30791f;
                            observableField = dVar.f30798m;
                        } else {
                            gVar = null;
                            hVar = null;
                            observableField = null;
                        }
                        R(2, observableField);
                        str = observableField != null ? (String) observableField.e() : null;
                        if ((j2 & 48) != 0 || dVar == null) {
                            i3 = i4;
                            str2 = str4;
                            str3 = str5;
                            i2 = i7;
                            list = null;
                        } else {
                            i3 = i4;
                            str2 = str4;
                            str3 = str5;
                            i2 = i7;
                            list = dVar.p;
                        }
                    } else {
                        gVar = null;
                        hVar = null;
                    }
                    if ((j2 & 48) != 0) {
                        i3 = i4;
                        str2 = str4;
                        str3 = str5;
                        i2 = i7;
                        list = null;
                    } else {
                        i3 = i4;
                        str2 = str4;
                        str3 = str5;
                        i2 = i7;
                        list = null;
                    }
                } else {
                    i2 = 0;
                    i3 = 0;
                    gVar = null;
                    list = null;
                    hVar = null;
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                if ((j2 & 48) != 0) {
                    in.swiggy.android.widget.clustercard.di.a.H(this.x, list);
                }
                if ((j2 & 59) != 0) {
                    com.facebook.appevents.c.H(this.x, shimmerFrameLayout, str2, str3, this.y, i2, i3);
                }
                if ((j2 & 60) != 0) {
                    com.facebook.appevents.c.G(this.y, str, hVar, gVar, shimmerFrameLayout);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j3 = this.B;
                    this.B = 0L;
                    break;
                }
                ShimmerFrameLayout shimmerFrameLayout2 = this.A;
                in.swiggy.android.bottombar.d dVar2 = this.z;
                if ((j3 & 63) != 0) {
                    long j6 = j3 & 59;
                    if (j6 != 0) {
                        if (dVar2 != null) {
                            observableField5 = dVar2.f30790e;
                            observableField6 = dVar2.o;
                            str10 = dVar2.q;
                        } else {
                            observableField5 = null;
                            observableField6 = null;
                            str10 = null;
                        }
                        R(0, observableField5);
                        R(1, observableField6);
                        str9 = observableField5 != null ? (String) observableField5.e() : null;
                        LottieStyle lottieStyle2 = observableField6 != null ? (LottieStyle) observableField6.e() : null;
                        if (lottieStyle2 != null) {
                            repeatCount2 = lottieStyle2.getRepeatCount();
                            repeatMode2 = lottieStyle2.getRepeatMode();
                        } else {
                            repeatCount2 = 0;
                            repeatMode2 = null;
                        }
                        i7 = repeatMode2 == LottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE ? 1 : 0;
                        if (j6 != 0) {
                            j3 = i7 != 0 ? j3 | 128 : j3 | 64;
                        }
                        i6 = i7 != 0 ? 1 : 2;
                        i7 = repeatCount2;
                    } else {
                        i6 = 0;
                        str9 = null;
                        str10 = null;
                    }
                    if ((j3 & 60) != 0) {
                        if (dVar2 != null) {
                            gVar2 = dVar2.f30792g;
                            hVar2 = dVar2.f30791f;
                            observableField4 = dVar2.f30798m;
                        } else {
                            gVar2 = null;
                            hVar2 = null;
                            observableField4 = null;
                        }
                        R(2, observableField4);
                        str6 = observableField4 != null ? (String) observableField4.e() : null;
                        if ((j3 & 48) != 0 || dVar2 == null) {
                            i5 = i6;
                            str7 = str9;
                            str8 = str10;
                            list2 = null;
                        } else {
                            i5 = i6;
                            str7 = str9;
                            str8 = str10;
                            list2 = dVar2.p;
                        }
                    } else {
                        gVar2 = null;
                        hVar2 = null;
                    }
                    if ((j3 & 48) != 0) {
                        i5 = i6;
                        str7 = str9;
                        str8 = str10;
                        list2 = null;
                    } else {
                        i5 = i6;
                        str7 = str9;
                        str8 = str10;
                        list2 = null;
                    }
                } else {
                    j4 = 59;
                    i5 = 0;
                    gVar2 = null;
                    list2 = null;
                    hVar2 = null;
                    str6 = null;
                    str7 = null;
                    str8 = null;
                }
                if ((j3 & 48) != 0) {
                    in.swiggy.android.widget.clustercard.di.a.H(this.x, list2);
                }
                if ((j3 & j4) != 0) {
                    com.facebook.appevents.c.H(this.x, shimmerFrameLayout2, str7, str8, this.y, i7, i5);
                }
                if ((j3 & 60) != 0) {
                    com.facebook.appevents.c.G(this.y, str6, hVar2, gVar2, shimmerFrameLayout2);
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
                        return this.B != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.B != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.B = 32L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.B = 32L;
                    break;
                }
                C();
                return;
        }
    }
}
