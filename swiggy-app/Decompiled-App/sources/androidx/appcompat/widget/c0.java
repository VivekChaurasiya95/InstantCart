package androidx.appcompat.widget;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes3.dex */
public class c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f640d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f641a = 0;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f642c;

    public c0(EditText editText) {
        this.b = editText;
        f.b bVar = new f.b();
        bVar.f27420a = new in.swiggy.android.mndutils.m(editText);
        this.f642c = bVar;
    }

    public static boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    public KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((in.swiggy.android.mndutils.m) ((f.b) this.f642c).f27420a).getClass();
        if (keyListener instanceof androidx.emoji2.viewsintegration.e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new androidx.emoji2.viewsintegration.e(keyListener);
    }

    public void c(AttributeSet attributeSet, int i2) {
        int i3 = this.f641a;
        boolean z = true;
        View view = this.b;
        switch (i3) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) view;
                androidx.work.impl.model.z zVarJ = androidx.work.impl.model.z.J(absSeekBar.getContext(), attributeSet, f640d, i2);
                Drawable drawableU = zVarJ.u(0);
                if (drawableU != null) {
                    if (drawableU instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableU;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i4 = 0; i4 < numberOfFrames; i4++) {
                            Drawable drawableF = f(animationDrawable.getFrame(i4), true);
                            drawableF.setLevel(10000);
                            animationDrawable2.addFrame(drawableF, animationDrawable.getDuration(i4));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableU = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableU);
                }
                Drawable drawableU2 = zVarJ.u(1);
                if (drawableU2 != null) {
                    absSeekBar.setProgressDrawable(f(drawableU2, false));
                }
                zVarJ.K();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) view).getContext().obtainStyledAttributes(attributeSet, androidx.appcompat.j.AppCompatTextView, i2, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.j.AppCompatTextView_emojiCompatEnabled)) {
                        z = typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.AppCompatTextView_emojiCompatEnabled, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    e(z);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public androidx.emoji2.viewsintegration.b d(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        f.b bVar = (f.b) this.f642c;
        if (inputConnection == null) {
            bVar.getClass();
            inputConnection2 = null;
        } else {
            in.swiggy.android.mndutils.m mVar = (in.swiggy.android.mndutils.m) bVar.f27420a;
            mVar.getClass();
            if (!(inputConnection instanceof androidx.emoji2.viewsintegration.b)) {
                inputConnection = new androidx.emoji2.viewsintegration.b(editorInfo, inputConnection, (EditText) mVar.b);
            }
            inputConnection2 = inputConnection;
        }
        return (androidx.emoji2.viewsintegration.b) inputConnection2;
    }

    public void e(boolean z) {
        androidx.emoji2.viewsintegration.i iVar = (androidx.emoji2.viewsintegration.i) ((in.swiggy.android.mndutils.m) ((f.b) this.f642c).f27420a).f57184c;
        if (iVar.f10619c != z) {
            if (iVar.b != null) {
                androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
                androidx.emoji2.viewsintegration.h hVar = iVar.b;
                iVarA.getClass();
                in.swiggy.android.feature.logout.a.n(hVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = iVarA.f10572a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    iVarA.b.remove(hVar);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            iVar.f10619c = z;
            if (z) {
                androidx.emoji2.viewsintegration.i.a(iVar.f10618a, androidx.emoji2.text.i.a().c());
            }
        }
    }

    public Drawable f(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.f642c) == null) {
                this.f642c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            int id = layerDrawable.getId(i2);
            drawableArr[i2] = f(layerDrawable.getDrawable(i2), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i3 = 0; i3 < numberOfLayers; i3++) {
            layerDrawable2.setId(i3, layerDrawable.getId(i3));
            layerDrawable2.setLayerGravity(i3, layerDrawable.getLayerGravity(i3));
            layerDrawable2.setLayerWidth(i3, layerDrawable.getLayerWidth(i3));
            layerDrawable2.setLayerHeight(i3, layerDrawable.getLayerHeight(i3));
            layerDrawable2.setLayerInsetLeft(i3, layerDrawable.getLayerInsetLeft(i3));
            layerDrawable2.setLayerInsetRight(i3, layerDrawable.getLayerInsetRight(i3));
            layerDrawable2.setLayerInsetTop(i3, layerDrawable.getLayerInsetTop(i3));
            layerDrawable2.setLayerInsetBottom(i3, layerDrawable.getLayerInsetBottom(i3));
            layerDrawable2.setLayerInsetStart(i3, layerDrawable.getLayerInsetStart(i3));
            layerDrawable2.setLayerInsetEnd(i3, layerDrawable.getLayerInsetEnd(i3));
        }
        return layerDrawable2;
    }

    public c0(AbsSeekBar absSeekBar) {
        this.b = absSeekBar;
    }
}
