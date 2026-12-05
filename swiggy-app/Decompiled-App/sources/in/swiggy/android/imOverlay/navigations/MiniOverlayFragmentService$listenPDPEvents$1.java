package in.swiggy.android.imOverlay.navigations;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.contextmenu.i;
import androidx.databinding.ObservableBoolean;
import androidx.recyclerview.widget.u;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.customisationsheets.sheets.viewmodels.h;
import in.swiggy.android.imOverlay.action.e;
import in.swiggy.android.imOverlay.action.f;
import in.swiggy.android.imOverlay.viewmodels.g;
import in.swiggy.android.instamart.utils.b;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mxn.grid.viewmodels.a0;
import in.swiggy.dls.im.componentkit.items.AutoScrollRecyclerView;
import in.swiggy.dls.im.componentkit.items.c0;
import in.swiggy.dls.im.componentkit.items.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.imOverlay.navigations.MiniOverlayFragmentService$listenPDPEvents$1", f = "MiniOverlayFragmentService.kt", l = {31}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MiniOverlayFragmentService$listenPDPEvents$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52668a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: in.swiggy.android.imOverlay.navigations.MiniOverlayFragmentService$listenPDPEvents$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.imOverlay.navigations.MiniOverlayFragmentService$listenPDPEvents$1$1", f = "MiniOverlayFragmentService.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/commons/utils/l;", "Lin/swiggy/android/imOverlay/action/f;", "it", "", "<anonymous>", "(Lin/swiggy/android/commons/utils/l;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<l, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f52669a;
        public final /* synthetic */ a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, d dVar) {
            super(2, dVar);
            this.b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f52669a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((l) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            a0 a0Var;
            a aVar = this.b;
            final g gVar = aVar.b;
            l lVar = (l) this.f52669a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            if (!lVar.b) {
                f fVar = (f) lVar.a();
                if (Intrinsics.e(fVar, in.swiggy.android.imOverlay.action.a.f52517a)) {
                    gVar.H.f(false);
                    gVar.I.f(true);
                    Variation variation = gVar.E;
                    if (variation != null) {
                        List<MediaItem> mediaItems = variation.getMediaItems();
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = mediaItems.iterator();
                        while (true) {
                            Object d0Var = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            MediaItem mediaItem = (MediaItem) it.next();
                            int type = mediaItem.getType();
                            if (type == com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_VIDEO.INSTANCE.f26880a) {
                                d0Var = new e0(mediaItem.getId(), new i(23, mediaItem, gVar), new kotlin.jvm.functions.c() { // from class: in.swiggy.android.imOverlay.viewmodels.e
                                    @Override // kotlin.jvm.functions.c
                                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                        Context context = (Context) obj2;
                                        String str = (String) obj3;
                                        String str2 = (String) obj4;
                                        context.getClass();
                                        str.getClass();
                                        str2.getClass();
                                        VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
                                        dagger.a aVar2 = gVar.f52720g;
                                        if (aVar2 == null) {
                                            Intrinsics.l("sharedPreferences");
                                            throw null;
                                        }
                                        Object obj5 = aVar2.get();
                                        obj5.getClass();
                                        return videoPlayerUtil.providesMediaSource(context, (SharedPreferences) obj5, str, str2);
                                    }
                                }, mediaItem.getThumbnailId(), gVar.Y, null, new h(26, gVar, mediaItem), 416);
                            } else if (type == com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_IMAGE.INSTANCE.f26880a) {
                                d0Var = new in.swiggy.dls.im.componentkit.items.d0(mediaItem.getId(), Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), null, 4);
                            }
                            if (d0Var != null) {
                                arrayList.add(d0Var);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            List<String> images = variation.getImages();
                            arrayList = new ArrayList(b0.q(images, 10));
                            Iterator<T> it2 = images.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(new in.swiggy.dls.im.componentkit.items.d0((String) it2.next(), Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), null, 4));
                            }
                        }
                        ArrayList arrayList2 = arrayList;
                        b.f(variation);
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) gVar.U.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar2 = (in.swiggy.android.dls.imageloading.g) gVar.V.getF87262a();
                        hVar.getClass();
                        gVar2.getClass();
                        boolean zIsEmpty = arrayList2.isEmpty();
                        in.swiggy.android.imOverlay.databinding.b bVar = aVar.f52671c;
                        if (zIsEmpty) {
                            AutoScrollRecyclerView autoScrollRecyclerView = bVar.C;
                            autoScrollRecyclerView.getClass();
                            autoScrollRecyclerView.setVisibility(4);
                        } else {
                            AutoScrollRecyclerView autoScrollRecyclerView2 = bVar.C;
                            autoScrollRecyclerView2.D0();
                            c0 c0Var = new c0(arrayList2, hVar, gVar2, autoScrollRecyclerView2.getHeight(), autoScrollRecyclerView2.getWidth(), null, new MiniOverlayFragmentService$setMediaItems$adapter$1(1, aVar, a.class, "handleCarouselItemVisibility", "handleCarouselItemVisibility(Lin/swiggy/dls/im/componentkit/items/ItemVisibilityHandle;)V", 0));
                            c0Var.f83774j = false;
                            autoScrollRecyclerView2.setAdapter(c0Var);
                            autoScrollRecyclerView2.setVisibility(0);
                            autoScrollRecyclerView2.l(new u(aVar, 12));
                        }
                        Variation variation2 = gVar.E;
                        if (variation2 != null && (a0Var = (a0) gVar.X.b) != null) {
                            List<MediaItem> mediaItems2 = variation2.getMediaItems();
                            a0Var.c((mediaItems2 != null ? mediaItems2.size() : 0) > 1);
                        }
                        ObservableBoolean observableBoolean = gVar.G;
                        observableBoolean.f(!observableBoolean.b);
                    }
                } else if (Intrinsics.e(fVar, in.swiggy.android.imOverlay.action.b.f52518a)) {
                    gVar.H.f(false);
                } else if (Intrinsics.e(fVar, e.f52521a)) {
                    gVar.H.f(true);
                    gVar.I.f(false);
                    g.Z3(gVar, 1);
                } else if (Intrinsics.e(fVar, in.swiggy.android.imOverlay.action.d.f52520a)) {
                    gVar.H.f(true);
                    gVar.I.f(false);
                    g.Z3(gVar, 2);
                } else if (Intrinsics.e(fVar, in.swiggy.android.imOverlay.action.c.f52519a)) {
                    aVar.f52670a.dismissAllowingStateLoss();
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniOverlayFragmentService$listenPDPEvents$1(a aVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new MiniOverlayFragmentService$listenPDPEvents$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MiniOverlayFragmentService$listenPDPEvents$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52668a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            a aVar = this.b;
            j0 j0Var = aVar.b.c0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(aVar, null);
            this.f52668a = 1;
            if (kotlinx.coroutines.flow.i.h(j0Var, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
