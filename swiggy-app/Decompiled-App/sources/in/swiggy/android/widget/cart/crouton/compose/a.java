package in.swiggy.android.widget.cart.crouton.compose;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.animation.core.b f69115a = androidx.compose.animation.core.c.a(1.0f);
    public final androidx.compose.animation.core.b b = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.b f69116c = androidx.compose.animation.core.c.a(1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.animation.core.b f69117d = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.animation.core.b f69118e = androidx.compose.animation.core.c.a(1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.animation.core.b f69119f = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.animation.core.b f69120g = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.animation.core.b f69121h = androidx.compose.animation.core.c.a(1.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.animation.core.b f69122i = androidx.compose.animation.core.c.a(1.0f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.compose.animation.core.b f69123j = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
    
        if (kotlinx.coroutines.n.k(r8, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(androidx.compose.ui.unit.d dVar, ContinuationImpl continuationImpl) {
        AppearAnimatables$playAppear$1 appearAnimatables$playAppear$1;
        if (continuationImpl instanceof AppearAnimatables$playAppear$1) {
            appearAnimatables$playAppear$1 = (AppearAnimatables$playAppear$1) continuationImpl;
            int i2 = appearAnimatables$playAppear$1.f69051d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appearAnimatables$playAppear$1.f69051d = i2 - Integer.MIN_VALUE;
            } else {
                appearAnimatables$playAppear$1 = new AppearAnimatables$playAppear$1(this, continuationImpl);
            }
        } else {
            appearAnimatables$playAppear$1 = new AppearAnimatables$playAppear$1(this, continuationImpl);
        }
        Object obj = appearAnimatables$playAppear$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = appearAnimatables$playAppear$1.f69051d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            AppearAnimatables$playAppear$2 appearAnimatables$playAppear$2 = new AppearAnimatables$playAppear$2(this, null);
            appearAnimatables$playAppear$1.f69049a = dVar;
            appearAnimatables$playAppear$1.f69051d = 1;
            if (kotlinx.coroutines.n.k(appearAnimatables$playAppear$2, appearAnimatables$playAppear$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            dVar = appearAnimatables$playAppear$1.f69049a;
            kotlin.l.b(obj);
        } else if (i3 == 2) {
            kotlin.l.b(obj);
            AppearAnimatables$playAppear$4 appearAnimatables$playAppear$4 = new AppearAnimatables$playAppear$4(this, null);
            appearAnimatables$playAppear$1.f69049a = null;
            appearAnimatables$playAppear$1.f69051d = 3;
        } else {
            if (i3 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        AppearAnimatables$playAppear$3 appearAnimatables$playAppear$3 = new AppearAnimatables$playAppear$3(this, dVar, null);
        appearAnimatables$playAppear$1.f69049a = null;
        appearAnimatables$playAppear$1.f69051d = 2;
        if (kotlinx.coroutines.n.k(appearAnimatables$playAppear$3, appearAnimatables$playAppear$1) != coroutineSingletons) {
            AppearAnimatables$playAppear$4 appearAnimatables$playAppear$5 = new AppearAnimatables$playAppear$4(this, null);
            appearAnimatables$playAppear$1.f69049a = null;
            appearAnimatables$playAppear$1.f69051d = 3;
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b A[PHI: r6
  0x008b: PHI (r6v3 androidx.compose.ui.unit.d) = (r6v1 androidx.compose.ui.unit.d), (r6v4 androidx.compose.ui.unit.d) binds: [B:25:0x0087, B:19:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5 A[PHI: r6
  0x00a5: PHI (r6v5 androidx.compose.ui.unit.d) = (r6v3 androidx.compose.ui.unit.d), (r6v6 androidx.compose.ui.unit.d) binds: [B:28:0x00a1, B:18:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00bb A[PHI: r6
  0x00bb: PHI (r6v7 androidx.compose.ui.unit.d) = (r6v5 androidx.compose.ui.unit.d), (r6v8 androidx.compose.ui.unit.d) binds: [B:31:0x00b7, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6 A[PHI: r6
  0x00d6: PHI (r6v9 androidx.compose.ui.unit.d) = (r6v7 androidx.compose.ui.unit.d), (r6v10 androidx.compose.ui.unit.d) binds: [B:34:0x00d3, B:16:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9 A[PHI: r6
  0x00e9: PHI (r6v11 androidx.compose.ui.unit.d) = (r6v9 androidx.compose.ui.unit.d), (r6v12 androidx.compose.ui.unit.d) binds: [B:37:0x00e6, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc A[PHI: r6
  0x00fc: PHI (r6v13 androidx.compose.ui.unit.d) = (r6v11 androidx.compose.ui.unit.d), (r6v18 androidx.compose.ui.unit.d) binds: [B:40:0x00f9, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x0118  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x012b, code lost:
    
        if (r5.f69120g.f(r6, r0) == r1) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(androidx.compose.ui.unit.d dVar, ContinuationImpl continuationImpl) {
        AppearAnimatables$snapToStart$1 appearAnimatables$snapToStart$1;
        Float f2;
        Float f3;
        Float f4;
        Float f5;
        Float f6;
        Float f7;
        Float f8;
        if (continuationImpl instanceof AppearAnimatables$snapToStart$1) {
            appearAnimatables$snapToStart$1 = (AppearAnimatables$snapToStart$1) continuationImpl;
            int i2 = appearAnimatables$snapToStart$1.f69069d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appearAnimatables$snapToStart$1.f69069d = i2 - Integer.MIN_VALUE;
            } else {
                appearAnimatables$snapToStart$1 = new AppearAnimatables$snapToStart$1(this, continuationImpl);
            }
        } else {
            appearAnimatables$snapToStart$1 = new AppearAnimatables$snapToStart$1(this, continuationImpl);
        }
        Object obj = appearAnimatables$snapToStart$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (appearAnimatables$snapToStart$1.f69069d) {
            case 0:
                kotlin.l.b(obj);
                Float f9 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                appearAnimatables$snapToStart$1.f69067a = dVar;
                appearAnimatables$snapToStart$1.f69069d = 1;
                if (this.f69121h.f(f9, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                    f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    appearAnimatables$snapToStart$1.f69067a = dVar;
                    appearAnimatables$snapToStart$1.f69069d = 2;
                    if (this.f69122i.f(f2, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                        f3 = new Float(dVar.v0(10.0f));
                        appearAnimatables$snapToStart$1.f69067a = dVar;
                        appearAnimatables$snapToStart$1.f69069d = 3;
                        if (this.f69123j.f(f3, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                            f4 = new Float(0.5f);
                            appearAnimatables$snapToStart$1.f69067a = dVar;
                            appearAnimatables$snapToStart$1.f69069d = 4;
                            if (this.f69115a.f(f4, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                float f10 = d.b;
                                f5 = new Float(dVar.v0(65.0f));
                                appearAnimatables$snapToStart$1.f69067a = dVar;
                                appearAnimatables$snapToStart$1.f69069d = 5;
                                if (this.b.f(f5, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                    f6 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    appearAnimatables$snapToStart$1.f69067a = dVar;
                                    appearAnimatables$snapToStart$1.f69069d = 6;
                                    if (this.f69116c.f(f6, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                        f7 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        appearAnimatables$snapToStart$1.f69067a = dVar;
                                        appearAnimatables$snapToStart$1.f69069d = 7;
                                        if (this.f69118e.f(f7, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                            float f11 = d.b;
                                            f8 = new Float(dVar.v0(-75.0f));
                                            appearAnimatables$snapToStart$1.f69067a = null;
                                            appearAnimatables$snapToStart$1.f69069d = 8;
                                            if (this.f69119f.f(f8, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                                Float f12 = new Float(-10.0f);
                                                appearAnimatables$snapToStart$1.f69067a = null;
                                                appearAnimatables$snapToStart$1.f69069d = 9;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 1:
                dVar = appearAnimatables$snapToStart$1.f69067a;
                kotlin.l.b(obj);
                f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                appearAnimatables$snapToStart$1.f69067a = dVar;
                appearAnimatables$snapToStart$1.f69069d = 2;
                if (this.f69122i.f(f2, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                    f3 = new Float(dVar.v0(10.0f));
                    appearAnimatables$snapToStart$1.f69067a = dVar;
                    appearAnimatables$snapToStart$1.f69069d = 3;
                    if (this.f69123j.f(f3, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                        f4 = new Float(0.5f);
                        appearAnimatables$snapToStart$1.f69067a = dVar;
                        appearAnimatables$snapToStart$1.f69069d = 4;
                        if (this.f69115a.f(f4, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                            float f13 = d.b;
                            f5 = new Float(dVar.v0(65.0f));
                            appearAnimatables$snapToStart$1.f69067a = dVar;
                            appearAnimatables$snapToStart$1.f69069d = 5;
                            if (this.b.f(f5, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                f6 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                appearAnimatables$snapToStart$1.f69067a = dVar;
                                appearAnimatables$snapToStart$1.f69069d = 6;
                                if (this.f69116c.f(f6, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                    f7 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    appearAnimatables$snapToStart$1.f69067a = dVar;
                                    appearAnimatables$snapToStart$1.f69069d = 7;
                                    if (this.f69118e.f(f7, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                        float f14 = d.b;
                                        f8 = new Float(dVar.v0(-75.0f));
                                        appearAnimatables$snapToStart$1.f69067a = null;
                                        appearAnimatables$snapToStart$1.f69069d = 8;
                                        if (this.f69119f.f(f8, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                            Float f15 = new Float(-10.0f);
                                            appearAnimatables$snapToStart$1.f69067a = null;
                                            appearAnimatables$snapToStart$1.f69069d = 9;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 2:
                dVar = appearAnimatables$snapToStart$1.f69067a;
                kotlin.l.b(obj);
                f3 = new Float(dVar.v0(10.0f));
                appearAnimatables$snapToStart$1.f69067a = dVar;
                appearAnimatables$snapToStart$1.f69069d = 3;
                if (this.f69123j.f(f3, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                    f4 = new Float(0.5f);
                    appearAnimatables$snapToStart$1.f69067a = dVar;
                    appearAnimatables$snapToStart$1.f69069d = 4;
                    if (this.f69115a.f(f4, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                        float f16 = d.b;
                        f5 = new Float(dVar.v0(65.0f));
                        appearAnimatables$snapToStart$1.f69067a = dVar;
                        appearAnimatables$snapToStart$1.f69069d = 5;
                        if (this.b.f(f5, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                            f6 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            appearAnimatables$snapToStart$1.f69067a = dVar;
                            appearAnimatables$snapToStart$1.f69069d = 6;
                            if (this.f69116c.f(f6, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                f7 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                appearAnimatables$snapToStart$1.f69067a = dVar;
                                appearAnimatables$snapToStart$1.f69069d = 7;
                                if (this.f69118e.f(f7, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                    float f17 = d.b;
                                    f8 = new Float(dVar.v0(-75.0f));
                                    appearAnimatables$snapToStart$1.f69067a = null;
                                    appearAnimatables$snapToStart$1.f69069d = 8;
                                    if (this.f69119f.f(f8, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                        Float f18 = new Float(-10.0f);
                                        appearAnimatables$snapToStart$1.f69067a = null;
                                        appearAnimatables$snapToStart$1.f69069d = 9;
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 3:
                dVar = appearAnimatables$snapToStart$1.f69067a;
                kotlin.l.b(obj);
                f4 = new Float(0.5f);
                appearAnimatables$snapToStart$1.f69067a = dVar;
                appearAnimatables$snapToStart$1.f69069d = 4;
                if (this.f69115a.f(f4, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                    float f19 = d.b;
                    f5 = new Float(dVar.v0(65.0f));
                    appearAnimatables$snapToStart$1.f69067a = dVar;
                    appearAnimatables$snapToStart$1.f69069d = 5;
                    if (this.b.f(f5, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                        f6 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        appearAnimatables$snapToStart$1.f69067a = dVar;
                        appearAnimatables$snapToStart$1.f69069d = 6;
                        if (this.f69116c.f(f6, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                            f7 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            appearAnimatables$snapToStart$1.f69067a = dVar;
                            appearAnimatables$snapToStart$1.f69069d = 7;
                            if (this.f69118e.f(f7, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                float f110 = d.b;
                                f8 = new Float(dVar.v0(-75.0f));
                                appearAnimatables$snapToStart$1.f69067a = null;
                                appearAnimatables$snapToStart$1.f69069d = 8;
                                if (this.f69119f.f(f8, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                    Float f111 = new Float(-10.0f);
                                    appearAnimatables$snapToStart$1.f69067a = null;
                                    appearAnimatables$snapToStart$1.f69069d = 9;
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 4:
                dVar = appearAnimatables$snapToStart$1.f69067a;
                kotlin.l.b(obj);
                float f112 = d.b;
                f5 = new Float(dVar.v0(65.0f));
                appearAnimatables$snapToStart$1.f69067a = dVar;
                appearAnimatables$snapToStart$1.f69069d = 5;
                if (this.b.f(f5, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                    f6 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    appearAnimatables$snapToStart$1.f69067a = dVar;
                    appearAnimatables$snapToStart$1.f69069d = 6;
                    if (this.f69116c.f(f6, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                        f7 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        appearAnimatables$snapToStart$1.f69067a = dVar;
                        appearAnimatables$snapToStart$1.f69069d = 7;
                        if (this.f69118e.f(f7, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                            float f113 = d.b;
                            f8 = new Float(dVar.v0(-75.0f));
                            appearAnimatables$snapToStart$1.f69067a = null;
                            appearAnimatables$snapToStart$1.f69069d = 8;
                            if (this.f69119f.f(f8, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                                Float f114 = new Float(-10.0f);
                                appearAnimatables$snapToStart$1.f69067a = null;
                                appearAnimatables$snapToStart$1.f69069d = 9;
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 5:
                dVar = appearAnimatables$snapToStart$1.f69067a;
                kotlin.l.b(obj);
                f6 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                appearAnimatables$snapToStart$1.f69067a = dVar;
                appearAnimatables$snapToStart$1.f69069d = 6;
                if (this.f69116c.f(f6, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                    f7 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    appearAnimatables$snapToStart$1.f69067a = dVar;
                    appearAnimatables$snapToStart$1.f69069d = 7;
                    if (this.f69118e.f(f7, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                        float f115 = d.b;
                        f8 = new Float(dVar.v0(-75.0f));
                        appearAnimatables$snapToStart$1.f69067a = null;
                        appearAnimatables$snapToStart$1.f69069d = 8;
                        if (this.f69119f.f(f8, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                            Float f116 = new Float(-10.0f);
                            appearAnimatables$snapToStart$1.f69067a = null;
                            appearAnimatables$snapToStart$1.f69069d = 9;
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 6:
                dVar = appearAnimatables$snapToStart$1.f69067a;
                kotlin.l.b(obj);
                f7 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                appearAnimatables$snapToStart$1.f69067a = dVar;
                appearAnimatables$snapToStart$1.f69069d = 7;
                if (this.f69118e.f(f7, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                    float f117 = d.b;
                    f8 = new Float(dVar.v0(-75.0f));
                    appearAnimatables$snapToStart$1.f69067a = null;
                    appearAnimatables$snapToStart$1.f69069d = 8;
                    if (this.f69119f.f(f8, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                        Float f118 = new Float(-10.0f);
                        appearAnimatables$snapToStart$1.f69067a = null;
                        appearAnimatables$snapToStart$1.f69069d = 9;
                    }
                    break;
                }
                return coroutineSingletons;
            case 7:
                dVar = appearAnimatables$snapToStart$1.f69067a;
                kotlin.l.b(obj);
                float f119 = d.b;
                f8 = new Float(dVar.v0(-75.0f));
                appearAnimatables$snapToStart$1.f69067a = null;
                appearAnimatables$snapToStart$1.f69069d = 8;
                if (this.f69119f.f(f8, appearAnimatables$snapToStart$1) != coroutineSingletons) {
                    Float f1110 = new Float(-10.0f);
                    appearAnimatables$snapToStart$1.f69067a = null;
                    appearAnimatables$snapToStart$1.f69069d = 9;
                    break;
                }
                return coroutineSingletons;
            case 8:
                kotlin.l.b(obj);
                Float f1111 = new Float(-10.0f);
                appearAnimatables$snapToStart$1.f69067a = null;
                appearAnimatables$snapToStart$1.f69069d = 9;
                break;
            case 9:
                kotlin.l.b(obj);
                return Unit.f87273a;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
