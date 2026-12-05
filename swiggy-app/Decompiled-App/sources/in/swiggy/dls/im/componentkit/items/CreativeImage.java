package in.swiggy.dls.im.componentkit.items;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import in.swiggy.android.commonsui.utils.AssetType;
import in.swiggy.android.dls.DLSLottieAnimationView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class CreativeImage extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f83722a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f83723c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeImage(Context context) {
        super(context);
        context.getClass();
        final int i2 = 0;
        this.b = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.im.componentkit.items.g
            public final /* synthetic */ CreativeImage b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                CreativeImage creativeImage = this.b;
                switch (i3) {
                    case 0:
                        return CreativeImage.d(creativeImage);
                    default:
                        return CreativeImage.b(creativeImage);
                }
            }
        });
        final int i3 = 1;
        this.f83723c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.im.componentkit.items.g
            public final /* synthetic */ CreativeImage b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                CreativeImage creativeImage = this.b;
                switch (i4) {
                    case 0:
                        return CreativeImage.d(creativeImage);
                    default:
                        return CreativeImage.b(creativeImage);
                }
            }
        });
    }

    public static void a(CreativeImage creativeImage, boolean z) {
        i iVar = creativeImage.f83722a;
        if ((iVar != null ? iVar.b : null) == CreativeAssetType.LOTTIE) {
            if (z) {
                creativeImage.getLottieView().j();
            } else {
                creativeImage.getLottieView().i();
            }
        }
    }

    public static DLSLottieAnimationView b(CreativeImage creativeImage) {
        Context context = creativeImage.getContext();
        context.getClass();
        DLSLottieAnimationView dLSLottieAnimationView = new DLSLottieAnimationView(context, null, 0, 6, null);
        dLSLottieAnimationView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return dLSLottieAnimationView;
    }

    public static void c(CreativeImage creativeImage, com.airbnb.lottie.j jVar) {
        creativeImage.getLottieView().setComposition(jVar);
    }

    public static ImageView d(CreativeImage creativeImage) {
        ImageView imageView = new ImageView(creativeImage.getContext());
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return imageView;
    }

    public static void e(CreativeImage creativeImage, i iVar, String str, Throwable th) {
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.commonsui.utils.f fVar = iVar.f83849g;
            if (fVar != null) {
                fVar.a(AssetType.LOTTIE, iVar.f83844a, new in.swiggy.android.commonsui.utils.c(th));
            }
        } catch (Throwable th2) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th2);
        }
        creativeImage.getLottieView().n(iVar.f83848f, str);
    }

    private final ImageView getImageView() {
        return (ImageView) this.b.getF87262a();
    }

    private final DLSLottieAnimationView getLottieView() {
        return (DLSLottieAnimationView) this.f83723c.getF87262a();
    }

    private final void setupImageView(i iVar) {
        in.swiggy.android.dls.imageloading.h hVar = iVar.f83846d;
        if (hVar != null) {
            String strB = hVar.b(getHeight(), getWidth(), iVar.f83844a);
            if (strB == null) {
                return;
            }
            in.swiggy.android.dls.imageloading.g gVar = iVar.f83847e;
            if (gVar != null) {
                gVar.a(strB, getImageView(), new in.swiggy.dls.componentkit.view.recycler.c(6));
            }
            getImageView().setScaleType(ImageView.ScaleType.FIT_XY);
            addView(getImageView());
        }
    }

    private final void setupLottieView(i iVar) {
        String str = iVar.f83844a + "_" + getHeight() + "_" + getWidth();
        com.airbnb.lottie.d0 d0VarA = com.airbnb.lottie.n.a(str, new com.airbnb.lottie.k(0, getContext(), iVar.f83844a, str), null);
        d0VarA.b(new com.swiggy.android.dw.renderer.view.ui.view.d(this, 7));
        d0VarA.a(new in.swiggy.android.commonsui.bindingadapters.k(d0VarA, this, iVar, str));
        DLSLottieAnimationView lottieView = getLottieView();
        lottieView.setScaleType(ImageView.ScaleType.FIT_XY);
        j jVar = iVar.f83845c;
        lottieView.setRepeatCount(jVar.f83852a);
        CreativeLottieRepeatMode creativeLottieRepeatMode = jVar.b;
        int i2 = creativeLottieRepeatMode == null ? -1 : h.b[creativeLottieRepeatMode.ordinal()];
        int i3 = 1;
        if (i2 != 1 && i2 == 2) {
            i3 = 2;
        }
        lottieView.setRepeatMode(i3);
        addView(getLottieView());
    }

    public final void setDataModel(i iVar) {
        removeAllViews();
        this.f83722a = iVar;
        if (iVar == null) {
            return;
        }
        CreativeAssetType creativeAssetType = iVar.b;
        int[] iArr = h.f83841a;
        int i2 = iArr[creativeAssetType.ordinal()];
        if (i2 == 1) {
            i iVar2 = this.f83722a;
            if ((iVar2 != null ? iVar2.f83847e : null) == null) {
                return;
            }
            if ((iVar2 != null ? iVar2.f83846d : null) == null) {
                return;
            }
        } else if (i2 != 2) {
            return;
        }
        i iVar3 = this.f83722a;
        if (iVar3 != null) {
            int i3 = iArr[iVar3.b.ordinal()];
            if (i3 == 1) {
                setupImageView(iVar3);
            } else if (i3 == 2) {
                setupLottieView(iVar3);
            } else {
                if (i3 == 3) {
                    return;
                }
                androidx.work.impl.model.p.j();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeImage(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        final int i2 = 0;
        this.b = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.im.componentkit.items.g
            public final /* synthetic */ CreativeImage b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                CreativeImage creativeImage = this.b;
                switch (i4) {
                    case 0:
                        return CreativeImage.d(creativeImage);
                    default:
                        return CreativeImage.b(creativeImage);
                }
            }
        });
        final int i3 = 1;
        this.f83723c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.im.componentkit.items.g
            public final /* synthetic */ CreativeImage b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                CreativeImage creativeImage = this.b;
                switch (i4) {
                    case 0:
                        return CreativeImage.d(creativeImage);
                    default:
                        return CreativeImage.b(creativeImage);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeImage(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        final int i3 = 0;
        this.b = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.im.componentkit.items.g
            public final /* synthetic */ CreativeImage b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                CreativeImage creativeImage = this.b;
                switch (i4) {
                    case 0:
                        return CreativeImage.d(creativeImage);
                    default:
                        return CreativeImage.b(creativeImage);
                }
            }
        });
        final int i4 = 1;
        this.f83723c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.im.componentkit.items.g
            public final /* synthetic */ CreativeImage b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                CreativeImage creativeImage = this.b;
                switch (i5) {
                    case 0:
                        return CreativeImage.d(creativeImage);
                    default:
                        return CreativeImage.b(creativeImage);
                }
            }
        });
    }
}
