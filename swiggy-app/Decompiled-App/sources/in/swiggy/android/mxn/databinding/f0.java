package in.swiggy.android.mxn.databinding;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.ScaleTypeEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridGyroConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 extends androidx.databinding.z {
    public static final SparseIntArray G;
    public final AppCompatImageView A;
    public final androidx.compose.runtime.internal.b B;
    public final View C;
    public in.swiggy.android.mxn.grid.viewmodels.k D;
    public final FrameLayout E;
    public long F;
    public final View w;
    public final MaterialCardView x;
    public final androidx.compose.runtime.internal.b y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.overlay, 5);
        sparseIntArray.put(in.swiggy.android.mxn.k.gradientOverlay, 6);
        sparseIntArray.put(in.swiggy.android.mxn.k.countdown_timer_stub, 7);
    }

    public f0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, G);
        View view2 = (View) objArrX[4];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[7]);
        View view3 = (View) objArrX[6];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]);
        View view4 = (View) objArrX[3];
        super(5, view, gVar);
        this.w = view2;
        this.x = materialCardView;
        this.y = bVar;
        this.z = view3;
        this.A = appCompatImageView;
        this.B = bVar2;
        this.C = view4;
        this.F = -1L;
        view2.setTag(null);
        materialCardView.setTag(null);
        bVar.f6555e = this;
        appCompatImageView.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        this.E = frameLayout;
        frameLayout.setTag(null);
        bVar2.f6555e = this;
        view4.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 8;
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
            this.F |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.grid.viewmodels.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.grid.viewmodels.k kVar) {
        this.D = kVar;
        synchronized (this) {
            this.F |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0152  */
    /* JADX WARN: Code duplicated, block: B:51:0x0156  */
    /* JADX WARN: Code duplicated, block: B:54:0x015d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0160  */
    /* JADX WARN: Code duplicated, block: B:58:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0169  */
    /* JADX WARN: Code duplicated, block: B:61:0x016f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0176  */
    /* JADX WARN: Code duplicated, block: B:65:0x017d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0186 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0188  */
    /* JADX WARN: Code duplicated, block: B:72:0x018e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0195  */
    /* JADX WARN: Code duplicated, block: B:76:0x0198  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e2  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        com.google.android.material.shape.o oVar;
        int i2;
        int iIntValue;
        int i3;
        int i4;
        Drawable drawable;
        LayerDrawable layerDrawable;
        String str;
        GridGyroConfig gridGyroConfig;
        String str2;
        in.swiggy.dls.componentkit.scenes.datamodel.h hVar;
        int i5;
        int i6;
        boolean z;
        ScaleTypeEntity scaleTypeEntity;
        int i7;
        boolean z2;
        String str3;
        String str4;
        ThemeType themeType;
        String str5;
        in.swiggy.android.mxn.grid.viewmodels.i iVar;
        boolean z3;
        boolean z4;
        String str6;
        LayerDrawable layerDrawable2;
        ImageView.ScaleType scaleType;
        String link;
        boolean z5;
        ThemeType themeType2;
        int i8;
        String str7;
        boolean z6;
        String str8;
        int i9;
        boolean z7;
        boolean z8;
        LayerDrawable layerDrawable3;
        int i10;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableField observableField2;
        ObservableBoolean observableBoolean;
        GridImageItem gridImageItem;
        String lowerCase;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.k kVar = this.D;
        if ((127 & j2) != 0) {
            if ((j2 & 96) != 0) {
                if (kVar != null) {
                    GridImageItem gridImageItem2 = kVar.f59648k;
                    drawable = (Drawable) kVar.d2.getF87262a();
                    j4 = 104;
                    iIntValue = ((Number) kVar.Y1.getF87262a()).intValue();
                    iVar = kVar.Z;
                    j5 = 100;
                    z5 = kVar.W;
                    str5 = kVar.T;
                    j6 = 98;
                    themeType2 = kVar.Y;
                    int iIntValue2 = ((Number) kVar.X1.getF87262a()).intValue();
                    String str9 = (String) kVar.a2.getF87262a();
                    if (str9 == null || StringsKt.T(str9)) {
                        i3 = 4;
                    } else {
                        String str10 = (String) kVar.a2.getF87262a();
                        if (str10 != null) {
                            lowerCase = str10.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        } else {
                            lowerCase = null;
                        }
                        if (Intrinsics.e(lowerCase, "na")) {
                            i3 = 4;
                        } else {
                            i3 = 1;
                        }
                    }
                    hVar = (in.swiggy.dls.componentkit.scenes.datamodel.h) kVar.Z1.getF87262a();
                    ScaleTypeEntity scaleTypeEntity2 = kVar.c0;
                    int i11 = kVar.p;
                    i8 = kVar.o;
                    str7 = (String) kVar.c2.getF87262a();
                    str2 = kVar.U;
                    z6 = kVar.X;
                    gridGyroConfig = kVar.I;
                    str8 = kVar.S;
                    z4 = kVar.y;
                    oVar = (com.google.android.material.shape.o) kVar.W1.getF87262a();
                    str3 = (String) kVar.a2.getF87262a();
                    gridImageItem = gridImageItem2;
                    i6 = i11;
                    scaleTypeEntity = scaleTypeEntity2;
                    i4 = iIntValue2;
                } else {
                    j4 = 104;
                    j5 = 100;
                    j6 = 98;
                    gridImageItem = null;
                    str3 = null;
                    i4 = 0;
                    scaleTypeEntity = null;
                    drawable = null;
                    i3 = 0;
                    iIntValue = 0;
                    iVar = null;
                    hVar = null;
                    z5 = false;
                    str5 = null;
                    themeType2 = null;
                    i6 = 0;
                    i8 = 0;
                    str7 = null;
                    str2 = null;
                    z6 = false;
                    gridGyroConfig = null;
                    str8 = null;
                    z4 = false;
                    oVar = null;
                }
                CTA action = gridImageItem != null ? gridImageItem.getAction() : null;
                link = action != null ? action.getLink() : null;
            } else {
                j4 = 104;
                j5 = 100;
                j6 = 98;
                link = null;
                str3 = null;
                i4 = 0;
                scaleTypeEntity = null;
                drawable = null;
                i3 = 0;
                iIntValue = 0;
                iVar = null;
                hVar = null;
                z5 = false;
                str5 = null;
                themeType2 = null;
                i6 = 0;
                i8 = 0;
                str7 = null;
                str2 = null;
                z6 = false;
                gridGyroConfig = null;
                str8 = null;
                z4 = false;
                oVar = null;
            }
            if ((j2 & 97) != 0) {
                str6 = link;
                ObservableInt observableInt2 = kVar != null ? kVar.y1 : null;
                j3 = j2;
                R(0, observableInt2);
                i9 = observableInt2 != null ? observableInt2.b : 0;
                if ((j3 & j6) == 0) {
                    z7 = false;
                } else {
                    if (kVar != null) {
                        observableBoolean = kVar.V1;
                    } else {
                        observableBoolean = null;
                    }
                    R(1, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                }
                if ((j3 & j5) != 0) {
                    if (kVar != null) {
                        observableField2 = kVar.C1;
                    } else {
                        observableField2 = null;
                    }
                    z8 = z7;
                    R(2, observableField2);
                    layerDrawable3 = observableField2 != null ? (LayerDrawable) observableField2.e() : null;
                    if ((j3 & j4) != 0) {
                        if (kVar != null) {
                            observableInt = kVar.A1;
                        } else {
                            observableInt = null;
                        }
                        layerDrawable2 = layerDrawable3;
                        R(3, observableInt);
                        i2 = observableInt != null ? observableInt.b : 0;
                        if ((j3 & 112) != 0) {
                            if (kVar != null) {
                                observableField = kVar.T1;
                            } else {
                                observableField = null;
                            }
                            i10 = i9;
                            R(4, observableField);
                            if (observableField != null) {
                                str = str7;
                                str4 = str8;
                                layerDrawable = (LayerDrawable) observableField.e();
                                i7 = i10;
                            }
                            z3 = z6;
                            themeType = themeType2;
                            z = z5;
                            i5 = i8;
                            z2 = z8;
                        } else {
                            i10 = i9;
                        }
                        str = str7;
                        str4 = str8;
                        layerDrawable = null;
                        i7 = i10;
                        z3 = z6;
                        themeType = themeType2;
                        z = z5;
                        i5 = i8;
                        z2 = z8;
                    } else {
                        layerDrawable2 = layerDrawable3;
                    }
                    if ((j3 & 112) != 0) {
                        if (kVar != null) {
                            observableField = kVar.T1;
                        } else {
                            observableField = null;
                        }
                        i10 = i9;
                        R(4, observableField);
                        if (observableField != null) {
                            str = str7;
                            str4 = str8;
                            layerDrawable = (LayerDrawable) observableField.e();
                            i7 = i10;
                        }
                        z3 = z6;
                        themeType = themeType2;
                        z = z5;
                        i5 = i8;
                        z2 = z8;
                    } else {
                        i10 = i9;
                    }
                    str = str7;
                    str4 = str8;
                    layerDrawable = null;
                    i7 = i10;
                    z3 = z6;
                    themeType = themeType2;
                    z = z5;
                    i5 = i8;
                    z2 = z8;
                } else {
                    z8 = z7;
                }
                if ((j3 & j4) != 0) {
                    if (kVar != null) {
                        observableInt = kVar.A1;
                    } else {
                        observableInt = null;
                    }
                    layerDrawable2 = layerDrawable3;
                    R(3, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & 112) != 0) {
                        if (kVar != null) {
                            observableField = kVar.T1;
                        } else {
                            observableField = null;
                        }
                        i10 = i9;
                        R(4, observableField);
                        if (observableField != null) {
                            str = str7;
                            str4 = str8;
                            layerDrawable = (LayerDrawable) observableField.e();
                            i7 = i10;
                        }
                        z3 = z6;
                        themeType = themeType2;
                        z = z5;
                        i5 = i8;
                        z2 = z8;
                    } else {
                        i10 = i9;
                    }
                    str = str7;
                    str4 = str8;
                    layerDrawable = null;
                    i7 = i10;
                    z3 = z6;
                    themeType = themeType2;
                    z = z5;
                    i5 = i8;
                    z2 = z8;
                } else {
                    layerDrawable2 = layerDrawable3;
                }
                if ((j3 & 112) != 0) {
                    if (kVar != null) {
                        observableField = kVar.T1;
                    } else {
                        observableField = null;
                    }
                    i10 = i9;
                    R(4, observableField);
                    if (observableField != null) {
                        str = str7;
                        str4 = str8;
                        layerDrawable = (LayerDrawable) observableField.e();
                        i7 = i10;
                    }
                    z3 = z6;
                    themeType = themeType2;
                    z = z5;
                    i5 = i8;
                    z2 = z8;
                } else {
                    i10 = i9;
                }
                str = str7;
                str4 = str8;
                layerDrawable = null;
                i7 = i10;
                z3 = z6;
                themeType = themeType2;
                z = z5;
                i5 = i8;
                z2 = z8;
            } else {
                str6 = link;
                j3 = j2;
            }
            if ((j3 & j6) == 0) {
                z7 = false;
            } else {
                if (kVar != null) {
                    observableBoolean = kVar.V1;
                } else {
                    observableBoolean = null;
                }
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z7 = observableBoolean.b;
                } else {
                    z7 = false;
                }
            }
            if ((j3 & j5) != 0) {
                if (kVar != null) {
                    observableField2 = kVar.C1;
                } else {
                    observableField2 = null;
                }
                z8 = z7;
                R(2, observableField2);
                if (observableField2 != null) {
                }
                if ((j3 & j4) != 0) {
                    if (kVar != null) {
                        observableInt = kVar.A1;
                    } else {
                        observableInt = null;
                    }
                    layerDrawable2 = layerDrawable3;
                    R(3, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & 112) != 0) {
                        if (kVar != null) {
                            observableField = kVar.T1;
                        } else {
                            observableField = null;
                        }
                        i10 = i9;
                        R(4, observableField);
                        if (observableField != null) {
                            str = str7;
                            str4 = str8;
                            layerDrawable = (LayerDrawable) observableField.e();
                            i7 = i10;
                        }
                        z3 = z6;
                        themeType = themeType2;
                        z = z5;
                        i5 = i8;
                        z2 = z8;
                    } else {
                        i10 = i9;
                    }
                    str = str7;
                    str4 = str8;
                    layerDrawable = null;
                    i7 = i10;
                    z3 = z6;
                    themeType = themeType2;
                    z = z5;
                    i5 = i8;
                    z2 = z8;
                } else {
                    layerDrawable2 = layerDrawable3;
                }
                if ((j3 & 112) != 0) {
                    if (kVar != null) {
                        observableField = kVar.T1;
                    } else {
                        observableField = null;
                    }
                    i10 = i9;
                    R(4, observableField);
                    if (observableField != null) {
                        str = str7;
                        str4 = str8;
                        layerDrawable = (LayerDrawable) observableField.e();
                        i7 = i10;
                    }
                    z3 = z6;
                    themeType = themeType2;
                    z = z5;
                    i5 = i8;
                    z2 = z8;
                } else {
                    i10 = i9;
                }
                str = str7;
                str4 = str8;
                layerDrawable = null;
                i7 = i10;
                z3 = z6;
                themeType = themeType2;
                z = z5;
                i5 = i8;
                z2 = z8;
            } else {
                z8 = z7;
            }
            if ((j3 & j4) != 0) {
                if (kVar != null) {
                    observableInt = kVar.A1;
                } else {
                    observableInt = null;
                }
                layerDrawable2 = layerDrawable3;
                R(3, observableInt);
                if (observableInt != null) {
                }
                if ((j3 & 112) != 0) {
                    if (kVar != null) {
                        observableField = kVar.T1;
                    } else {
                        observableField = null;
                    }
                    i10 = i9;
                    R(4, observableField);
                    if (observableField != null) {
                        str = str7;
                        str4 = str8;
                        layerDrawable = (LayerDrawable) observableField.e();
                        i7 = i10;
                    }
                    z3 = z6;
                    themeType = themeType2;
                    z = z5;
                    i5 = i8;
                    z2 = z8;
                } else {
                    i10 = i9;
                }
                str = str7;
                str4 = str8;
                layerDrawable = null;
                i7 = i10;
                z3 = z6;
                themeType = themeType2;
                z = z5;
                i5 = i8;
                z2 = z8;
            } else {
                layerDrawable2 = layerDrawable3;
            }
            if ((j3 & 112) != 0) {
                if (kVar != null) {
                    observableField = kVar.T1;
                } else {
                    observableField = null;
                }
                i10 = i9;
                R(4, observableField);
                if (observableField != null) {
                    str = str7;
                    str4 = str8;
                    layerDrawable = (LayerDrawable) observableField.e();
                    i7 = i10;
                }
                z3 = z6;
                themeType = themeType2;
                z = z5;
                i5 = i8;
                z2 = z8;
            } else {
                i10 = i9;
            }
            str = str7;
            str4 = str8;
            layerDrawable = null;
            i7 = i10;
            z3 = z6;
            themeType = themeType2;
            z = z5;
            i5 = i8;
            z2 = z8;
        } else {
            j3 = j2;
            j4 = 104;
            j5 = 100;
            j6 = 98;
            oVar = null;
            i2 = 0;
            iIntValue = 0;
            i3 = 0;
            i4 = 0;
            drawable = null;
            layerDrawable = null;
            str = null;
            gridGyroConfig = null;
            str2 = null;
            hVar = null;
            i5 = 0;
            i6 = 0;
            z = false;
            scaleTypeEntity = null;
            i7 = 0;
            z2 = false;
            str3 = null;
            str4 = null;
            themeType = null;
            str5 = null;
            iVar = null;
            z3 = false;
            z4 = false;
            str6 = null;
            layerDrawable2 = null;
        }
        if ((j3 & 112) != 0) {
            in.swiggy.android.mxn.bindingadapters.c0.h(this.w, layerDrawable);
        }
        if ((j3 & j4) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.l(this.w, i2);
        }
        if ((j3 & 96) != 0) {
            if (androidx.databinding.z.p >= 16) {
                this.x.setImportantForAccessibility(i3);
            }
            this.x.setShapeAppearanceModel(oVar);
            this.x.setStrokeColor(i4);
            in.swiggy.android.swiggylynx.utils.f.M(this.x, iIntValue);
            in.swiggy.android.mxn.bindingadapters.c0.i(this.x, hVar);
            in.swiggy.android.mxn.bindingadapters.w.e(this.x, gridGyroConfig);
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.A, i5);
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.A, i6);
            AppCompatImageView appCompatImageView = this.A;
            int i12 = scaleTypeEntity == null ? -1 : in.swiggy.android.mxn.bindingadapters.b0.f58298a[scaleTypeEntity.ordinal()];
            if (i12 == 1) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else if (i12 != 2) {
                scaleType = (i12 == 3 || i12 != 4) ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.CENTER_INSIDE;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            if (appCompatImageView != null) {
                appCompatImageView.setScaleType(scaleType);
            }
            AppCompatImageView appCompatImageView2 = this.A;
            appCompatImageView2.getClass();
            if (str6 != null) {
                try {
                    if (Intrinsics.e(Uri.parse(str6).getQueryParameter("is_external"), "true")) {
                        androidx.core.view.x0.o(appCompatImageView2, new androidx.core.widget.f(5));
                    }
                } catch (Exception unused) {
                }
            }
            AppCompatImageView appCompatImageView3 = this.A;
            float f2 = i5;
            float f3 = i6;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_LOW;
            try {
                in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(appCompatImageView3.getContext());
                androidx.appcompat.widget.a aVar = new androidx.appcompat.widget.a(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, true);
                if (TextUtils.isEmpty(str)) {
                    ((com.bumptech.glide.l) eVar.q(drawable).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).a(((com.bumptech.glide.request.g) ((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().g(com.bumptech.glide.load.engine.o.f15274c)).u((int) f2, (int) f3)).c()).P(appCompatImageView3);
                } else {
                    com.bumptech.glide.l lVarR = ((com.bumptech.glide.l) eVar.t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new in.swiggy.android.commonsui.bindingadapters.r(appCompatImageView3.getContext(), 0, str));
                    if (z4) {
                        com.bumptech.glide.load.resource.drawable.d dVar = new com.bumptech.glide.load.resource.drawable.d();
                        dVar.f15532a = aVar;
                        lVarR = (com.bumptech.glide.l) ((com.bumptech.glide.l) lVarR.d0(dVar).u((int) f2, (int) f3)).c();
                    }
                    lVarR.a(new in.swiggy.android.commonsui.glide.b().w(drawable)).P(appCompatImageView3);
                }
            } catch (Throwable th) {
                in.swiggy.android.commons.utils.w.l("l", th);
            }
            in.swiggy.android.mxn.bindingadapters.c0.d(this.E, kVar);
            if (!this.B.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z);
            }
            if (this.B.m()) {
                ((androidx.databinding.z) this.B.b).N(38, str2);
            }
            if (this.B.m()) {
                ((androidx.databinding.z) this.B.b).N(140, iVar);
            }
            if (this.B.m()) {
                ((androidx.databinding.z) this.B.b).N(141, str5);
            }
            if (this.B.m()) {
                ((androidx.databinding.z) this.B.b).N(195, Boolean.valueOf(z3));
            }
            if (this.B.m()) {
                ((androidx.databinding.z) this.B.b).N(MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, themeType);
            }
            if (this.B.m()) {
                ((androidx.databinding.z) this.B.b).N(142, str4);
            }
            if (androidx.databinding.z.p >= 4) {
                this.A.setContentDescription(str3);
            }
        }
        if ((j3 & j6) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.h(this.x, z2);
        }
        if ((j3 & j5) != 0) {
            in.swiggy.android.mxn.bindingadapters.c0.h(this.C, layerDrawable2);
        }
        if ((j3 & 97) != 0) {
            com.facebook.appevents.c.k0(this.C, i7);
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.y.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.B.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 64L;
        }
        C();
    }
}
