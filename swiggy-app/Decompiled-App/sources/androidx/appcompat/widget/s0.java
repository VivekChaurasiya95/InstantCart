package androidx.appcompat.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Handler;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.filterchip.inline.MoreFilterChip;
import in.swiggy.android.dochatbot.ui.ChatBotScreenFragment;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f804a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f806d;

    public s0(SwiggyCommonRecyclerView swiggyCommonRecyclerView, SwiggyCommonRecyclerView swiggyCommonRecyclerView2, int i2, in.swiggy.android.food.utils.k kVar) {
        this.f804a = 5;
        this.f805c = swiggyCommonRecyclerView2;
        this.b = i2;
        this.f806d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        ArrayList arrayList;
        androidx.concurrent.futures.j jVar;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        in.swiggy.android.dogallery.ui.gallery.tab.a aVar;
        int i2 = this.f804a;
        String str = null;
        Object obj = this.f806d;
        Object obj2 = this.f805c;
        switch (i2) {
            case 0:
                ((TextView) obj2).setTypeface((Typeface) obj, this.b);
                return;
            case 1:
                androidx.camera.core.impl.utils.futures.n nVar = (androidx.camera.core.impl.utils.futures.n) obj;
                int i3 = this.b;
                com.google.common.util.concurrent.j jVar2 = (com.google.common.util.concurrent.j) obj2;
                boolean z = nVar.f1596c;
                AtomicInteger atomicInteger = nVar.f1597d;
                ArrayList arrayList7 = nVar.b;
                if (!nVar.isDone()) {
                    try {
                        if (arrayList7 != null) {
                            in.swiggy.android.feature.logout.a.o(jVar2.isDone(), "Tried to set value from future which is not done");
                            arrayList7.set(i3, androidx.camera.core.impl.utils.futures.k.b(jVar2));
                            int iDecrementAndGet = atomicInteger.decrementAndGet();
                            in.swiggy.android.feature.logout.a.o(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet == 0) {
                                if (arrayList6 != null) {
                                    jVar = nVar.f1599f;
                                    arrayList2 = new ArrayList(arrayList6);
                                    jVar.b(arrayList2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    } catch (ExecutionException e2) {
                        if (z) {
                            nVar.f1599f.d(e2.getCause());
                        }
                        int iDecrementAndGet2 = atomicInteger.decrementAndGet();
                        in.swiggy.android.feature.logout.a.o(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet2 == 0) {
                            if (arrayList5 != null) {
                                jVar = nVar.f1599f;
                                arrayList2 = new ArrayList(arrayList5);
                            }
                            return;
                        }
                        return;
                    } catch (CancellationException unused) {
                        if (z) {
                            nVar.cancel(false);
                        }
                        int iDecrementAndGet3 = atomicInteger.decrementAndGet();
                        in.swiggy.android.feature.logout.a.o(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 == 0) {
                            if (arrayList4 != null) {
                                jVar = nVar.f1599f;
                                arrayList2 = new ArrayList(arrayList4);
                            }
                            return;
                        }
                        return;
                    } catch (Error e3) {
                        nVar.f1599f.d(e3);
                        int iDecrementAndGet4 = atomicInteger.decrementAndGet();
                        in.swiggy.android.feature.logout.a.o(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet4 == 0) {
                            if (arrayList3 != null) {
                                jVar = nVar.f1599f;
                                arrayList2 = new ArrayList(arrayList3);
                            }
                            return;
                        }
                        return;
                    } catch (RuntimeException e4) {
                        if (z) {
                            nVar.f1599f.d(e4);
                        }
                        int iDecrementAndGet5 = atomicInteger.decrementAndGet();
                        in.swiggy.android.feature.logout.a.o(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet5 == 0) {
                            if (arrayList != null) {
                                jVar = nVar.f1599f;
                                arrayList2 = new ArrayList(arrayList);
                            }
                            return;
                        }
                        return;
                    } finally {
                        int iDecrementAndGet6 = atomicInteger.decrementAndGet();
                        in.swiggy.android.feature.logout.a.o(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet6 == 0) {
                            ArrayList arrayList8 = nVar.b;
                            if (arrayList8 != null) {
                                nVar.f1599f.b(new ArrayList(arrayList8));
                            } else {
                                in.swiggy.android.feature.logout.a.o(nVar.isDone(), null);
                            }
                        }
                    }
                }
                in.swiggy.android.feature.logout.a.o(z, "Future was done before all dependencies completed");
                return;
            case 2:
                ((androidx.work.impl.background.systemalarm.h) obj2).a((Intent) obj, this.b);
                return;
            case 3:
                ((BottomSheetBehavior) obj).N((View) obj2, this.b);
                return;
            case 4:
                RecyclerView recyclerView = (RecyclerView) obj2;
                recyclerView.scrollBy(this.b, 0);
                androidx.recyclerview.widget.d1 layoutManager = recyclerView.getLayoutManager();
                layoutManager.getClass();
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                androidx.recyclerview.widget.v0 adapter = recyclerView.getAdapter();
                if (linearLayoutManager.d1() >= (adapter != null ? adapter.e() : 0) - 4) {
                    recyclerView.u0(0);
                }
                ((Handler) ((in.swiggy.android.dochatbot.viewmodels.x) ((ChatBotScreenFragment) obj).u1()).s.getF87262a()).postDelayed(this, 50L);
                return;
            case 5:
                int i4 = this.b;
                androidx.recyclerview.widget.w1 w1VarL = ((SwiggyCommonRecyclerView) obj2).L(i4);
                View view = w1VarL != null ? w1VarL.f11577a : null;
                MoreFilterChip moreFilterChip = view instanceof MoreFilterChip ? (MoreFilterChip) view : null;
                if (moreFilterChip != null) {
                    in.swiggy.android.food.utils.k kVar = (in.swiggy.android.food.utils.k) obj;
                    if (kVar.f51100h == i4) {
                        kVar.f51100h = -1;
                        moreFilterChip.x();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                com.google.android.exoplayer2.r rVar = (com.google.android.exoplayer2.r) obj;
                in.swiggy.android.reels.player.impl.d dVar = (in.swiggy.android.reels.player.impl.d) obj2;
                if (!dVar.o && (aVar = dVar.f62495m) != null) {
                    aVar.invoke(Long.valueOf(rVar.q0()), Long.valueOf(rVar.getDuration()), Integer.valueOf(this.b));
                }
                dVar.n.postDelayed(this, 60L);
                return;
            default:
                if (this.b < 3) {
                    Handler handler = in.swiggy.dls.componentkit.addressSelector.c.f79935a;
                    View view2 = (View) obj2;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "scaleX", 1.0f, 2.7f);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "scaleY", 1.0f, 2.7f);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                    animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
                    animatorSet.setDuration(800L);
                    animatorSet.setStartDelay(150L);
                    animatorSet.start();
                    LinearLayout linearLayout = (LinearLayout) obj;
                    Pair pairA = in.swiggy.dls.componentkit.addressSelector.c.a(linearLayout, 1.1f);
                    AnimatorSet animatorSet2 = (AnimatorSet) pairA.f87263a;
                    AnimatorSet animatorSet3 = (AnimatorSet) pairA.b;
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playSequentially(animatorSet2, animatorSet3);
                    animatorSet4.setDuration(200L);
                    animatorSet4.addListener(new androidx.camera.view.n(linearLayout, 23));
                    animatorSet4.start();
                    this.b++;
                    in.swiggy.dls.componentkit.addressSelector.c.f79935a.postDelayed(this, 2500L);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ s0(Object obj, Object obj2, int i2, int i3) {
        this.f804a = i3;
        this.f805c = obj;
        this.f806d = obj2;
        this.b = i2;
    }

    public s0(View view, LinearLayout linearLayout) {
        this.f804a = 7;
        this.f805c = view;
        this.f806d = linearLayout;
    }

    public s0(androidx.camera.core.impl.utils.futures.n nVar, int i2, com.google.common.util.concurrent.j jVar) {
        this.f804a = 1;
        this.f806d = nVar;
        this.b = i2;
        this.f805c = jVar;
    }

    public s0(RecyclerView recyclerView, int i2, ChatBotScreenFragment chatBotScreenFragment) {
        this.f804a = 4;
        this.f805c = recyclerView;
        this.b = i2;
        this.f806d = chatBotScreenFragment;
    }

    public s0(BottomSheetBehavior bottomSheetBehavior, View view, int i2) {
        this.f804a = 3;
        this.f806d = bottomSheetBehavior;
        this.f805c = view;
        this.b = i2;
    }
}
