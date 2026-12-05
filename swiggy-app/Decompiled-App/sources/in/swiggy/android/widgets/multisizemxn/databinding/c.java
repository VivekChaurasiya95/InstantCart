package in.swiggy.android.widgets.multisizemxn.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.core.impl.utils.executor.i;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.commons.utils.CropType;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.commonsui.utils.v;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.multisizemxn.item.m;
import in.swiggy.android.widget.multisizemxn.item.o;
import in.swiggy.android.widget.multisizemxn.view.f;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends z {
    public static final SparseIntArray E;
    public o A;
    public final MaterialCardView B;
    public final DlsTextView C;
    public long D;
    public final androidx.compose.runtime.internal.b w;
    public final AppCompatImageView x;
    public final AppCompatImageView y;
    public final FrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widgets.multisizemxn.c.expiryLottieView, 5);
    }

    public c(g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 6, null, E);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        super(7, view, gVar);
        this.w = bVar;
        this.x = appCompatImageView;
        this.y = appCompatImageView2;
        this.z = frameLayout;
        this.D = -1L;
        bVar.f6555e = this;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[3];
        this.B = materialCardView;
        materialCardView.setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        this.C = dlsTextView;
        dlsTextView.setTag(null);
        frameLayout.setTag(null);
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
                    this.D |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 64;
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
        this.A = (o) obj;
        synchronized (this) {
            this.D |= 128;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:116:0x028b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0293  */
    /* JADX WARN: Code duplicated, block: B:128:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:130:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:131:0x030b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0317  */
    /* JADX WARN: Code duplicated, block: B:137:0x0322  */
    /* JADX WARN: Code duplicated, block: B:140:0x032d  */
    /* JADX WARN: Code duplicated, block: B:143:0x034d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0360  */
    /* JADX WARN: Code duplicated, block: B:147:0x036a  */
    /* JADX WARN: Code duplicated, block: B:150:0x038d  */
    /* JADX WARN: Code duplicated, block: B:153:0x039a  */
    /* JADX WARN: Code duplicated, block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0108  */
    /* JADX WARN: Code duplicated, block: B:40:0x0116  */
    /* JADX WARN: Code duplicated, block: B:42:0x011a  */
    /* JADX WARN: Code duplicated, block: B:44:0x011f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:55:0x013c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0144  */
    /* JADX WARN: Code duplicated, block: B:59:0x014b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0156  */
    /* JADX WARN: Code duplicated, block: B:66:0x015c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0163  */
    /* JADX WARN: Code duplicated, block: B:70:0x0166  */
    /* JADX WARN: Code duplicated, block: B:74:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0171  */
    /* JADX WARN: Code duplicated, block: B:76:0x017a  */
    /* JADX WARN: Code duplicated, block: B:79:0x017f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0184  */
    /* JADX WARN: Code duplicated, block: B:84:0x018c  */
    /* JADX WARN: Code duplicated, block: B:85:0x018f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0192 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x019c  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b8  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        int i2;
        String str;
        in.swiggy.android.widget.multisizemxn.item.g gVar;
        boolean z;
        String str2;
        boolean z2;
        LabelFont labelFont;
        float f2;
        int i3;
        in.swiggy.android.dogallery.ui.gallery.tab.a aVar;
        String str3;
        String str4;
        float f3;
        float f4;
        int i4;
        float f5;
        int i5;
        float f6;
        String str5;
        float f7;
        float f8;
        Drawable drawable;
        Uri uri;
        CropType cropType;
        m mVar;
        String str6;
        float f9;
        float f10;
        float f11;
        float f12;
        z zVar;
        AppCompatImageView appCompatImageView;
        DlsTextView dlsTextView;
        DlsFont dlsFont;
        DlsFont dlsFontZ;
        long j8;
        float f13;
        String str7;
        String str8;
        String str9;
        Uri uri2;
        float f14;
        int i6;
        float f15;
        float f16;
        float f17;
        int i7;
        boolean z3;
        String str10;
        float f18;
        boolean z4;
        boolean z5;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        ObservableFloat observableFloat;
        ObservableField observableField;
        ObservableBoolean observableBoolean2;
        ObservableFloat observableFloat2;
        ObservableInt observableInt2;
        Uri uri3;
        f fVar;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        o oVar = this.A;
        if ((511 & j2) != 0) {
            long j9 = j2 & 384;
            if (j9 != 0) {
                if (oVar != null) {
                    j3 = 448;
                    drawable = (Drawable) oVar.Y.getF87262a();
                    labelFont = oVar.I;
                    j4 = 386;
                    i3 = oVar.C;
                    fVar = oVar.f75977m;
                    j5 = 400;
                    String str11 = (String) oVar.P.getF87262a();
                    str8 = (String) oVar.E.getF87262a();
                    j6 = 392;
                    mVar = (m) oVar.C0.getF87262a();
                    str6 = oVar.F;
                    cropType = oVar.z;
                    str9 = str11;
                    j8 = oVar.V;
                    str7 = (String) oVar.U.getF87262a();
                    uri3 = oVar.X;
                    i2 = oVar.D;
                } else {
                    j3 = 448;
                    j4 = 386;
                    j5 = 400;
                    j6 = 392;
                    j8 = 0;
                    uri3 = null;
                    i2 = 0;
                    str7 = null;
                    cropType = null;
                    drawable = null;
                    labelFont = null;
                    i3 = 0;
                    fVar = null;
                    str8 = null;
                    mVar = null;
                    str6 = null;
                    str9 = null;
                }
                uri2 = uri3;
                if (fVar != null) {
                    f13 = fVar.b;
                    f7 = fVar.f76010a;
                } else {
                    f13 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            } else {
                j2 = j2;
                j3 = 448;
                j4 = 386;
                j5 = 400;
                j6 = 392;
                j8 = 0;
                f13 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                i2 = 0;
                str7 = null;
                cropType = null;
                drawable = null;
                labelFont = null;
                i3 = 0;
                f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                str8 = null;
                mVar = null;
                str6 = null;
                str9 = null;
                uri2 = null;
            }
            if ((j2 & 417) != 0) {
                f8 = f13;
                if (oVar != null) {
                    ObservableFloat observableFloat3 = (ObservableFloat) oVar.N.getF87262a();
                    observableInt2 = oVar.M;
                    observableFloat2 = observableFloat3;
                } else {
                    observableFloat2 = null;
                    observableInt2 = null;
                }
                str5 = str7;
                R(0, observableFloat2);
                R(5, observableInt2);
                f14 = observableFloat2 != null ? observableFloat2.b : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                i6 = observableInt2 != null ? observableInt2.b : 0;
                if ((j2 & 481) != 0 || oVar == null) {
                    f15 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f16 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f17 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    float f19 = oVar.Q;
                    float f20 = oVar.S;
                    f17 = oVar.R;
                    f16 = oVar.T;
                    f15 = f20;
                    f4 = f19;
                }
                if ((j2 & 388) != 0) {
                    f6 = f15;
                    if (oVar != null) {
                        observableBoolean2 = oVar.G;
                    } else {
                        observableBoolean2 = null;
                    }
                    i7 = i6;
                    R(2, observableBoolean2);
                    z3 = observableBoolean2 != null ? observableBoolean2.b : false;
                    if ((j2 & j6) != 0) {
                        if (oVar != null) {
                            observableField = oVar.H;
                        } else {
                            observableField = null;
                        }
                        z2 = z3;
                        R(3, observableField);
                        str10 = observableField != null ? (String) observableField.e() : null;
                        if ((j2 & j5) != 0) {
                            if (oVar != null) {
                                observableFloat = oVar.K;
                            } else {
                                observableFloat = null;
                            }
                            str = str10;
                            R(4, observableFloat);
                            if (observableFloat != null) {
                                f18 = observableFloat.b;
                            }
                            if ((j2 & j4) != 0) {
                                if (oVar != null) {
                                    gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                                } else {
                                    gVar = null;
                                }
                                f2 = f18;
                                if (gVar != null) {
                                    observableBoolean = gVar.p;
                                } else {
                                    observableBoolean = null;
                                }
                                f9 = f16;
                                R(1, observableBoolean);
                                if (observableBoolean != null) {
                                    z4 = observableBoolean.b;
                                } else {
                                    z4 = false;
                                }
                                if (j9 == 0 && gVar != null) {
                                    str2 = gVar.t;
                                    aVar = gVar.D;
                                }
                                if ((j2 & j3) != 0) {
                                    if (oVar != null) {
                                        observableInt = oVar.L;
                                    } else {
                                        observableInt = null;
                                    }
                                    z5 = z4;
                                    R(6, observableInt);
                                    if (observableInt != null) {
                                        f5 = f14;
                                        z = z5;
                                        i4 = observableInt.b;
                                    }
                                    long j10 = j8;
                                    str3 = str8;
                                    str4 = str9;
                                    f3 = f17;
                                    i5 = i7;
                                    j7 = j10;
                                    uri = uri2;
                                } else {
                                    z5 = z4;
                                }
                                f5 = f14;
                                z = z5;
                                i4 = 0;
                                long j11 = j8;
                                str3 = str8;
                                str4 = str9;
                                f3 = f17;
                                i5 = i7;
                                j7 = j11;
                                uri = uri2;
                            } else {
                                f2 = f18;
                                f9 = f16;
                                z4 = false;
                                gVar = null;
                            }
                            str2 = null;
                            aVar = null;
                            if ((j2 & j3) != 0) {
                                if (oVar != null) {
                                    observableInt = oVar.L;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z4;
                                R(6, observableInt);
                                if (observableInt != null) {
                                    f5 = f14;
                                    z = z5;
                                    i4 = observableInt.b;
                                }
                                long j12 = j8;
                                str3 = str8;
                                str4 = str9;
                                f3 = f17;
                                i5 = i7;
                                j7 = j12;
                                uri = uri2;
                            } else {
                                z5 = z4;
                            }
                            f5 = f14;
                            z = z5;
                            i4 = 0;
                            long j13 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j13;
                            uri = uri2;
                        } else {
                            str = str10;
                        }
                        f18 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if ((j2 & j4) != 0) {
                            if (oVar != null) {
                                gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                            } else {
                                gVar = null;
                            }
                            f2 = f18;
                            if (gVar != null) {
                                observableBoolean = gVar.p;
                            } else {
                                observableBoolean = null;
                            }
                            f9 = f16;
                            R(1, observableBoolean);
                            if (observableBoolean != null) {
                                z4 = observableBoolean.b;
                            } else {
                                z4 = false;
                            }
                            if (j9 == 0) {
                            }
                            if ((j2 & j3) != 0) {
                                if (oVar != null) {
                                    observableInt = oVar.L;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z4;
                                R(6, observableInt);
                                if (observableInt != null) {
                                    f5 = f14;
                                    z = z5;
                                    i4 = observableInt.b;
                                }
                                long j14 = j8;
                                str3 = str8;
                                str4 = str9;
                                f3 = f17;
                                i5 = i7;
                                j7 = j14;
                                uri = uri2;
                            } else {
                                z5 = z4;
                            }
                            f5 = f14;
                            z = z5;
                            i4 = 0;
                            long j15 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j15;
                            uri = uri2;
                        } else {
                            f2 = f18;
                            f9 = f16;
                            z4 = false;
                            gVar = null;
                        }
                        str2 = null;
                        aVar = null;
                        if ((j2 & j3) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.L;
                            } else {
                                observableInt = null;
                            }
                            z5 = z4;
                            R(6, observableInt);
                            if (observableInt != null) {
                                f5 = f14;
                                z = z5;
                                i4 = observableInt.b;
                            }
                            long j16 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j16;
                            uri = uri2;
                        } else {
                            z5 = z4;
                        }
                        f5 = f14;
                        z = z5;
                        i4 = 0;
                        long j17 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j17;
                        uri = uri2;
                    } else {
                        z2 = z3;
                    }
                    if ((j2 & j5) != 0) {
                        if (oVar != null) {
                            observableFloat = oVar.K;
                        } else {
                            observableFloat = null;
                        }
                        str = str10;
                        R(4, observableFloat);
                        if (observableFloat != null) {
                            f18 = observableFloat.b;
                        }
                        if ((j2 & j4) != 0) {
                            if (oVar != null) {
                                gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                            } else {
                                gVar = null;
                            }
                            f2 = f18;
                            if (gVar != null) {
                                observableBoolean = gVar.p;
                            } else {
                                observableBoolean = null;
                            }
                            f9 = f16;
                            R(1, observableBoolean);
                            if (observableBoolean != null) {
                                z4 = observableBoolean.b;
                            } else {
                                z4 = false;
                            }
                            if (j9 == 0) {
                            }
                            if ((j2 & j3) != 0) {
                                if (oVar != null) {
                                    observableInt = oVar.L;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z4;
                                R(6, observableInt);
                                if (observableInt != null) {
                                    f5 = f14;
                                    z = z5;
                                    i4 = observableInt.b;
                                }
                                long j18 = j8;
                                str3 = str8;
                                str4 = str9;
                                f3 = f17;
                                i5 = i7;
                                j7 = j18;
                                uri = uri2;
                            } else {
                                z5 = z4;
                            }
                            f5 = f14;
                            z = z5;
                            i4 = 0;
                            long j19 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j19;
                            uri = uri2;
                        } else {
                            f2 = f18;
                            f9 = f16;
                            z4 = false;
                            gVar = null;
                        }
                        str2 = null;
                        aVar = null;
                        if ((j2 & j3) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.L;
                            } else {
                                observableInt = null;
                            }
                            z5 = z4;
                            R(6, observableInt);
                            if (observableInt != null) {
                                f5 = f14;
                                z = z5;
                                i4 = observableInt.b;
                            }
                            long j110 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j110;
                            uri = uri2;
                        } else {
                            z5 = z4;
                        }
                        f5 = f14;
                        z = z5;
                        i4 = 0;
                        long j111 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j111;
                        uri = uri2;
                    } else {
                        str = str10;
                    }
                    f18 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j2 & j4) != 0) {
                        if (oVar != null) {
                            gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                        } else {
                            gVar = null;
                        }
                        f2 = f18;
                        if (gVar != null) {
                            observableBoolean = gVar.p;
                        } else {
                            observableBoolean = null;
                        }
                        f9 = f16;
                        R(1, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                        if (j9 == 0) {
                        }
                        if ((j2 & j3) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.L;
                            } else {
                                observableInt = null;
                            }
                            z5 = z4;
                            R(6, observableInt);
                            if (observableInt != null) {
                                f5 = f14;
                                z = z5;
                                i4 = observableInt.b;
                            }
                            long j112 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j112;
                            uri = uri2;
                        } else {
                            z5 = z4;
                        }
                        f5 = f14;
                        z = z5;
                        i4 = 0;
                        long j113 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j113;
                        uri = uri2;
                    } else {
                        f2 = f18;
                        f9 = f16;
                        z4 = false;
                        gVar = null;
                    }
                    str2 = null;
                    aVar = null;
                    if ((j2 & j3) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.L;
                        } else {
                            observableInt = null;
                        }
                        z5 = z4;
                        R(6, observableInt);
                        if (observableInt != null) {
                            f5 = f14;
                            z = z5;
                            i4 = observableInt.b;
                        }
                        long j114 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j114;
                        uri = uri2;
                    } else {
                        z5 = z4;
                    }
                    f5 = f14;
                    z = z5;
                    i4 = 0;
                    long j115 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j115;
                    uri = uri2;
                } else {
                    f6 = f15;
                    i7 = i6;
                }
                if ((j2 & j6) != 0) {
                    if (oVar != null) {
                        observableField = oVar.H;
                    } else {
                        observableField = null;
                    }
                    z2 = z3;
                    R(3, observableField);
                    if (observableField != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (oVar != null) {
                            observableFloat = oVar.K;
                        } else {
                            observableFloat = null;
                        }
                        str = str10;
                        R(4, observableFloat);
                        if (observableFloat != null) {
                            f18 = observableFloat.b;
                        }
                        if ((j2 & j4) != 0) {
                            if (oVar != null) {
                                gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                            } else {
                                gVar = null;
                            }
                            f2 = f18;
                            if (gVar != null) {
                                observableBoolean = gVar.p;
                            } else {
                                observableBoolean = null;
                            }
                            f9 = f16;
                            R(1, observableBoolean);
                            if (observableBoolean != null) {
                                z4 = observableBoolean.b;
                            } else {
                                z4 = false;
                            }
                            if (j9 == 0) {
                            }
                            if ((j2 & j3) != 0) {
                                if (oVar != null) {
                                    observableInt = oVar.L;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z4;
                                R(6, observableInt);
                                if (observableInt != null) {
                                    f5 = f14;
                                    z = z5;
                                    i4 = observableInt.b;
                                }
                                long j116 = j8;
                                str3 = str8;
                                str4 = str9;
                                f3 = f17;
                                i5 = i7;
                                j7 = j116;
                                uri = uri2;
                            } else {
                                z5 = z4;
                            }
                            f5 = f14;
                            z = z5;
                            i4 = 0;
                            long j117 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j117;
                            uri = uri2;
                        } else {
                            f2 = f18;
                            f9 = f16;
                            z4 = false;
                            gVar = null;
                        }
                        str2 = null;
                        aVar = null;
                        if ((j2 & j3) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.L;
                            } else {
                                observableInt = null;
                            }
                            z5 = z4;
                            R(6, observableInt);
                            if (observableInt != null) {
                                f5 = f14;
                                z = z5;
                                i4 = observableInt.b;
                            }
                            long j118 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j118;
                            uri = uri2;
                        } else {
                            z5 = z4;
                        }
                        f5 = f14;
                        z = z5;
                        i4 = 0;
                        long j119 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j119;
                        uri = uri2;
                    } else {
                        str = str10;
                    }
                    f18 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j2 & j4) != 0) {
                        if (oVar != null) {
                            gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                        } else {
                            gVar = null;
                        }
                        f2 = f18;
                        if (gVar != null) {
                            observableBoolean = gVar.p;
                        } else {
                            observableBoolean = null;
                        }
                        f9 = f16;
                        R(1, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                        if (j9 == 0) {
                        }
                        if ((j2 & j3) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.L;
                            } else {
                                observableInt = null;
                            }
                            z5 = z4;
                            R(6, observableInt);
                            if (observableInt != null) {
                                f5 = f14;
                                z = z5;
                                i4 = observableInt.b;
                            }
                            long j1110 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j1110;
                            uri = uri2;
                        } else {
                            z5 = z4;
                        }
                        f5 = f14;
                        z = z5;
                        i4 = 0;
                        long j1111 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j1111;
                        uri = uri2;
                    } else {
                        f2 = f18;
                        f9 = f16;
                        z4 = false;
                        gVar = null;
                    }
                    str2 = null;
                    aVar = null;
                    if ((j2 & j3) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.L;
                        } else {
                            observableInt = null;
                        }
                        z5 = z4;
                        R(6, observableInt);
                        if (observableInt != null) {
                            f5 = f14;
                            z = z5;
                            i4 = observableInt.b;
                        }
                        long j1112 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j1112;
                        uri = uri2;
                    } else {
                        z5 = z4;
                    }
                    f5 = f14;
                    z = z5;
                    i4 = 0;
                    long j1113 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j1113;
                    uri = uri2;
                } else {
                    z2 = z3;
                }
                if ((j2 & j5) != 0) {
                    if (oVar != null) {
                        observableFloat = oVar.K;
                    } else {
                        observableFloat = null;
                    }
                    str = str10;
                    R(4, observableFloat);
                    if (observableFloat != null) {
                        f18 = observableFloat.b;
                    }
                    if ((j2 & j4) != 0) {
                        if (oVar != null) {
                            gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                        } else {
                            gVar = null;
                        }
                        f2 = f18;
                        if (gVar != null) {
                            observableBoolean = gVar.p;
                        } else {
                            observableBoolean = null;
                        }
                        f9 = f16;
                        R(1, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                        if (j9 == 0) {
                        }
                        if ((j2 & j3) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.L;
                            } else {
                                observableInt = null;
                            }
                            z5 = z4;
                            R(6, observableInt);
                            if (observableInt != null) {
                                f5 = f14;
                                z = z5;
                                i4 = observableInt.b;
                            }
                            long j1114 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j1114;
                            uri = uri2;
                        } else {
                            z5 = z4;
                        }
                        f5 = f14;
                        z = z5;
                        i4 = 0;
                        long j1115 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j1115;
                        uri = uri2;
                    } else {
                        f2 = f18;
                        f9 = f16;
                        z4 = false;
                        gVar = null;
                    }
                    str2 = null;
                    aVar = null;
                    if ((j2 & j3) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.L;
                        } else {
                            observableInt = null;
                        }
                        z5 = z4;
                        R(6, observableInt);
                        if (observableInt != null) {
                            f5 = f14;
                            z = z5;
                            i4 = observableInt.b;
                        }
                        long j1116 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j1116;
                        uri = uri2;
                    } else {
                        z5 = z4;
                    }
                    f5 = f14;
                    z = z5;
                    i4 = 0;
                    long j1117 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j1117;
                    uri = uri2;
                } else {
                    str = str10;
                }
                f18 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j2 & j4) != 0) {
                    if (oVar != null) {
                        gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                    } else {
                        gVar = null;
                    }
                    f2 = f18;
                    if (gVar != null) {
                        observableBoolean = gVar.p;
                    } else {
                        observableBoolean = null;
                    }
                    f9 = f16;
                    R(1, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    if (j9 == 0) {
                    }
                    if ((j2 & j3) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.L;
                        } else {
                            observableInt = null;
                        }
                        z5 = z4;
                        R(6, observableInt);
                        if (observableInt != null) {
                            f5 = f14;
                            z = z5;
                            i4 = observableInt.b;
                        }
                        long j1118 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j1118;
                        uri = uri2;
                    } else {
                        z5 = z4;
                    }
                    f5 = f14;
                    z = z5;
                    i4 = 0;
                    long j1119 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j1119;
                    uri = uri2;
                } else {
                    f2 = f18;
                    f9 = f16;
                    z4 = false;
                    gVar = null;
                }
                str2 = null;
                aVar = null;
                if ((j2 & j3) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.L;
                    } else {
                        observableInt = null;
                    }
                    z5 = z4;
                    R(6, observableInt);
                    if (observableInt != null) {
                        f5 = f14;
                        z = z5;
                        i4 = observableInt.b;
                    }
                    long j11110 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j11110;
                    uri = uri2;
                } else {
                    z5 = z4;
                }
                f5 = f14;
                z = z5;
                i4 = 0;
                long j11111 = j8;
                str3 = str8;
                str4 = str9;
                f3 = f17;
                i5 = i7;
                j7 = j11111;
                uri = uri2;
            } else {
                f8 = f13;
                i2 = i2;
                str5 = str7;
                f14 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & 481) != 0) {
                f15 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f16 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f17 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                f15 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f16 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f17 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & 388) != 0) {
                f6 = f15;
                if (oVar != null) {
                    observableBoolean2 = oVar.G;
                } else {
                    observableBoolean2 = null;
                }
                i7 = i6;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & j6) != 0) {
                    if (oVar != null) {
                        observableField = oVar.H;
                    } else {
                        observableField = null;
                    }
                    z2 = z3;
                    R(3, observableField);
                    if (observableField != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (oVar != null) {
                            observableFloat = oVar.K;
                        } else {
                            observableFloat = null;
                        }
                        str = str10;
                        R(4, observableFloat);
                        if (observableFloat != null) {
                            f18 = observableFloat.b;
                        }
                        if ((j2 & j4) != 0) {
                            if (oVar != null) {
                                gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                            } else {
                                gVar = null;
                            }
                            f2 = f18;
                            if (gVar != null) {
                                observableBoolean = gVar.p;
                            } else {
                                observableBoolean = null;
                            }
                            f9 = f16;
                            R(1, observableBoolean);
                            if (observableBoolean != null) {
                                z4 = observableBoolean.b;
                            } else {
                                z4 = false;
                            }
                            if (j9 == 0) {
                            }
                            if ((j2 & j3) != 0) {
                                if (oVar != null) {
                                    observableInt = oVar.L;
                                } else {
                                    observableInt = null;
                                }
                                z5 = z4;
                                R(6, observableInt);
                                if (observableInt != null) {
                                    f5 = f14;
                                    z = z5;
                                    i4 = observableInt.b;
                                }
                                long j11112 = j8;
                                str3 = str8;
                                str4 = str9;
                                f3 = f17;
                                i5 = i7;
                                j7 = j11112;
                                uri = uri2;
                            } else {
                                z5 = z4;
                            }
                            f5 = f14;
                            z = z5;
                            i4 = 0;
                            long j11113 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j11113;
                            uri = uri2;
                        } else {
                            f2 = f18;
                            f9 = f16;
                            z4 = false;
                            gVar = null;
                        }
                        str2 = null;
                        aVar = null;
                        if ((j2 & j3) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.L;
                            } else {
                                observableInt = null;
                            }
                            z5 = z4;
                            R(6, observableInt);
                            if (observableInt != null) {
                                f5 = f14;
                                z = z5;
                                i4 = observableInt.b;
                            }
                            long j11114 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j11114;
                            uri = uri2;
                        } else {
                            z5 = z4;
                        }
                        f5 = f14;
                        z = z5;
                        i4 = 0;
                        long j11115 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j11115;
                        uri = uri2;
                    } else {
                        str = str10;
                    }
                    f18 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j2 & j4) != 0) {
                        if (oVar != null) {
                            gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                        } else {
                            gVar = null;
                        }
                        f2 = f18;
                        if (gVar != null) {
                            observableBoolean = gVar.p;
                        } else {
                            observableBoolean = null;
                        }
                        f9 = f16;
                        R(1, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                        if (j9 == 0) {
                        }
                        if ((j2 & j3) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.L;
                            } else {
                                observableInt = null;
                            }
                            z5 = z4;
                            R(6, observableInt);
                            if (observableInt != null) {
                                f5 = f14;
                                z = z5;
                                i4 = observableInt.b;
                            }
                            long j11116 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j11116;
                            uri = uri2;
                        } else {
                            z5 = z4;
                        }
                        f5 = f14;
                        z = z5;
                        i4 = 0;
                        long j11117 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j11117;
                        uri = uri2;
                    } else {
                        f2 = f18;
                        f9 = f16;
                        z4 = false;
                        gVar = null;
                    }
                    str2 = null;
                    aVar = null;
                    if ((j2 & j3) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.L;
                        } else {
                            observableInt = null;
                        }
                        z5 = z4;
                        R(6, observableInt);
                        if (observableInt != null) {
                            f5 = f14;
                            z = z5;
                            i4 = observableInt.b;
                        }
                        long j11118 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j11118;
                        uri = uri2;
                    } else {
                        z5 = z4;
                    }
                    f5 = f14;
                    z = z5;
                    i4 = 0;
                    long j11119 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j11119;
                    uri = uri2;
                } else {
                    z2 = z3;
                }
                if ((j2 & j5) != 0) {
                    if (oVar != null) {
                        observableFloat = oVar.K;
                    } else {
                        observableFloat = null;
                    }
                    str = str10;
                    R(4, observableFloat);
                    if (observableFloat != null) {
                        f18 = observableFloat.b;
                    }
                    if ((j2 & j4) != 0) {
                        if (oVar != null) {
                            gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                        } else {
                            gVar = null;
                        }
                        f2 = f18;
                        if (gVar != null) {
                            observableBoolean = gVar.p;
                        } else {
                            observableBoolean = null;
                        }
                        f9 = f16;
                        R(1, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                        if (j9 == 0) {
                        }
                        if ((j2 & j3) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.L;
                            } else {
                                observableInt = null;
                            }
                            z5 = z4;
                            R(6, observableInt);
                            if (observableInt != null) {
                                f5 = f14;
                                z = z5;
                                i4 = observableInt.b;
                            }
                            long j111110 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j111110;
                            uri = uri2;
                        } else {
                            z5 = z4;
                        }
                        f5 = f14;
                        z = z5;
                        i4 = 0;
                        long j111111 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j111111;
                        uri = uri2;
                    } else {
                        f2 = f18;
                        f9 = f16;
                        z4 = false;
                        gVar = null;
                    }
                    str2 = null;
                    aVar = null;
                    if ((j2 & j3) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.L;
                        } else {
                            observableInt = null;
                        }
                        z5 = z4;
                        R(6, observableInt);
                        if (observableInt != null) {
                            f5 = f14;
                            z = z5;
                            i4 = observableInt.b;
                        }
                        long j111112 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j111112;
                        uri = uri2;
                    } else {
                        z5 = z4;
                    }
                    f5 = f14;
                    z = z5;
                    i4 = 0;
                    long j111113 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j111113;
                    uri = uri2;
                } else {
                    str = str10;
                }
                f18 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j2 & j4) != 0) {
                    if (oVar != null) {
                        gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                    } else {
                        gVar = null;
                    }
                    f2 = f18;
                    if (gVar != null) {
                        observableBoolean = gVar.p;
                    } else {
                        observableBoolean = null;
                    }
                    f9 = f16;
                    R(1, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    if (j9 == 0) {
                    }
                    if ((j2 & j3) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.L;
                        } else {
                            observableInt = null;
                        }
                        z5 = z4;
                        R(6, observableInt);
                        if (observableInt != null) {
                            f5 = f14;
                            z = z5;
                            i4 = observableInt.b;
                        }
                        long j111114 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j111114;
                        uri = uri2;
                    } else {
                        z5 = z4;
                    }
                    f5 = f14;
                    z = z5;
                    i4 = 0;
                    long j111115 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j111115;
                    uri = uri2;
                } else {
                    f2 = f18;
                    f9 = f16;
                    z4 = false;
                    gVar = null;
                }
                str2 = null;
                aVar = null;
                if ((j2 & j3) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.L;
                    } else {
                        observableInt = null;
                    }
                    z5 = z4;
                    R(6, observableInt);
                    if (observableInt != null) {
                        f5 = f14;
                        z = z5;
                        i4 = observableInt.b;
                    }
                    long j111116 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j111116;
                    uri = uri2;
                } else {
                    z5 = z4;
                }
                f5 = f14;
                z = z5;
                i4 = 0;
                long j111117 = j8;
                str3 = str8;
                str4 = str9;
                f3 = f17;
                i5 = i7;
                j7 = j111117;
                uri = uri2;
            } else {
                f6 = f15;
                i7 = i6;
            }
            if ((j2 & j6) != 0) {
                if (oVar != null) {
                    observableField = oVar.H;
                } else {
                    observableField = null;
                }
                z2 = z3;
                R(3, observableField);
                if (observableField != null) {
                }
                if ((j2 & j5) != 0) {
                    if (oVar != null) {
                        observableFloat = oVar.K;
                    } else {
                        observableFloat = null;
                    }
                    str = str10;
                    R(4, observableFloat);
                    if (observableFloat != null) {
                        f18 = observableFloat.b;
                    }
                    if ((j2 & j4) != 0) {
                        if (oVar != null) {
                            gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                        } else {
                            gVar = null;
                        }
                        f2 = f18;
                        if (gVar != null) {
                            observableBoolean = gVar.p;
                        } else {
                            observableBoolean = null;
                        }
                        f9 = f16;
                        R(1, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                        if (j9 == 0) {
                        }
                        if ((j2 & j3) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.L;
                            } else {
                                observableInt = null;
                            }
                            z5 = z4;
                            R(6, observableInt);
                            if (observableInt != null) {
                                f5 = f14;
                                z = z5;
                                i4 = observableInt.b;
                            }
                            long j111118 = j8;
                            str3 = str8;
                            str4 = str9;
                            f3 = f17;
                            i5 = i7;
                            j7 = j111118;
                            uri = uri2;
                        } else {
                            z5 = z4;
                        }
                        f5 = f14;
                        z = z5;
                        i4 = 0;
                        long j111119 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j111119;
                        uri = uri2;
                    } else {
                        f2 = f18;
                        f9 = f16;
                        z4 = false;
                        gVar = null;
                    }
                    str2 = null;
                    aVar = null;
                    if ((j2 & j3) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.L;
                        } else {
                            observableInt = null;
                        }
                        z5 = z4;
                        R(6, observableInt);
                        if (observableInt != null) {
                            f5 = f14;
                            z = z5;
                            i4 = observableInt.b;
                        }
                        long j1111110 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j1111110;
                        uri = uri2;
                    } else {
                        z5 = z4;
                    }
                    f5 = f14;
                    z = z5;
                    i4 = 0;
                    long j1111111 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j1111111;
                    uri = uri2;
                } else {
                    str = str10;
                }
                f18 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j2 & j4) != 0) {
                    if (oVar != null) {
                        gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                    } else {
                        gVar = null;
                    }
                    f2 = f18;
                    if (gVar != null) {
                        observableBoolean = gVar.p;
                    } else {
                        observableBoolean = null;
                    }
                    f9 = f16;
                    R(1, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    if (j9 == 0) {
                    }
                    if ((j2 & j3) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.L;
                        } else {
                            observableInt = null;
                        }
                        z5 = z4;
                        R(6, observableInt);
                        if (observableInt != null) {
                            f5 = f14;
                            z = z5;
                            i4 = observableInt.b;
                        }
                        long j1111112 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j1111112;
                        uri = uri2;
                    } else {
                        z5 = z4;
                    }
                    f5 = f14;
                    z = z5;
                    i4 = 0;
                    long j1111113 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j1111113;
                    uri = uri2;
                } else {
                    f2 = f18;
                    f9 = f16;
                    z4 = false;
                    gVar = null;
                }
                str2 = null;
                aVar = null;
                if ((j2 & j3) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.L;
                    } else {
                        observableInt = null;
                    }
                    z5 = z4;
                    R(6, observableInt);
                    if (observableInt != null) {
                        f5 = f14;
                        z = z5;
                        i4 = observableInt.b;
                    }
                    long j1111114 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j1111114;
                    uri = uri2;
                } else {
                    z5 = z4;
                }
                f5 = f14;
                z = z5;
                i4 = 0;
                long j1111115 = j8;
                str3 = str8;
                str4 = str9;
                f3 = f17;
                i5 = i7;
                j7 = j1111115;
                uri = uri2;
            } else {
                z2 = z3;
            }
            if ((j2 & j5) != 0) {
                if (oVar != null) {
                    observableFloat = oVar.K;
                } else {
                    observableFloat = null;
                }
                str = str10;
                R(4, observableFloat);
                if (observableFloat != null) {
                    f18 = observableFloat.b;
                }
                if ((j2 & j4) != 0) {
                    if (oVar != null) {
                        gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                    } else {
                        gVar = null;
                    }
                    f2 = f18;
                    if (gVar != null) {
                        observableBoolean = gVar.p;
                    } else {
                        observableBoolean = null;
                    }
                    f9 = f16;
                    R(1, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    if (j9 == 0) {
                    }
                    if ((j2 & j3) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.L;
                        } else {
                            observableInt = null;
                        }
                        z5 = z4;
                        R(6, observableInt);
                        if (observableInt != null) {
                            f5 = f14;
                            z = z5;
                            i4 = observableInt.b;
                        }
                        long j1111116 = j8;
                        str3 = str8;
                        str4 = str9;
                        f3 = f17;
                        i5 = i7;
                        j7 = j1111116;
                        uri = uri2;
                    } else {
                        z5 = z4;
                    }
                    f5 = f14;
                    z = z5;
                    i4 = 0;
                    long j1111117 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j1111117;
                    uri = uri2;
                } else {
                    f2 = f18;
                    f9 = f16;
                    z4 = false;
                    gVar = null;
                }
                str2 = null;
                aVar = null;
                if ((j2 & j3) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.L;
                    } else {
                        observableInt = null;
                    }
                    z5 = z4;
                    R(6, observableInt);
                    if (observableInt != null) {
                        f5 = f14;
                        z = z5;
                        i4 = observableInt.b;
                    }
                    long j1111118 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j1111118;
                    uri = uri2;
                } else {
                    z5 = z4;
                }
                f5 = f14;
                z = z5;
                i4 = 0;
                long j1111119 = j8;
                str3 = str8;
                str4 = str9;
                f3 = f17;
                i5 = i7;
                j7 = j1111119;
                uri = uri2;
            } else {
                str = str10;
            }
            f18 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if ((j2 & j4) != 0) {
                if (oVar != null) {
                    gVar = (in.swiggy.android.widget.multisizemxn.item.g) oVar.Z.getF87262a();
                } else {
                    gVar = null;
                }
                f2 = f18;
                if (gVar != null) {
                    observableBoolean = gVar.p;
                } else {
                    observableBoolean = null;
                }
                f9 = f16;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
                if (j9 == 0) {
                }
                if ((j2 & j3) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.L;
                    } else {
                        observableInt = null;
                    }
                    z5 = z4;
                    R(6, observableInt);
                    if (observableInt != null) {
                        f5 = f14;
                        z = z5;
                        i4 = observableInt.b;
                    }
                    long j11111110 = j8;
                    str3 = str8;
                    str4 = str9;
                    f3 = f17;
                    i5 = i7;
                    j7 = j11111110;
                    uri = uri2;
                } else {
                    z5 = z4;
                }
                f5 = f14;
                z = z5;
                i4 = 0;
                long j11111111 = j8;
                str3 = str8;
                str4 = str9;
                f3 = f17;
                i5 = i7;
                j7 = j11111111;
                uri = uri2;
            } else {
                f2 = f18;
                f9 = f16;
                z4 = false;
                gVar = null;
            }
            str2 = null;
            aVar = null;
            if ((j2 & j3) != 0) {
                if (oVar != null) {
                    observableInt = oVar.L;
                } else {
                    observableInt = null;
                }
                z5 = z4;
                R(6, observableInt);
                if (observableInt != null) {
                    f5 = f14;
                    z = z5;
                    i4 = observableInt.b;
                }
                long j11111112 = j8;
                str3 = str8;
                str4 = str9;
                f3 = f17;
                i5 = i7;
                j7 = j11111112;
                uri = uri2;
            } else {
                z5 = z4;
            }
            f5 = f14;
            z = z5;
            i4 = 0;
            long j11111113 = j8;
            str3 = str8;
            str4 = str9;
            f3 = f17;
            i5 = i7;
            j7 = j11111113;
            uri = uri2;
        } else {
            j2 = j2;
            j3 = 448;
            j4 = 386;
            j5 = 400;
            j6 = 392;
            j7 = 0;
            i2 = 0;
            str = null;
            gVar = null;
            z = false;
            str2 = null;
            z2 = false;
            labelFont = null;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i3 = 0;
            aVar = null;
            str3 = null;
            str4 = null;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i4 = 0;
            f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i5 = 0;
            f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            str5 = null;
            f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            drawable = null;
            uri = null;
            cropType = null;
            mVar = null;
            str6 = null;
            f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if ((j2 & j4) != 0) {
            f10 = f3;
            if (!this.w.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z);
            }
            if (this.w.m()) {
                ((z) this.w.b).N(224, Boolean.valueOf(z));
            }
            if ((j2 & 384) != 0) {
                if (this.w.m()) {
                    ((z) this.w.b).N(225, gVar);
                }
                androidx.compose.foundation.text.contextmenu.internal.z.D(this.x, str4);
                androidx.compose.foundation.text.contextmenu.internal.z.U(this.y, i3);
                androidx.compose.foundation.text.contextmenu.internal.z.R(this.y, i2);
                u.d(this.y, str5, f7, f8, drawable, BucketKey$BucketKeyValue.MODERATE_LOW, uri, j7, cropType, mVar);
                appCompatImageView = this.y;
                appCompatImageView.getClass();
                aVar.getClass();
                if (str2 != null && str2.length() != 0) {
                    ConcurrentHashMap concurrentHashMap = v.f32681a;
                    Context context = appCompatImageView.getContext();
                    context.getClass();
                    v.b(str2, context, "LottieBindingAdapter", aVar);
                }
                com.facebook.appevents.c.W(this.y, str6, null, null, null, null);
                kotlin.jvm.internal.m.k0(i3, this.B);
                kotlin.jvm.internal.m.c0(i2, this.B);
                dlsTextView = this.C;
                dlsTextView.getClass();
                if (labelFont != null) {
                    dlsFont = DlsFont.NOT_FOUND;
                    dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont, dlsFont);
                    if (dlsFontZ == dlsFont) {
                        dlsTextView.setTextStyleV2(i.l0(in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null)));
                    } else {
                        dlsTextView.setTextStyle(in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ));
                    }
                }
                if (z.p >= 4) {
                    this.y.setContentDescription(str3);
                }
            }
            if ((j2 & 388) != 0) {
                com.facebook.appevents.c.z0(this.y, z2);
            }
            if ((j2 & j5) != 0) {
                AppCompatImageView appCompatImageView2 = this.y;
                appCompatImageView2.getClass();
                appCompatImageView2.animate().scaleX(f2).scaleY(f2).setDuration(200L).start();
            }
            if ((j2 & j3) != 0) {
                this.B.setCardBackgroundColor(i4);
                f11 = f6;
                f12 = f9;
                androidx.compose.foundation.text.contextmenu.internal.z.N(this.z, f11, f12, f10, f4, i4);
            } else {
                f11 = f6;
                f12 = f9;
            }
            if ((j2 & 417) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.M(this.B, Float.valueOf(f4), Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Integer.valueOf(i5), Float.valueOf(f5));
            }
            if ((j2 & j6) != 0) {
                com.bumptech.glide.d.y0(this.C, str);
            }
            zVar = (z) this.w.b;
            if (zVar != null) {
                zVar.h();
            }
        }
        f10 = f3;
        if ((j2 & 384) != 0) {
            if (this.w.m()) {
                ((z) this.w.b).N(225, gVar);
            }
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.x, str4);
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.y, i3);
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.y, i2);
            u.d(this.y, str5, f7, f8, drawable, BucketKey$BucketKeyValue.MODERATE_LOW, uri, j7, cropType, mVar);
            appCompatImageView = this.y;
            appCompatImageView.getClass();
            aVar.getClass();
            if (str2 != null) {
                ConcurrentHashMap concurrentHashMap2 = v.f32681a;
                Context context2 = appCompatImageView.getContext();
                context2.getClass();
                v.b(str2, context2, "LottieBindingAdapter", aVar);
            }
            com.facebook.appevents.c.W(this.y, str6, null, null, null, null);
            kotlin.jvm.internal.m.k0(i3, this.B);
            kotlin.jvm.internal.m.c0(i2, this.B);
            dlsTextView = this.C;
            dlsTextView.getClass();
            if (labelFont != null) {
                dlsFont = DlsFont.NOT_FOUND;
                dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont, dlsFont);
                if (dlsFontZ == dlsFont) {
                    dlsTextView.setTextStyleV2(i.l0(in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null)));
                } else {
                    dlsTextView.setTextStyle(in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ));
                }
            }
            if (z.p >= 4) {
                this.y.setContentDescription(str3);
            }
        }
        if ((j2 & 388) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if ((j2 & j5) != 0) {
            AppCompatImageView appCompatImageView3 = this.y;
            appCompatImageView3.getClass();
            appCompatImageView3.animate().scaleX(f2).scaleY(f2).setDuration(200L).start();
        }
        if ((j2 & j3) != 0) {
            this.B.setCardBackgroundColor(i4);
            f11 = f6;
            f12 = f9;
            androidx.compose.foundation.text.contextmenu.internal.z.N(this.z, f11, f12, f10, f4, i4);
        } else {
            f11 = f6;
            f12 = f9;
        }
        if ((j2 & 417) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.M(this.B, Float.valueOf(f4), Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Integer.valueOf(i5), Float.valueOf(f5));
        }
        if ((j2 & j6) != 0) {
            com.bumptech.glide.d.y0(this.C, str);
        }
        zVar = (z) this.w.b;
        if (zVar != null) {
            zVar.h();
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
            this.D = 256L;
        }
        C();
    }
}
