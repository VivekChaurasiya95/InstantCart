package in.swiggy.android.feature.dbbpopup.view.adapter;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.databinding.ObservableBoolean;
import coil.request.o;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.feature.homevideopopup.model.VideoEndReason;
import in.swiggy.android.feature.homevideopopup.ui.RoundCornerProgressBarView;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48394a = 0;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f48395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f48396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f48397e;

    public e(Context context, Function0 function0, Function0 function1) {
        context.getClass();
        this.f48395c = function0;
        this.f48396d = function1;
        this.f48397e = new GestureDetector(context, this);
    }

    public boolean a(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.b) {
                ((Function0) this.f48396d).invoke();
            }
            this.b = false;
        }
        return ((GestureDetector) this.f48397e).onTouchEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        switch (this.f48394a) {
            case 1:
                motionEvent2.getClass();
                if (((ObservableBoolean) this.f48397e).b && motionEvent != null) {
                    motionEvent.getY();
                    motionEvent2.getY();
                    float y = motionEvent2.getY() - motionEvent.getY();
                    if (Math.abs(y) > Math.abs(motionEvent2.getX() - motionEvent.getX()) && Math.abs(f3) > 100.0f && Math.abs(y) > 100.0f) {
                        ((Function2) ((in.swiggy.android.feature.homevideopopup.gesture.a) this.f48395c).b.b).invoke(Boolean.TRUE, VideoEndReason.SWIPE_DOWN);
                        return true;
                    }
                }
                return false;
            default:
                return super.onFling(motionEvent, motionEvent2, f2, f3);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        int i2 = this.f48394a;
        Object obj = this.f48395c;
        motionEvent.getClass();
        switch (i2) {
            case 0:
                super.onLongPress(motionEvent);
                this.b = true;
                ((Function0) obj).invoke();
                return;
            default:
                if (((ObservableBoolean) this.f48397e).b) {
                    e0 e0Var = ((in.swiggy.android.feature.homevideopopup.gesture.a) obj).f49135a.f49131c;
                    if (e0Var != null) {
                        e0Var.v(false);
                        return;
                    } else {
                        Intrinsics.l("player");
                        throw null;
                    }
                }
                return;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        v0 v0Var;
        v0 v0Var2;
        v0 v0Var3;
        switch (this.f48394a) {
            case 1:
                in.swiggy.android.feature.homevideopopup.gesture.a aVar = (in.swiggy.android.feature.homevideopopup.gesture.a) this.f48395c;
                motionEvent.getClass();
                if (!((ObservableBoolean) this.f48397e).b) {
                    ((Function0) aVar.b.f90186c).invoke();
                } else if (this.b) {
                    ((Function0) aVar.b.f90187d).invoke();
                } else {
                    if (motionEvent.getRawX() > ((in.swiggy.android.feature.homevideopopup.model.b) this.f48396d).b / 2) {
                        String str = aVar.f49137d;
                        in.swiggy.android.feature.homevideopopup.d dVar = aVar.f49135a;
                        String strA = dVar.a();
                        if (strA != null) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            Map mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, strA);
                            if (aVar.f49138e == BusinessLine.Instamart) {
                                mapC = p0.l(mapC, new Pair("bl", "IM"));
                            }
                            Map map = mapC;
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVar2 = aVar.f49136c;
                            VideoEndReason videoEndReason = VideoEndReason.CLICK_NEXT;
                            e0 e0Var = dVar.f49131c;
                            if (e0Var == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            aVar2.g(strA, videoEndReason, e0Var.q0(), map, "swiggy-story-page", false, null);
                            e0 e0Var2 = dVar.f49131c;
                            if (e0Var2 == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            c2 c2VarA = e0Var2.A();
                            c2VarA.getClass();
                            if (!c2VarA.p()) {
                                e0 e0Var3 = dVar.f49131c;
                                if (e0Var3 == null) {
                                    Intrinsics.l("player");
                                    throw null;
                                }
                                x0 x0VarI = e0Var3.i();
                                if (((x0VarI == null || (v0Var3 = x0VarI.b) == null) ? null : v0Var3.f19776f) != null) {
                                    e0 e0Var4 = dVar.f49131c;
                                    if (e0Var4 == null) {
                                        Intrinsics.l("player");
                                        throw null;
                                    }
                                    int iY0 = e0Var4.y0();
                                    if (iY0 != -1) {
                                        in.swiggy.android.customisationsheets.analytics.interfaces.a aVar3 = dVar.b;
                                        String strA2 = dVar.a();
                                        aVar3.d(iY0, strA2 != null ? strA2 : "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, dVar.a()));
                                        o oVar = dVar.f49130a;
                                        e0 e0Var5 = dVar.f49131c;
                                        if (e0Var5 == null) {
                                            Intrinsics.l("player");
                                            throw null;
                                        }
                                        x0 x0VarI2 = e0Var5.i();
                                        String strValueOf = String.valueOf((x0VarI2 == null || (v0Var2 = x0VarI2.b) == null) ? null : v0Var2.f19776f);
                                        e0 e0Var6 = dVar.f49131c;
                                        if (e0Var6 == null) {
                                            Intrinsics.l("player");
                                            throw null;
                                        }
                                        int duration = (int) e0Var6.getDuration();
                                        e0 e0Var7 = dVar.f49131c;
                                        if (e0Var7 == null) {
                                            Intrinsics.l("player");
                                            throw null;
                                        }
                                        oVar.b(duration, (int) e0Var7.getDuration(), strValueOf, true);
                                        e0 e0Var8 = dVar.f49131c;
                                        if (e0Var8 == null) {
                                            Intrinsics.l("player");
                                            throw null;
                                        }
                                        e0Var8.F(iY0, -9223372036854775807L);
                                    }
                                }
                            }
                        }
                    } else {
                        String str2 = aVar.f49137d;
                        in.swiggy.android.feature.homevideopopup.d dVar2 = aVar.f49135a;
                        String strA3 = dVar2.a();
                        if (strA3 != null) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            Map mapC2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str2, strA3);
                            if (aVar.f49138e == BusinessLine.Instamart) {
                                mapC2 = p0.l(mapC2, new Pair("bl", "IM"));
                            }
                            Map map2 = mapC2;
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVar4 = aVar.f49136c;
                            VideoEndReason videoEndReason2 = VideoEndReason.CLICK_PREVIOUS;
                            e0 e0Var9 = dVar2.f49131c;
                            if (e0Var9 == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            aVar4.g(strA3, videoEndReason2, e0Var9.q0(), map2, "swiggy-story-page", false, null);
                            e0 e0Var10 = dVar2.f49131c;
                            if (e0Var10 == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            c2 c2VarA2 = e0Var10.A();
                            c2VarA2.getClass();
                            if (!c2VarA2.p()) {
                                e0 e0Var11 = dVar2.f49131c;
                                if (e0Var11 == null) {
                                    Intrinsics.l("player");
                                    throw null;
                                }
                                x0 x0VarI3 = e0Var11.i();
                                if (((x0VarI3 == null || (v0Var = x0VarI3.b) == null) ? null : v0Var.f19776f) != null) {
                                    o oVar2 = dVar2.f49130a;
                                    String strA4 = dVar2.a();
                                    if (strA4 == null) {
                                        strA4 = "";
                                    }
                                    oVar2.getClass();
                                    RoundCornerProgressBarView roundCornerProgressBarView = (RoundCornerProgressBarView) oVar2.f13376a.get(strA4);
                                    if (roundCornerProgressBarView != null) {
                                        roundCornerProgressBarView.setMax(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        roundCornerProgressBarView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    }
                                    e0 e0Var12 = dVar2.f49131c;
                                    if (e0Var12 == null) {
                                        Intrinsics.l("player");
                                        throw null;
                                    }
                                    int iA0 = e0Var12.A0();
                                    if (iA0 != -1) {
                                        in.swiggy.android.customisationsheets.analytics.interfaces.a aVar5 = dVar2.b;
                                        String strA5 = dVar2.a();
                                        aVar5.d(iA0, strA5 != null ? strA5 : "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str2, dVar2.a()));
                                        e0 e0Var13 = dVar2.f49131c;
                                        if (e0Var13 == null) {
                                            Intrinsics.l("player");
                                            throw null;
                                        }
                                        e0Var13.F(iA0, -9223372036854775807L);
                                    } else {
                                        e0 e0Var14 = dVar2.f49131c;
                                        if (e0Var14 == null) {
                                            Intrinsics.l("player");
                                            throw null;
                                        }
                                        int iE0 = e0Var14.e0();
                                        e0 e0Var15 = dVar2.f49131c;
                                        if (e0Var15 == null) {
                                            Intrinsics.l("player");
                                            throw null;
                                        }
                                        e0Var15.F(iE0, 0L);
                                    }
                                }
                            }
                        }
                    }
                }
                return true;
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }

    public e(in.swiggy.android.feature.homevideopopup.gesture.a aVar, in.swiggy.android.feature.homevideopopup.model.b bVar, ObservableBoolean observableBoolean, boolean z) {
        observableBoolean.getClass();
        this.f48395c = aVar;
        this.f48396d = bVar;
        this.f48397e = observableBoolean;
        this.b = z;
    }
}
