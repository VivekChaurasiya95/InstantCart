package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.view.ContextualTriggerView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class w0 extends androidx.databinding.z {
    public final ContextualTriggerView w;
    public in.swiggy.android.discovery.pageviewmodels.k x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        ContextualTriggerView contextualTriggerView = (ContextualTriggerView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = contextualTriggerView;
        this.y = -1L;
        contextualTriggerView.setTag(null);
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
                this.y |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 8;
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
            this.y |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.discovery.pageviewmodels.k) obj;
        synchronized (this) {
            this.y |= 32;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x009f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00df  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:88:0x0133  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ObservableBoolean observableBoolean;
        long j3;
        long j4;
        long j5;
        float fD;
        float f2;
        in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c cVar;
        in.swiggy.android.discovery.contextualtrigger.triggers.usecase.a aVar;
        in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a aVar2;
        in.swiggy.android.discovery.contextualtrigger.triggers.usecase.b bVar;
        String str;
        in.swiggy.android.analytics.interfaces.a aVarJ4;
        in.swiggy.android.contextualtriggerkit.models.a aVar3;
        in.swiggy.android.discovery.contextualtrigger.triggers.usecase.a aVar4;
        boolean z;
        boolean z2;
        long j6;
        long j7;
        ObservableField observableField;
        Float f3;
        ObservableField observableField2;
        Float f4;
        ObservableBoolean observableBoolean2;
        dagger.a aVar5;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.x;
        long j8 = 127 & j2;
        long j9 = 102;
        float fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            long j10 = j2 & 96;
            observableBoolean = null;
            if (j10 != 0) {
                if (kVar != null) {
                    aVar5 = kVar.p0;
                    if (aVar5 == null) {
                        Intrinsics.l("contextualTriggerAnalyticsHandler");
                        throw null;
                    }
                    j3 = 112;
                    str = kVar.U1;
                    aVarJ4 = kVar.J4();
                } else {
                    j3 = 112;
                    aVar5 = null;
                    str = null;
                    aVarJ4 = null;
                }
                aVar2 = aVar5 != null ? (in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a) aVar5.get() : null;
            } else {
                j3 = 112;
                aVar2 = null;
                str = null;
                aVarJ4 = null;
            }
            dagger.a aVarN4 = kVar != null ? kVar.n4() : null;
            cVar = aVarN4 != null ? (in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) aVarN4.get() : null;
            if ((j2 & 97) != 0) {
                j4 = 104;
                ObservableField observableField3 = cVar != null ? cVar.n : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    aVar3 = (in.swiggy.android.contextualtriggerkit.models.a) observableField3.e();
                }
                if (j10 != 0 || cVar == null) {
                    aVar = null;
                    bVar = null;
                    aVar4 = null;
                } else {
                    bVar = cVar.u;
                    aVar4 = cVar.v;
                    aVar = cVar.t;
                }
                j7 = j2 & 102;
                j5 = 256;
                if (j7 != 0) {
                    if (cVar != null) {
                        observableBoolean2 = cVar.f41772m;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(2, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z = observableBoolean2.b;
                    } else {
                        z = false;
                    }
                    if (j7 != 0) {
                        if (z) {
                            j2 |= 256;
                        } else {
                            j2 |= 128;
                        }
                    }
                } else {
                    z = false;
                }
                if ((j2 & j4) != 0) {
                    if (cVar != null) {
                        observableField2 = cVar.p;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        f4 = (Float) observableField2.e();
                    } else {
                        f4 = null;
                    }
                    fD = androidx.databinding.z.D(f4);
                } else {
                    fD = 0.0f;
                }
                if ((j2 & j3) != 0) {
                    if (cVar != null) {
                        observableField = cVar.o;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        f3 = (Float) observableField.e();
                    } else {
                        f3 = null;
                    }
                    fD2 = androidx.databinding.z.D(f3);
                }
                f2 = fD2;
            } else {
                j4 = 104;
            }
            aVar3 = null;
            if (j10 != 0) {
                aVar = null;
                bVar = null;
                aVar4 = null;
            } else {
                aVar = null;
                bVar = null;
                aVar4 = null;
            }
            j7 = j2 & 102;
            j5 = 256;
            if (j7 != 0) {
                if (cVar != null) {
                    observableBoolean2 = cVar.f41772m;
                } else {
                    observableBoolean2 = null;
                }
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                } else {
                    z = false;
                }
                if (j7 != 0) {
                    if (z) {
                        j2 |= 256;
                    } else {
                        j2 |= 128;
                    }
                }
            } else {
                z = false;
            }
            if ((j2 & j4) != 0) {
                if (cVar != null) {
                    observableField2 = cVar.p;
                } else {
                    observableField2 = null;
                }
                R(3, observableField2);
                if (observableField2 != null) {
                    f4 = (Float) observableField2.e();
                } else {
                    f4 = null;
                }
                fD = androidx.databinding.z.D(f4);
            } else {
                fD = 0.0f;
            }
            if ((j2 & j3) != 0) {
                if (cVar != null) {
                    observableField = cVar.o;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    f3 = (Float) observableField.e();
                } else {
                    f3 = null;
                }
                fD2 = androidx.databinding.z.D(f3);
            }
            f2 = fD2;
        } else {
            j9 = 102;
            observableBoolean = null;
            j3 = 112;
            j4 = 104;
            j5 = 256;
            fD = 0.0f;
            f2 = 0.0f;
            cVar = null;
            aVar = null;
            aVar2 = null;
            bVar = null;
            str = null;
            aVarJ4 = null;
            aVar3 = null;
            aVar4 = null;
            z = false;
        }
        if ((j2 & j5) == 0) {
            z2 = false;
        } else {
            ObservableBoolean observableBoolean3 = cVar != null ? cVar.f41771l : observableBoolean;
            R(1, observableBoolean3);
            if (observableBoolean3 != null) {
                z2 = observableBoolean3.b;
            } else {
                z2 = false;
            }
        }
        long j11 = j2 & j9;
        if (j11 == 0 || !z) {
            z2 = false;
        }
        if ((j2 & j4) != 0) {
            j6 = 97;
            if (androidx.databinding.z.p >= 11) {
                this.w.setTranslationY(fD);
            }
        } else {
            j6 = 97;
        }
        if ((j2 & 96) != 0) {
            this.w.setOnStateChangeListener(bVar);
            coil3.network.g.a0(this.w, aVar);
            coil3.network.g.W(this.w, aVar4);
            coil3.network.g.X(this.w, aVarJ4);
            coil3.network.g.V(this.w, aVar2, str);
        }
        if ((j2 & j6) != 0) {
            this.w.setContextualTriggerData(aVar3);
        }
        if (j11 != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.e0(this.w, f2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 64L;
        }
        C();
    }
}
