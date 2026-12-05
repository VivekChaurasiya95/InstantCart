package in.swiggy.android.foodcartcommons.databinding;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.camera2.internal.w1;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.k2;
import androidx.core.view.m0;
import androidx.core.view.o0;
import androidx.core.view.p0;
import androidx.core.view.x;
import androidx.core.view.x0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import java.util.WeakHashMap;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.n;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends z {
    public static final SparseIntArray E;
    public k0 A;
    public final CroutonView B;
    public k0 C;
    public long D;
    public final ConstraintLayout w;
    public final FrameLayout x;
    public final androidx.compose.runtime.internal.b y;
    public final androidx.compose.runtime.internal.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.foodcartcommons.c.multi_cart_expanded_crouton_stub, 3);
        sparseIntArray.put(in.swiggy.android.foodcartcommons.c.multi_cart_expanded_crouton_dark_stub, 4);
    }

    public h(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 5, null, E);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        super(4, view, gVar);
        this.w = constraintLayout;
        this.x = frameLayout;
        this.y = bVar;
        this.z = bVar2;
        this.D = -1L;
        constraintLayout.setTag(null);
        CroutonView croutonView = (CroutonView) objArrX[2];
        this.B = croutonView;
        croutonView.setTag(null);
        frameLayout.setTag(null);
        bVar.f6555e = this;
        bVar2.f6555e = this;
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
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (k0) obj;
        synchronized (this) {
            this.D |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x01fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:151:0x0209 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x020b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0213  */
    /* JADX WARN: Code duplicated, block: B:158:0x021d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0225 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x0227  */
    /* JADX WARN: Code duplicated, block: B:165:0x022f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0238  */
    /* JADX WARN: Code duplicated, block: B:168:0x023b  */
    /* JADX WARN: Code duplicated, block: B:171:0x0244 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x0246  */
    /* JADX WARN: Code duplicated, block: B:173:0x0249  */
    /* JADX WARN: Code duplicated, block: B:175:0x024c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x024e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0254  */
    /* JADX WARN: Code duplicated, block: B:181:0x025e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0260  */
    /* JADX WARN: Code duplicated, block: B:183:0x0262  */
    /* JADX WARN: Code duplicated, block: B:185:0x0269  */
    /* JADX WARN: Code duplicated, block: B:186:0x026c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0274 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x0276  */
    /* JADX WARN: Code duplicated, block: B:191:0x0279  */
    /* JADX WARN: Code duplicated, block: B:193:0x027d  */
    /* JADX WARN: Code duplicated, block: B:194:0x027f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0282 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x0284  */
    /* JADX WARN: Code duplicated, block: B:199:0x028a  */
    /* JADX WARN: Code duplicated, block: B:202:0x0294 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x0296  */
    /* JADX WARN: Code duplicated, block: B:205:0x029b  */
    /* JADX WARN: Code duplicated, block: B:207:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:208:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:210:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:211:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:216:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:219:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:222:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:229:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:230:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:233:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:234:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:237:0x030b  */
    /* JADX WARN: Code duplicated, block: B:240:0x031c  */
    /* JADX WARN: Code duplicated, block: B:243:0x032b  */
    /* JADX WARN: Code duplicated, block: B:244:0x0331  */
    /* JADX WARN: Code duplicated, block: B:247:0x033b  */
    /* JADX WARN: Code duplicated, block: B:250:0x0346  */
    /* JADX WARN: Code duplicated, block: B:252:0x0357  */
    /* JADX WARN: Code duplicated, block: B:255:0x035f  */
    /* JADX WARN: Code duplicated, block: B:258:0x036f  */
    /* JADX WARN: Code duplicated, block: B:260:0x0381  */
    /* JADX WARN: Code duplicated, block: B:261:0x0384 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:262:0x0386  */
    /* JADX WARN: Code duplicated, block: B:263:0x0389  */
    /* JADX WARN: Code duplicated, block: B:266:0x0396  */
    /* JADX WARN: Code duplicated, block: B:269:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:271:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:274:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:276:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:279:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:282:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:289:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        long j3;
        long j4;
        long j5;
        long j6;
        boolean z2;
        boolean z3;
        final boolean z4;
        boolean z5;
        final boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar;
        ObservableField observableField2;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar2;
        boolean z11;
        int i2;
        long j7;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar3;
        boolean z12;
        int i3;
        int i4;
        boolean z13;
        long j8;
        int i5;
        long j9;
        long j10;
        long j11;
        z zVar;
        z zVar2;
        Context context;
        int i6;
        CroutonView croutonView;
        final ConstraintLayout constraintLayout;
        k0 k0Var;
        final FrameLayout frameLayout;
        k2 k2VarA;
        LifecycleOwner lifecycleOwner;
        boolean z14;
        boolean z15;
        long j12;
        long j13;
        boolean z16;
        int i7;
        long j14;
        Resources resources;
        int i8;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        final k0 k0Var2 = this.A;
        long j15 = 63 & j2;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar4 = null;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j15 != 0) {
            if ((j2 & 49) != 0) {
                observableBoolean = k0Var2 != null ? k0Var2.f49390h : null;
                R(0, observableBoolean);
                j3 = 2048;
                z2 = observableBoolean != null ? observableBoolean.b : false;
                z3 = !z2;
            } else {
                j3 = 2048;
                z2 = false;
                z3 = false;
                observableBoolean = null;
            }
            long j16 = j2 & 48;
            j4 = 131072;
            if (j16 != 0) {
                if (k0Var2 != null) {
                    z4 = k0Var2.f49388f;
                    z5 = k0Var2.f49387e;
                    j5 = 32768;
                    z6 = k0Var2.f49389g;
                } else {
                    j5 = 32768;
                    z4 = false;
                    z5 = false;
                    z6 = false;
                }
                if (j16 != 0) {
                    j2 = z5 ? j2 | 8388608 : j2 | 4194304;
                }
                FrameLayout frameLayout2 = this.x;
                if (z5) {
                    resources = frameLayout2.getResources();
                    j6 = 62;
                    i8 = in.swiggy.android.commonsui.ui.g.dimen_1dp;
                } else {
                    j6 = 62;
                    resources = frameLayout2.getResources();
                    i8 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                }
                dimension = resources.getDimension(i8);
            } else {
                j5 = 32768;
                j6 = 62;
                z4 = false;
                z5 = false;
                z6 = false;
            }
            ObservableBoolean observableBoolean2 = k0Var2 != null ? k0Var2.L : null;
            R(1, observableBoolean2);
            z7 = observableBoolean2 != null ? observableBoolean2.b : false;
            if ((j2 & 51) != 0) {
                j2 = z7 ? j2 | 512 : j2 | 256;
            }
            long j17 = j2 & j6;
            if (j17 != 0) {
                z8 = !z7;
                if (j17 != 0) {
                    j2 = !z7 ? j2 | j5 : j2 | 16384;
                }
            } else {
                z8 = false;
            }
            long j18 = j2 & 60;
            z = true;
            if (j18 != 0) {
                observableField = k0Var2 != null ? k0Var2.M : null;
                R(2, observableField);
                iVar = observableField != null ? (in.swiggy.dls.componentkit.basecrouton.models.i) observableField.e() : null;
                z9 = iVar == null;
                z10 = iVar != null;
                if (j18 != 0) {
                    j2 = z9 ? j2 | 131072 : j2 | 65536;
                }
                if ((j2 & 32828) != 0) {
                    j2 = z10 ? j2 | j3 : j2 | FileUtils.ONE_KB;
                }
            } else {
                z9 = false;
                z10 = false;
                observableField = null;
                iVar = null;
            }
        } else {
            z = true;
            j3 = 2048;
            j4 = 131072;
            j5 = 32768;
            j6 = 62;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
            z10 = false;
            observableField = null;
            observableBoolean = null;
            iVar = null;
        }
        float f2 = dimension;
        if ((j2 & 229888) != 0) {
            if ((j2 & 512) != 0) {
                if (k0Var2 != null) {
                    z5 = k0Var2.f49387e;
                }
                if ((j2 & 48) != 0) {
                    j2 = z5 ? j2 | 8388608 : j2 | 4194304;
                }
                z11 = !z5;
            } else {
                z11 = false;
            }
            if ((j2 & 98304) != 0) {
                if (k0Var2 != null) {
                    observableField = k0Var2.M;
                }
                R(2, observableField);
                if (observableField != null) {
                    iVar = (in.swiggy.dls.componentkit.basecrouton.models.i) observableField.e();
                }
                if ((j2 & j5) != 0) {
                    z10 = iVar != null ? z : false;
                    if ((j2 & 32828) != 0) {
                        j2 = z10 ? j2 | j3 : j2 | FileUtils.ONE_KB;
                    }
                }
            }
            if ((j2 & j4) != 0) {
                observableField2 = k0Var2 != null ? k0Var2.N : null;
                R(3, observableField2);
                iVar2 = observableField2 != null ? (in.swiggy.dls.componentkit.basecrouton.models.i) observableField2.e() : null;
            } else {
                observableField2 = null;
                iVar2 = null;
            }
        } else {
            observableField2 = null;
            iVar2 = null;
            z11 = false;
        }
        long j19 = j2 & 51;
        if (j19 != 0) {
            if (!z7) {
                z11 = false;
            }
            if (j19 != 0) {
                j2 = z11 ? j2 | 532480 : j2 | 266240;
            }
            if ((j2 & 50) != 0) {
                j2 |= z11 ? 33554432L : 16777216L;
            }
            if ((j2 & 50) != 0) {
                i2 = z11 ? -1 : -2;
            }
            j7 = j2 & 60;
            if (j7 != 0) {
                if (z9) {
                    iVar4 = iVar2;
                } else {
                    iVar4 = iVar;
                }
            }
            iVar3 = iVar4;
            if ((j2 & 532480) != 0) {
                if (k0Var2 != null) {
                    observableBoolean = k0Var2.f49390h;
                }
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                }
                if ((524288 & j2) != 0) {
                    z3 = !z2;
                }
            }
            if ((j2 & FileUtils.ONE_KB) == 0) {
                z12 = false;
            } else {
                if (k0Var2 != null) {
                    observableField2 = k0Var2.N;
                }
                R(3, observableField2);
                if (observableField2 != null) {
                    iVar2 = (in.swiggy.dls.componentkit.basecrouton.models.i) observableField2.e();
                }
                if (iVar2 != null) {
                    z12 = z;
                } else {
                    z12 = false;
                }
            }
            i3 = 8;
            if ((j2 & 32828) != 0) {
                if (z10) {
                    z16 = z;
                } else {
                    z16 = z12;
                }
                if (j7 != 0) {
                    if (z16) {
                        j14 = 134217728;
                    } else {
                        j14 = 67108864;
                    }
                    j2 |= j14;
                }
                if ((j2 & 60) != 0) {
                    if (z16) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    int i9 = i7;
                    z13 = z16;
                    i4 = i9;
                } else {
                    z13 = z16;
                    i4 = 0;
                }
            } else {
                i4 = 0;
                z13 = false;
            }
            j8 = j2 & 51;
            if (j8 != 0) {
                if (z11) {
                    z14 = z2;
                } else {
                    z14 = false;
                }
                if (z11) {
                    z15 = z3;
                } else {
                    z15 = false;
                }
                if (j8 != 0) {
                    if (z14) {
                        j13 = 2097152;
                    } else {
                        j13 = FileUtils.ONE_MB;
                    }
                    j2 |= j13;
                }
                if ((j2 & 51) != 0) {
                    if (z15) {
                        j12 = 128;
                    } else {
                        j12 = 64;
                    }
                    j2 |= j12;
                }
                if (z14) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                if (z15) {
                    i3 = 0;
                }
            } else {
                i3 = 0;
                i5 = 0;
            }
            j9 = j2 & j6;
            if (j9 != 0 || !z8) {
                z13 = false;
            }
            if ((j2 & 50) != 0) {
                m.c0(i2, this.w);
            }
            j10 = j2 & 48;
            if (j10 != 0) {
                constraintLayout = this.w;
                j11 = j2;
                k0Var = this.C;
                constraintLayout.getClass();
                if (k0Var != k0Var2 && k0Var2 != null) {
                    lifecycleOwner = ViewTreeLifecycleOwner.get(constraintLayout);
                    if (lifecycleOwner == null) {
                        constraintLayout.post(new Runnable() { // from class: in.swiggy.android.foodcartcommons.bindingadapters.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                LifecycleOwner lifecycleOwner2;
                                AppCompatActivity appCompatActivity;
                                View view = constraintLayout;
                                if (!view.isAttachedToWindow() || (lifecycleOwner2 = ViewTreeLifecycleOwner.get(view)) == null) {
                                    return;
                                }
                                Context context2 = view.getContext();
                                context2.getClass();
                                while (true) {
                                    if (!(context2 instanceof AppCompatActivity)) {
                                        if (!(context2 instanceof ContextWrapper)) {
                                            appCompatActivity = null;
                                            break;
                                        } else {
                                            context2 = ((ContextWrapper) context2).getBaseContext();
                                            context2.getClass();
                                        }
                                    } else {
                                        appCompatActivity = (AppCompatActivity) context2;
                                        break;
                                    }
                                }
                                if (appCompatActivity == null) {
                                    return;
                                }
                                n.w(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2), null, null, new FoodCartBindingAdapters$collectMroCartDialogEvents$1(lifecycleOwner2, k0Var2, view, appCompatActivity, null), 3);
                            }
                        });
                    } else {
                        in.swiggy.android.foodcartcommons.bindingadapters.e.b(constraintLayout, k0Var2, lifecycleOwner);
                    }
                }
                frameLayout = this.x;
                frameLayout.getClass();
                x xVar = new x() { // from class: in.swiggy.android.foodcartcommons.bindingadapters.a
                    @Override // androidx.core.view.x
                    public final k2 h(View view, k2 k2Var) {
                        view.getClass();
                        e.a(frameLayout, z6, z4, k2Var);
                        return k2Var;
                    }
                };
                WeakHashMap weakHashMap = x0.f10008a;
                o0.m(frameLayout, xVar);
                k2VarA = p0.a(frameLayout);
                if (k2VarA != null) {
                    in.swiggy.android.foodcartcommons.bindingadapters.e.a(frameLayout, z6, z4, k2VarA);
                } else {
                    m0.c(frameLayout);
                }
                if (this.y.m()) {
                    ((z) this.y.b).N(225, k0Var2);
                }
                if (this.z.m()) {
                    ((z) this.z.b).N(225, k0Var2);
                }
                if (z.p >= 11) {
                    this.x.setTranslationY(f2);
                }
            } else {
                j11 = j2;
            }
            if ((j11 & 32) != 0) {
                in.swiggy.android.foodcartcommons.services.c.U(this.B);
            }
            if ((j11 & 60) != 0) {
                CroutonView croutonView2 = this.B;
                croutonView2.getClass();
                croutonView2.setDataModel(iVar3);
                m.d(this.x, i4);
            }
            if (j9 != 0) {
                croutonView = this.B;
                croutonView.getClass();
                if (z13) {
                    croutonView.post(new w1((Object) croutonView, (Object) k0Var2, false, 5));
                }
            }
            if ((j11 & 49) != 0) {
                FrameLayout frameLayout3 = this.x;
                frameLayout3.getClass();
                context = frameLayout3.getContext();
                context.getClass();
                if (com.facebook.appevents.c.E(context)) {
                    i6 = in.swiggy.dls.componentkit.f.transparent_drawable;
                } else if (z2) {
                    i6 = in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg_dark;
                } else {
                    i6 = in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg;
                }
                frameLayout3.setBackgroundResource(i6);
                if (this.z.m()) {
                    ((z) this.z.b).N(MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE, Boolean.valueOf(z3));
                }
            }
            if ((j11 & 51) != 0) {
                if (!this.y.m()) {
                    m.d((ViewStub) this.y.f6552a, i5);
                }
                if (!this.z.m()) {
                    m.d((ViewStub) this.z.f6552a, i3);
                }
            }
            if (j10 != 0) {
                this.C = k0Var2;
            }
            zVar = (z) this.y.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (z) this.z.b;
            if (zVar2 != null) {
                zVar2.h();
            }
        }
        z11 = false;
        i2 = 0;
        j7 = j2 & 60;
        if (j7 != 0) {
            if (z9) {
                iVar4 = iVar2;
            } else {
                iVar4 = iVar;
            }
        }
        iVar3 = iVar4;
        if ((j2 & 532480) != 0) {
            if (k0Var2 != null) {
                observableBoolean = k0Var2.f49390h;
            }
            R(0, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            }
            if ((524288 & j2) != 0) {
                z3 = !z2;
            }
        }
        if ((j2 & FileUtils.ONE_KB) == 0) {
            z12 = false;
        } else {
            if (k0Var2 != null) {
                observableField2 = k0Var2.N;
            }
            R(3, observableField2);
            if (observableField2 != null) {
                iVar2 = (in.swiggy.dls.componentkit.basecrouton.models.i) observableField2.e();
            }
            if (iVar2 != null) {
                z12 = z;
            } else {
                z12 = false;
            }
        }
        i3 = 8;
        if ((j2 & 32828) != 0) {
            if (z10) {
                z16 = z;
            } else {
                z16 = z12;
            }
            if (j7 != 0) {
                if (z16) {
                    j14 = 134217728;
                } else {
                    j14 = 67108864;
                }
                j2 |= j14;
            }
            if ((j2 & 60) != 0) {
                if (z16) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                int i10 = i7;
                z13 = z16;
                i4 = i10;
            } else {
                z13 = z16;
                i4 = 0;
            }
        } else {
            i4 = 0;
            z13 = false;
        }
        j8 = j2 & 51;
        if (j8 != 0) {
            if (z11) {
                z14 = z2;
            } else {
                z14 = false;
            }
            if (z11) {
                z15 = z3;
            } else {
                z15 = false;
            }
            if (j8 != 0) {
                if (z14) {
                    j13 = 2097152;
                } else {
                    j13 = FileUtils.ONE_MB;
                }
                j2 |= j13;
            }
            if ((j2 & 51) != 0) {
                if (z15) {
                    j12 = 128;
                } else {
                    j12 = 64;
                }
                j2 |= j12;
            }
            if (z14) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            if (z15) {
                i3 = 0;
            }
        } else {
            i3 = 0;
            i5 = 0;
        }
        j9 = j2 & j6;
        if (j9 != 0) {
            z13 = false;
        } else {
            z13 = false;
        }
        if ((j2 & 50) != 0) {
            m.c0(i2, this.w);
        }
        j10 = j2 & 48;
        if (j10 != 0) {
            constraintLayout = this.w;
            j11 = j2;
            k0Var = this.C;
            constraintLayout.getClass();
            if (k0Var != k0Var2) {
                lifecycleOwner = ViewTreeLifecycleOwner.get(constraintLayout);
                if (lifecycleOwner == null) {
                    constraintLayout.post(new Runnable() { // from class: in.swiggy.android.foodcartcommons.bindingadapters.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            LifecycleOwner lifecycleOwner2;
                            AppCompatActivity appCompatActivity;
                            View view = constraintLayout;
                            if (!view.isAttachedToWindow() || (lifecycleOwner2 = ViewTreeLifecycleOwner.get(view)) == null) {
                                return;
                            }
                            Context context2 = view.getContext();
                            context2.getClass();
                            while (true) {
                                if (!(context2 instanceof AppCompatActivity)) {
                                    if (!(context2 instanceof ContextWrapper)) {
                                        appCompatActivity = null;
                                        break;
                                    } else {
                                        context2 = ((ContextWrapper) context2).getBaseContext();
                                        context2.getClass();
                                    }
                                } else {
                                    appCompatActivity = (AppCompatActivity) context2;
                                    break;
                                }
                            }
                            if (appCompatActivity == null) {
                                return;
                            }
                            n.w(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2), null, null, new FoodCartBindingAdapters$collectMroCartDialogEvents$1(lifecycleOwner2, k0Var2, view, appCompatActivity, null), 3);
                        }
                    });
                } else {
                    in.swiggy.android.foodcartcommons.bindingadapters.e.b(constraintLayout, k0Var2, lifecycleOwner);
                }
            }
            frameLayout = this.x;
            frameLayout.getClass();
            x xVar2 = new x() { // from class: in.swiggy.android.foodcartcommons.bindingadapters.a
                @Override // androidx.core.view.x
                public final k2 h(View view, k2 k2Var) {
                    view.getClass();
                    e.a(frameLayout, z6, z4, k2Var);
                    return k2Var;
                }
            };
            WeakHashMap weakHashMap2 = x0.f10008a;
            o0.m(frameLayout, xVar2);
            k2VarA = p0.a(frameLayout);
            if (k2VarA != null) {
                in.swiggy.android.foodcartcommons.bindingadapters.e.a(frameLayout, z6, z4, k2VarA);
            } else {
                m0.c(frameLayout);
            }
            if (this.y.m()) {
                ((z) this.y.b).N(225, k0Var2);
            }
            if (this.z.m()) {
                ((z) this.z.b).N(225, k0Var2);
            }
            if (z.p >= 11) {
                this.x.setTranslationY(f2);
            }
        } else {
            j11 = j2;
        }
        if ((j11 & 32) != 0) {
            in.swiggy.android.foodcartcommons.services.c.U(this.B);
        }
        if ((j11 & 60) != 0) {
            CroutonView croutonView3 = this.B;
            croutonView3.getClass();
            croutonView3.setDataModel(iVar3);
            m.d(this.x, i4);
        }
        if (j9 != 0) {
            croutonView = this.B;
            croutonView.getClass();
            if (z13) {
                croutonView.post(new w1((Object) croutonView, (Object) k0Var2, false, 5));
            }
        }
        if ((j11 & 49) != 0) {
            FrameLayout frameLayout4 = this.x;
            frameLayout4.getClass();
            context = frameLayout4.getContext();
            context.getClass();
            if (com.facebook.appevents.c.E(context)) {
                i6 = in.swiggy.dls.componentkit.f.transparent_drawable;
            } else if (z2) {
                i6 = in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg_dark;
            } else {
                i6 = in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg;
            }
            frameLayout4.setBackgroundResource(i6);
            if (this.z.m()) {
                ((z) this.z.b).N(MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE, Boolean.valueOf(z3));
            }
        }
        if ((j11 & 51) != 0) {
            if (!this.y.m()) {
                m.d((ViewStub) this.y.f6552a, i5);
            }
            if (!this.z.m()) {
                m.d((ViewStub) this.z.f6552a, i3);
            }
        }
        if (j10 != 0) {
            this.C = k0Var2;
        }
        zVar = (z) this.y.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (z) this.z.b;
        if (zVar2 != null) {
            zVar2.h();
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
            this.D = 32L;
        }
        C();
    }
}
