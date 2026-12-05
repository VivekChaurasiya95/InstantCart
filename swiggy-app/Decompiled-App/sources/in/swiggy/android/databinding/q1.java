package in.swiggy.android.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.maps.MapView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.apputils.DummyMapAddressConfiguration;
import in.swiggy.android.commonapp.databinding.j5;
import in.swiggy.android.commonsui.view.plainshimmer.PlainShimmerLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class q1 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z R;
    public static final SparseIntArray S;
    public final SwiggyTextView A;
    public final SwiggyTextView B;
    public final View C;
    public final CardView D;
    public final ImageView E;
    public final View F;
    public final MapView G;
    public final j5 H;
    public final SwiggyTextView I;
    public final SwiggyTextView J;
    public final ImageView K;
    public final DlsTextView L;
    public in.swiggy.android.feature.address.smartNudges.latLngCorrection.j M;
    public in.swiggy.android.feature.address.smartNudges.latLngCorrection.i N;
    public final CardView O;
    public final CardView P;
    public long Q;
    public final PlainShimmerLayout w;
    public final PlainShimmerLayout x;
    public final SwiggyTextView y;
    public final SwiggyTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(23);
        R = zVar;
        zVar.Q(0, new String[]{"map_search_layout"}, new int[]{17}, new int[]{in.swiggy.android.commonapp.i.map_search_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.fake_view_in_center, 18);
        sparseIntArray.put(in.swiggy.android.s.marker_image, 19);
        sparseIntArray.put(in.swiggy.android.s.inaccurate_gps_image, 20);
        sparseIntArray.put(in.swiggy.android.s.inaccurate_gps_text, 21);
        sparseIntArray.put(in.swiggy.android.s.bottom_sheet, 22);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 23, R, S);
        PlainShimmerLayout plainShimmerLayout = (PlainShimmerLayout) objArrX[15];
        PlainShimmerLayout plainShimmerLayout2 = (PlainShimmerLayout) objArrX[16];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[13];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[11];
        SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX[12];
        SwiggyTextView swiggyTextView4 = (SwiggyTextView) objArrX[14];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[18];
        CardView cardView = (CardView) objArrX[6];
        ImageView imageView = (ImageView) objArrX[2];
        View view3 = (View) objArrX[9];
        MapView mapView = (MapView) objArrX[3];
        j5 j5Var = (j5) objArrX[17];
        SwiggyTextView swiggyTextView5 = (SwiggyTextView) objArrX[5];
        SwiggyTextView swiggyTextView6 = (SwiggyTextView) objArrX[4];
        ImageView imageView2 = (ImageView) objArrX[8];
        DlsTextView dlsTextView = (DlsTextView) objArrX[10];
        this.w = plainShimmerLayout;
        this.x = plainShimmerLayout2;
        this.y = swiggyTextView;
        this.z = swiggyTextView2;
        this.A = swiggyTextView3;
        this.B = swiggyTextView4;
        this.C = view2;
        this.D = cardView;
        this.E = imageView;
        this.F = view3;
        this.G = mapView;
        this.H = j5Var;
        this.I = swiggyTextView5;
        this.J = swiggyTextView6;
        this.K = imageView2;
        this.L = dlsTextView;
        this.Q = -1L;
        plainShimmerLayout.setTag(null);
        plainShimmerLayout2.setTag(null);
        swiggyTextView.setTag(null);
        swiggyTextView2.setTag(null);
        swiggyTextView3.setTag(null);
        swiggyTextView4.setTag(null);
        constraintLayout.setTag(null);
        cardView.setTag(null);
        imageView.setTag(null);
        view3.setTag(null);
        mapView.setTag(null);
        if (j5Var != null) {
            j5Var.f10148k = this;
        }
        swiggyTextView5.setTag(null);
        swiggyTextView6.setTag(null);
        CardView cardView2 = (CardView) objArrX[1];
        this.O = cardView2;
        cardView2.setTag(null);
        CardView cardView3 = (CardView) objArrX[7];
        this.P = cardView3;
        cardView3.setTag(null);
        imageView2.setTag(null);
        dlsTextView.setTag(null);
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
                    this.Q |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 256;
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
        this.H.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.feature.address.smartNudges.latLngCorrection.i) obj);
            return true;
        }
        if (217 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.address.smartNudges.latLngCorrection.j) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.address.smartNudges.latLngCorrection.j jVar) {
        this.M = jVar;
        synchronized (this) {
            this.Q |= FileUtils.ONE_KB;
        }
        c(217);
        C();
    }

    public final void a0(in.swiggy.android.feature.address.smartNudges.latLngCorrection.i iVar) {
        this.N = iVar;
        synchronized (this) {
            this.Q |= 512;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0162  */
    /* JADX WARN: Code duplicated, block: B:103:0x0169  */
    /* JADX WARN: Code duplicated, block: B:107:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0174  */
    /* JADX WARN: Code duplicated, block: B:109:0x0177  */
    /* JADX WARN: Code duplicated, block: B:112:0x017f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0196  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:96:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0155  */
    /* JADX WARN: Code duplicated, block: B:99:0x015a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        float dimension;
        in.swiggy.android.feature.address.smartNudges.latLngCorrection.h hVar;
        in.swiggy.android.mvvm.viewmodels.address.a aVar;
        DummyMapAddressConfiguration dummyMapAddressConfiguration;
        in.swiggy.android.feature.address.smartNudges.latLngCorrection.h hVar2;
        boolean z;
        in.swiggy.android.feature.address.smartNudges.latLngCorrection.h hVar3;
        in.swiggy.android.feature.address.smartNudges.latLngCorrection.h hVar4;
        in.swiggy.android.feature.address.smartNudges.latLngCorrection.h hVar5;
        long j4;
        String str;
        String str2;
        int i2;
        String str3;
        boolean z2;
        float f2;
        boolean z3;
        String str4;
        String str5;
        String str6;
        boolean z4;
        String str7;
        long j5;
        int i3;
        boolean z5;
        long j6;
        String str8;
        String str9;
        String str10;
        ObservableField observableField;
        ObservableField observableField2;
        Resources resources;
        int i4;
        synchronized (this) {
            j2 = this.Q;
            j3 = 0;
            this.Q = 0L;
        }
        in.swiggy.android.feature.address.smartNudges.latLngCorrection.i iVar = this.N;
        in.swiggy.android.feature.address.smartNudges.latLngCorrection.j jVar = this.M;
        long j7 = 2568;
        long j8 = j2 & 2568;
        long j9 = 2560;
        if (j8 != 0) {
            if ((j2 & 2560) == 0 || iVar == null) {
                hVar = null;
                aVar = null;
                dummyMapAddressConfiguration = null;
                hVar2 = null;
                hVar3 = null;
                hVar4 = null;
                hVar5 = null;
            } else {
                hVar5 = iVar.u;
                hVar = iVar.w;
                aVar = iVar.A;
                dummyMapAddressConfiguration = iVar.z;
                hVar2 = iVar.y;
                hVar3 = iVar.v;
                hVar4 = iVar.x;
            }
            ObservableBoolean observableBoolean = iVar != null ? iVar.B : null;
            R(3, observableBoolean);
            boolean z6 = observableBoolean != null ? observableBoolean.b : false;
            if (j8 != 0) {
                j2 |= z6 ? 131072L : 65536L;
            }
            z = !z6;
            MapView mapView = this.G;
            if (z6) {
                resources = mapView.getResources();
                i4 = in.swiggy.android.commonsui.ui.g.dimen_160dp;
            } else {
                resources = mapView.getResources();
                i4 = in.swiggy.android.commonsui.ui.g.dimen_200dp;
            }
            dimension = resources.getDimension(i4);
        } else {
            j3 = 0;
            j7 = 2568;
            j9 = 2560;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            hVar = null;
            aVar = null;
            dummyMapAddressConfiguration = null;
            hVar2 = null;
            z = false;
            hVar3 = null;
            hVar4 = null;
            hVar5 = null;
        }
        if ((j2 & 3574) != j3) {
            if ((j2 & 3074) == j3) {
                str6 = null;
            } else {
                ObservableField observableField3 = jVar != null ? jVar.b : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    str6 = (String) observableField3.e();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & 3076) == j3) {
                z4 = false;
            } else {
                ObservableBoolean observableBoolean2 = jVar != null ? jVar.f47723e : null;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                } else {
                    z4 = false;
                }
            }
            long j10 = j2;
            if ((j2 & 3088) == j3) {
                str7 = null;
            } else {
                ObservableField observableField4 = jVar != null ? jVar.f47724f : null;
                R(4, observableField4);
                if (observableField4 != null) {
                    str7 = (String) observableField4.e();
                } else {
                    str7 = null;
                }
            }
            long j11 = j10 & 3104;
            if (j11 != j3) {
                ObservableBoolean observableBoolean3 = jVar != null ? jVar.f47720a : null;
                R(5, observableBoolean3);
                boolean z7 = observableBoolean3 != null ? observableBoolean3.b : false;
                if (j11 != j3) {
                    j10 |= z7 ? 40960L : 20480L;
                }
                float f3 = z7 ? 0.3f : 1.0f;
                i3 = z7 ? 4 : 0;
                f2 = f3;
                long j12 = j10;
                z5 = z7;
                j5 = j12;
            } else {
                j5 = j10;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                i3 = 0;
                z5 = false;
            }
            if ((j5 & 3136) != j3) {
                j6 = j5;
                ObservableField observableField5 = jVar != null ? jVar.f47725g : null;
                R(6, observableField5);
                str8 = observableField5 != null ? (String) observableField5.e() : null;
                if ((j6 & 3200) != j3) {
                    if (jVar != null) {
                        observableField2 = jVar.f47722d;
                    } else {
                        observableField2 = null;
                    }
                    str9 = str8;
                    R(7, observableField2);
                    str10 = observableField2 != null ? (String) observableField2.e() : null;
                    if ((j6 & 3328) == j3) {
                        str2 = str6;
                        i2 = i3;
                        str5 = str7;
                        str4 = str9;
                        str3 = str10;
                        z3 = z4;
                        z2 = z5;
                        j4 = j6;
                        str = null;
                    } else {
                        if (jVar != null) {
                            observableField = jVar.f47721c;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            String str11 = str6;
                            str3 = str10;
                            str = (String) observableField.e();
                            str2 = str11;
                            i2 = i3;
                            str5 = str7;
                            str4 = str9;
                            z3 = z4;
                            z2 = z5;
                            j4 = j6;
                        } else {
                            str2 = str6;
                            i2 = i3;
                            str5 = str7;
                            str4 = str9;
                            str3 = str10;
                            z3 = z4;
                            z2 = z5;
                            j4 = j6;
                            str = null;
                        }
                    }
                } else {
                    str9 = str8;
                }
                if ((j6 & 3328) == j3) {
                    str2 = str6;
                    i2 = i3;
                    str5 = str7;
                    str4 = str9;
                    str3 = str10;
                    z3 = z4;
                    z2 = z5;
                    j4 = j6;
                    str = null;
                } else {
                    if (jVar != null) {
                        observableField = jVar.f47721c;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        String str12 = str6;
                        str3 = str10;
                        str = (String) observableField.e();
                        str2 = str12;
                        i2 = i3;
                        str5 = str7;
                        str4 = str9;
                        z3 = z4;
                        z2 = z5;
                        j4 = j6;
                    } else {
                        str2 = str6;
                        i2 = i3;
                        str5 = str7;
                        str4 = str9;
                        str3 = str10;
                        z3 = z4;
                        z2 = z5;
                        j4 = j6;
                        str = null;
                    }
                }
            } else {
                j6 = j5;
            }
            if ((j6 & 3200) != j3) {
                if (jVar != null) {
                    observableField2 = jVar.f47722d;
                } else {
                    observableField2 = null;
                }
                str9 = str8;
                R(7, observableField2);
                if (observableField2 != null) {
                }
                if ((j6 & 3328) == j3) {
                    str2 = str6;
                    i2 = i3;
                    str5 = str7;
                    str4 = str9;
                    str3 = str10;
                    z3 = z4;
                    z2 = z5;
                    j4 = j6;
                    str = null;
                } else {
                    if (jVar != null) {
                        observableField = jVar.f47721c;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        String str13 = str6;
                        str3 = str10;
                        str = (String) observableField.e();
                        str2 = str13;
                        i2 = i3;
                        str5 = str7;
                        str4 = str9;
                        z3 = z4;
                        z2 = z5;
                        j4 = j6;
                    } else {
                        str2 = str6;
                        i2 = i3;
                        str5 = str7;
                        str4 = str9;
                        str3 = str10;
                        z3 = z4;
                        z2 = z5;
                        j4 = j6;
                        str = null;
                    }
                }
            } else {
                str9 = str8;
            }
            if ((j6 & 3328) == j3) {
                str2 = str6;
                i2 = i3;
                str5 = str7;
                str4 = str9;
                str3 = str10;
                z3 = z4;
                z2 = z5;
                j4 = j6;
                str = null;
            } else {
                if (jVar != null) {
                    observableField = jVar.f47721c;
                } else {
                    observableField = null;
                }
                R(8, observableField);
                if (observableField != null) {
                    String str14 = str6;
                    str3 = str10;
                    str = (String) observableField.e();
                    str2 = str14;
                    i2 = i3;
                    str5 = str7;
                    str4 = str9;
                    z3 = z4;
                    z2 = z5;
                    j4 = j6;
                } else {
                    str2 = str6;
                    i2 = i3;
                    str5 = str7;
                    str4 = str9;
                    str3 = str10;
                    z3 = z4;
                    z2 = z5;
                    j4 = j6;
                    str = null;
                }
            }
        } else {
            j4 = j2;
            str = null;
            str2 = null;
            i2 = 0;
            str3 = null;
            z2 = false;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z3 = false;
            str4 = null;
            str5 = null;
        }
        if ((j4 & 3104) != j3) {
            com.facebook.appevents.c.z0(this.w, z2);
            com.facebook.appevents.c.z0(this.x, z2);
            kotlin.jvm.internal.m.d(this.y, i2);
            kotlin.jvm.internal.m.d(this.z, i2);
            kotlin.jvm.internal.m.d(this.A, i2);
            this.B.setAlpha(f2);
            in.swiggy.android.discovery.services.b0.X(this.F, z2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        }
        if ((j4 & 3200) != j3) {
            com.bumptech.glide.d.y0(this.y, str3);
        }
        if ((j4 & 3328) != j3) {
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j4 & j9) != j3) {
            com.facebook.appevents.c.o0(this.A, hVar);
            com.facebook.appevents.c.o0(this.B, hVar3);
            com.facebook.appevents.c.o0(this.D, hVar2);
            this.H.a0(aVar);
            this.H.Z(dummyMapAddressConfiguration);
            com.facebook.appevents.c.o0(this.O, hVar5);
            com.facebook.appevents.c.o0(this.P, hVar4);
        }
        if ((j4 & 2048) != j3) {
            SwiggyTextView swiggyTextView = this.A;
            com.facebook.appevents.c.W(swiggyTextView, swiggyTextView.getResources().getString(in.swiggy.android.w.action_change_content_description), this.A.getResources().getString(in.swiggy.android.w.accessibility_role_button), null, null, null);
            SwiggyTextView swiggyTextView2 = this.B;
            com.facebook.appevents.c.W(swiggyTextView2, null, swiggyTextView2.getResources().getString(in.swiggy.android.w.accessibility_role_button), null, null, null);
            ImageView imageView = this.E;
            com.facebook.appevents.c.W(imageView, null, imageView.getResources().getString(in.swiggy.android.w.accessibility_role_button), null, null, null);
            ImageView imageView2 = this.K;
            com.facebook.appevents.c.W(imageView2, null, imageView2.getResources().getString(in.swiggy.android.w.accessibility_role_button), null, null, null);
        }
        if ((j4 & 3074) != j3) {
            com.bumptech.glide.d.y0(this.B, str2);
        }
        if ((j4 & 3076) != j3) {
            CardView cardView = this.D;
            if (z3) {
                com.swiggy.gandalf.widgets.v2.h.g(cardView.animate().alpha(1.0f).translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L)).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(cardView, 22)).start();
            } else {
                com.swiggy.gandalf.widgets.v2.h.g(cardView.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationX(400.0f).setDuration(300L)).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(cardView, 23)).start();
            }
        }
        if ((j4 & j7) != j3) {
            kotlin.jvm.internal.m.e0(this.G, dimension);
            boolean z8 = z;
            com.facebook.appevents.c.z0(this.O, z8);
            com.facebook.appevents.c.z0(this.L, z8);
        }
        if ((j4 & 3136) != j3) {
            com.bumptech.glide.d.y0(this.I, str4);
        }
        if ((j4 & 3088) != j3) {
            com.bumptech.glide.d.y0(this.J, str5);
        }
        this.H.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.Q != 0) {
                    return true;
                }
                return this.H.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.Q = 2048L;
        }
        this.H.t();
        C();
    }
}
