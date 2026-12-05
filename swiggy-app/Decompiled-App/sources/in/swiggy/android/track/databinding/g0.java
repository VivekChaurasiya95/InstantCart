package in.swiggy.android.track.databinding;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class g0 extends androidx.databinding.z implements in.swiggy.android.track.generated.callback.a {
    public final DlsTextView A;
    public in.swiggy.android.track.v4.viewmodels.widgetvm.a B;
    public final in.swiggy.android.splash_revamped.databinding.c C;
    public long D;
    public final ImageView w;
    public final DLSLottieAnimationView x;
    public final FrameLayout y;
    public final ConstraintLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        ImageView imageView = (ImageView) objArrX[3];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[4];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = imageView;
        this.x = dLSLottieAnimationView;
        this.y = frameLayout;
        this.z = constraintLayout;
        this.A = dlsTextView;
        this.D = -1L;
        imageView.setTag(null);
        dLSLottieAnimationView.setTag(null);
        frameLayout.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        this.C = new in.swiggy.android.splash_revamped.databinding.c(this, 9);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.track.v4.viewmodels.widgetvm.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.track.v4.viewmodels.widgetvm.a aVar) {
        this.B = aVar;
        synchronized (this) {
            this.D |= 32;
        }
        c(225);
        C();
    }

    @Override // in.swiggy.android.track.generated.callback.a
    public final Unit a() {
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottomstickywidget.a aVar;
        String screenName;
        String clickObjectName;
        String context;
        String link;
        in.swiggy.android.track.v4.viewmodels.widgetvm.a aVar2 = this.B;
        if (aVar2 != null && (aVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.bottomstickywidget.a) aVar2.f67639h.b) != null) {
            CTAInfo cTAInfoB = aVar.b();
            if (cTAInfoB != null && (link = cTAInfoB.getLink()) != null) {
                in.swiggy.android.track.v4.navigation.a.b(aVar2.f67637f, link, null, 6);
            }
            in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.f67636e;
            AnalyticsData analyticsDataC = aVar.c();
            if (analyticsDataC == null || (screenName = analyticsDataC.getScreenName()) == null) {
                screenName = aVar2.f67635d;
            }
            String str = screenName;
            AnalyticsData analyticsDataC2 = aVar.c();
            if (analyticsDataC2 == null || (clickObjectName = analyticsDataC2.getClickObjectName()) == null) {
                clickObjectName = "click-image-card-bottom-strip";
            }
            String str2 = clickObjectName;
            AnalyticsData analyticsDataC3 = aVar.c();
            String value = analyticsDataC3 != null ? analyticsDataC3.getValue() : null;
            AnalyticsData analyticsDataC4 = aVar.c();
            if (analyticsDataC4 == null || (context = analyticsDataC4.getContext()) == null) {
                context = "-";
            }
            String str3 = context;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            String str4 = aVar2.q;
            AnalyticsData analyticsDataC5 = aVar.c();
            aVar3.d(aVar3.s(str, str2, value, 9999, str3, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.h(aVar4, str4, analyticsDataC5 != null ? analyticsDataC5.getExtraData() : null)));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0162  */
    /* JADX WARN: Code duplicated, block: B:103:0x0165  */
    /* JADX WARN: Code duplicated, block: B:105:0x0169  */
    /* JADX WARN: Code duplicated, block: B:107:0x0177  */
    /* JADX WARN: Code duplicated, block: B:109:0x017b  */
    /* JADX WARN: Code duplicated, block: B:111:0x017f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0183  */
    /* JADX WARN: Code duplicated, block: B:115:0x0187  */
    /* JADX WARN: Code duplicated, block: B:117:0x018b  */
    /* JADX WARN: Code duplicated, block: B:119:0x018f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0193  */
    /* JADX WARN: Code duplicated, block: B:122:0x0196  */
    /* JADX WARN: Code duplicated, block: B:123:0x0199  */
    /* JADX WARN: Code duplicated, block: B:124:0x019c  */
    /* JADX WARN: Code duplicated, block: B:125:0x019f  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:142:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0052 A[PHI: r2
  0x0052: PHI (r2v4 long) = (r2v0 long), (r2v6 long) binds: [B:9:0x0026, B:25:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00df  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0116  */
    /* JADX WARN: Code duplicated, block: B:84:0x011d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0134  */
    /* JADX WARN: Code duplicated, block: B:96:0x0153  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        GradientStyle gradientStyle;
        String str;
        String str2;
        String str3;
        ConstraintLayout constraintLayout;
        List<String> colors;
        ArrayList arrayList;
        ArrayList arrayList2;
        int angle;
        GradientDrawable.Orientation orientation;
        Object failure;
        Integer num;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.a aVar = this.B;
        if ((127 & j2) != 0) {
            long j5 = j2 & 97;
            j4 = 112;
            if (j5 == 0) {
                i2 = 0;
            } else {
                ObservableField observableField2 = aVar != null ? aVar.f67639h : null;
                R(0, observableField2);
                boolean z = (observableField2 != null ? (in.swiggy.android.tejas.feature.home.model.pageconfig.bottomstickywidget.a) observableField2.e() : null) != null;
                if (j5 != 0) {
                    j2 |= z ? 256L : 128L;
                }
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
            }
            if ((j2 & 98) == 0) {
                gradientStyle = null;
            } else {
                ObservableField observableField3 = aVar != null ? aVar.f67642k : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    gradientStyle = (GradientStyle) observableField3.e();
                } else {
                    gradientStyle = null;
                }
            }
            if ((j2 & 100) == 0) {
                str = null;
            } else {
                ObservableField observableField4 = aVar != null ? aVar.f67640i : null;
                R(2, observableField4);
                if (observableField4 != null) {
                    str = (String) observableField4.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 104) != 0) {
                ObservableField observableField5 = aVar != null ? aVar.f67643l : null;
                j3 = 104;
                R(3, observableField5);
                str2 = observableField5 != null ? (String) observableField5.e() : null;
                if ((j2 & 112) == 0) {
                    if (aVar != null) {
                        observableField = aVar.f67641j;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    str3 = observableField != null ? (String) observableField.e() : null;
                }
                if ((64 & j2) != 0) {
                    com.facebook.appevents.c.o0(this.w, this.C);
                }
                if ((j2 & j3) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str2);
                }
                if ((j2 & j4) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.v(this.x, str3, 0, 0, null, null, null, null, null, null, null, null);
                }
                if ((j2 & 97) != 0) {
                    kotlin.jvm.internal.m.d(this.y, i2);
                }
                if ((j2 & 98) != 0) {
                    constraintLayout = this.z;
                    constraintLayout.getClass();
                    if (gradientStyle != null && (colors = gradientStyle.getColors()) != null) {
                        arrayList = new ArrayList();
                        for (String str4 : colors) {
                            try {
                                kotlin.k kVar = Result.b;
                                failure = Integer.valueOf(Color.parseColor(str4));
                            } catch (Throwable th) {
                                kotlin.k kVar2 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            if (failure instanceof Result.Failure) {
                                failure = null;
                            }
                            num = (Integer) failure;
                            if (num != null) {
                                arrayList.add(num);
                            }
                        }
                        if (arrayList.size() >= 2) {
                            arrayList2 = arrayList;
                        } else {
                            arrayList2 = null;
                        }
                        if (arrayList2 != null) {
                            angle = ((gradientStyle.getAngle() % 360) + 360) % 360;
                            if (angle == 0) {
                                orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                            } else if (angle == 45) {
                                orientation = GradientDrawable.Orientation.BL_TR;
                            } else if (angle == 90) {
                                orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                            } else if (angle == 135) {
                                orientation = GradientDrawable.Orientation.BR_TL;
                            } else if (angle == 180) {
                                orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                            } else if (angle == 225) {
                                orientation = GradientDrawable.Orientation.TR_BL;
                            } else if (angle == 270) {
                                orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                            } else if (angle != 315) {
                                orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                            } else {
                                orientation = GradientDrawable.Orientation.TL_BR;
                            }
                            GradientDrawable gradientDrawable = new GradientDrawable(orientation, CollectionsKt.D0(arrayList2));
                            gradientDrawable.setShape(0);
                            gradientDrawable.setGradientType(0);
                            constraintLayout.setBackground(gradientDrawable);
                        }
                    }
                }
                if ((j2 & 100) != 0) {
                    com.bumptech.glide.d.y0(this.A, str);
                }
            }
            j3 = 104;
            if ((j2 & 112) == 0) {
                if (aVar != null) {
                    observableField = aVar.f67641j;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                }
            }
            if ((64 & j2) != 0) {
                com.facebook.appevents.c.o0(this.w, this.C);
            }
            if ((j2 & j3) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str2);
            }
            if ((j2 & j4) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.v(this.x, str3, 0, 0, null, null, null, null, null, null, null, null);
            }
            if ((j2 & 97) != 0) {
                kotlin.jvm.internal.m.d(this.y, i2);
            }
            if ((j2 & 98) != 0) {
                constraintLayout = this.z;
                constraintLayout.getClass();
                if (gradientStyle != null) {
                    arrayList = new ArrayList();
                    while (r9.hasNext()) {
                        kotlin.k kVar3 = Result.b;
                        failure = Integer.valueOf(Color.parseColor(str4));
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        num = (Integer) failure;
                        if (num != null) {
                            arrayList.add(num);
                        }
                    }
                    if (arrayList.size() >= 2) {
                        arrayList2 = arrayList;
                    } else {
                        arrayList2 = null;
                    }
                    if (arrayList2 != null) {
                        angle = ((gradientStyle.getAngle() % 360) + 360) % 360;
                        if (angle == 0) {
                            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                        } else if (angle == 45) {
                            orientation = GradientDrawable.Orientation.BL_TR;
                        } else if (angle == 90) {
                            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                        } else if (angle == 135) {
                            orientation = GradientDrawable.Orientation.BR_TL;
                        } else if (angle == 180) {
                            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                        } else if (angle == 225) {
                            orientation = GradientDrawable.Orientation.TR_BL;
                        } else if (angle == 270) {
                            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                        } else if (angle != 315) {
                            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                        } else {
                            orientation = GradientDrawable.Orientation.TL_BR;
                        }
                        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, CollectionsKt.D0(arrayList2));
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setGradientType(0);
                        constraintLayout.setBackground(gradientDrawable2);
                    }
                }
            }
            if ((j2 & 100) != 0) {
                com.bumptech.glide.d.y0(this.A, str);
            }
        }
        j3 = 104;
        j4 = 112;
        i2 = 0;
        gradientStyle = null;
        str = null;
        str2 = null;
        if ((64 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, this.C);
        }
        if ((j2 & j3) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str2);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.x, str3, 0, 0, null, null, null, null, null, null, null, null);
        }
        if ((j2 & 97) != 0) {
            kotlin.jvm.internal.m.d(this.y, i2);
        }
        if ((j2 & 98) != 0) {
            constraintLayout = this.z;
            constraintLayout.getClass();
            if (gradientStyle != null) {
                arrayList = new ArrayList();
                while (r9.hasNext()) {
                    kotlin.k kVar4 = Result.b;
                    failure = Integer.valueOf(Color.parseColor(str4));
                    if (failure instanceof Result.Failure) {
                        failure = null;
                    }
                    num = (Integer) failure;
                    if (num != null) {
                        arrayList.add(num);
                    }
                }
                if (arrayList.size() >= 2) {
                    arrayList2 = arrayList;
                } else {
                    arrayList2 = null;
                }
                if (arrayList2 != null) {
                    angle = ((gradientStyle.getAngle() % 360) + 360) % 360;
                    if (angle == 0) {
                        orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                    } else if (angle == 45) {
                        orientation = GradientDrawable.Orientation.BL_TR;
                    } else if (angle == 90) {
                        orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                    } else if (angle == 135) {
                        orientation = GradientDrawable.Orientation.BR_TL;
                    } else if (angle == 180) {
                        orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                    } else if (angle == 225) {
                        orientation = GradientDrawable.Orientation.TR_BL;
                    } else if (angle == 270) {
                        orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    } else if (angle != 315) {
                        orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                    } else {
                        orientation = GradientDrawable.Orientation.TL_BR;
                    }
                    GradientDrawable gradientDrawable3 = new GradientDrawable(orientation, CollectionsKt.D0(arrayList2));
                    gradientDrawable3.setShape(0);
                    gradientDrawable3.setGradientType(0);
                    constraintLayout.setBackground(gradientDrawable3);
                }
            }
        }
        if ((j2 & 100) != 0) {
            com.bumptech.glide.d.y0(this.A, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 64L;
        }
        C();
    }
}
