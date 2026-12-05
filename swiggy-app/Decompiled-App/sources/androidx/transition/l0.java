package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.x0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l0 extends v {
    public static final String[] D = {"android:visibility:visibility", "android:visibility:parent"};
    public int C = 3;

    public static void J(d0 d0Var) {
        View view = d0Var.b;
        int visibility = view.getVisibility();
        HashMap map = d0Var.f12085a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static k0 K(d0 d0Var, d0 d0Var2) {
        k0 k0Var = new k0();
        k0Var.f12118a = false;
        k0Var.b = false;
        if (d0Var != null) {
            HashMap map = d0Var.f12085a;
            if (map.containsKey("android:visibility:visibility")) {
                k0Var.f12119c = ((Integer) map.get("android:visibility:visibility")).intValue();
                k0Var.f12121e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                k0Var.f12119c = -1;
                k0Var.f12121e = null;
            }
        } else {
            k0Var.f12119c = -1;
            k0Var.f12121e = null;
        }
        if (d0Var2 != null) {
            HashMap map2 = d0Var2.f12085a;
            if (map2.containsKey("android:visibility:visibility")) {
                k0Var.f12120d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                k0Var.f12122f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                k0Var.f12120d = -1;
                k0Var.f12122f = null;
            }
        } else {
            k0Var.f12120d = -1;
            k0Var.f12122f = null;
        }
        if (d0Var != null && d0Var2 != null) {
            int i2 = k0Var.f12119c;
            int i3 = k0Var.f12120d;
            if (i2 != i3 || k0Var.f12121e != k0Var.f12122f) {
                if (i2 != i3) {
                    if (i2 == 0) {
                        k0Var.b = false;
                        k0Var.f12118a = true;
                        return k0Var;
                    }
                    if (i3 == 0) {
                        k0Var.b = true;
                        k0Var.f12118a = true;
                        return k0Var;
                    }
                } else {
                    if (k0Var.f12122f == null) {
                        k0Var.b = false;
                        k0Var.f12118a = true;
                        return k0Var;
                    }
                    if (k0Var.f12121e == null) {
                        k0Var.b = true;
                        k0Var.f12118a = true;
                        return k0Var;
                    }
                }
            }
        } else {
            if (d0Var == null && k0Var.f12120d == 0) {
                k0Var.b = true;
                k0Var.f12118a = true;
                return k0Var;
            }
            if (d0Var2 == null && k0Var.f12119c == 0) {
                k0Var.b = false;
                k0Var.f12118a = true;
            }
        }
        return k0Var;
    }

    public abstract ObjectAnimator L(ViewGroup viewGroup, View view, d0 d0Var, d0 d0Var2);

    public abstract ObjectAnimator M(ViewGroup viewGroup, View view, d0 d0Var, d0 d0Var2);

    @Override // androidx.transition.v
    public void d(d0 d0Var) {
        J(d0Var);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:61:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0134  */
    /* JADX WARN: Code duplicated, block: B:65:0x013c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:69:0x016e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x0203  */
    /* JADX WARN: Code duplicated, block: B:86:0x020a  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (K(n(r5, false), r(r5, false)).f12118a != false) goto L9;
     */
    @Override // androidx.transition.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator k(ViewGroup viewGroup, d0 d0Var, d0 d0Var2) {
        boolean z;
        View view;
        int i2;
        char c2;
        int i3;
        View view2;
        Animator animator;
        View view3;
        View view4;
        int id;
        ImageView imageView;
        boolean zIsAttachedToWindow;
        boolean z2;
        ViewGroup viewGroup2;
        int i4;
        int iRound;
        Bitmap bitmapCreateBitmap;
        k0 k0VarK = K(d0Var, d0Var2);
        if (k0VarK.f12118a && (k0VarK.f12121e != null || k0VarK.f12122f != null)) {
            int i5 = 1;
            if (!k0VarK.b) {
                int i6 = k0VarK.f12120d;
                if ((this.C & 2) == 2 && d0Var != null) {
                    View view5 = d0Var.b;
                    View view6 = d0Var2 != null ? d0Var2.b : null;
                    View view7 = (View) view5.getTag(m.save_overlay_view);
                    if (view7 != null) {
                        i2 = i6;
                        c2 = 1;
                        i3 = 0;
                        view3 = null;
                        animator = null;
                    } else {
                        if (view6 == null || view6.getParent() == null) {
                            if (view6 != null) {
                                z = false;
                            }
                            view = null;
                            if (!z) {
                                i2 = i6;
                                c2 = 1;
                                i3 = 0;
                                view2 = view;
                                animator = null;
                                view7 = view6;
                                i5 = i3;
                                view3 = view2;
                            } else if (view5.getParent() == null) {
                                i2 = i6;
                                c2 = 1;
                                i5 = 0;
                                i3 = 0;
                                view3 = view;
                                animator = null;
                                view7 = view5;
                            } else {
                                if (view5.getParent() instanceof View) {
                                    view4 = (View) view5.getParent();
                                    if (K(r(view4, true), n(view4, true)).f12118a) {
                                        i2 = i6;
                                        c2 = 1;
                                        i3 = 0;
                                        view2 = view;
                                        animator = null;
                                        id = view4.getId();
                                        if (view4.getParent() == null && id != -1) {
                                            viewGroup.findViewById(id);
                                        }
                                    } else {
                                        boolean z3 = c0.f12078a;
                                        Matrix matrix = new Matrix();
                                        matrix.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                        g0 g0Var = f0.f12095a;
                                        g0Var.J(view5, matrix);
                                        g0Var.K(viewGroup, matrix);
                                        RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view5.getWidth(), view5.getHeight());
                                        matrix.mapRect(rectF);
                                        int iRound2 = Math.round(rectF.left);
                                        int iRound3 = Math.round(rectF.top);
                                        int iRound4 = Math.round(rectF.right);
                                        animator = null;
                                        int iRound5 = Math.round(rectF.bottom);
                                        c2 = 1;
                                        i3 = 0;
                                        imageView = new ImageView(view5.getContext());
                                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        zIsAttachedToWindow = view5.isAttachedToWindow();
                                        if (viewGroup == null && viewGroup.isAttachedToWindow()) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (zIsAttachedToWindow) {
                                            viewGroup2 = null;
                                            i4 = 0;
                                        } else {
                                            if (z2) {
                                                viewGroup2 = (ViewGroup) view5.getParent();
                                                int iIndexOfChild = viewGroup2.indexOfChild(view5);
                                                x0.b(viewGroup, view5);
                                                i4 = iIndexOfChild;
                                            } else {
                                                i2 = i6;
                                                view2 = view;
                                                bitmapCreateBitmap = null;
                                            }
                                            if (bitmapCreateBitmap != null) {
                                                imageView.setImageBitmap(bitmapCreateBitmap);
                                            }
                                            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                            imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                            view7 = imageView;
                                        }
                                        view2 = view;
                                        iRound = Math.round(rectF.width());
                                        i2 = i6;
                                        int iRound6 = Math.round(rectF.height());
                                        if (iRound > 0 || iRound6 <= 0) {
                                            bitmapCreateBitmap = null;
                                        } else {
                                            float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound6));
                                            int iRound7 = Math.round(iRound * fMin);
                                            int iRound8 = Math.round(iRound6 * fMin);
                                            matrix.postTranslate(-rectF.left, -rectF.top);
                                            matrix.postScale(fMin, fMin);
                                            if (c0.f12078a) {
                                                Picture picture = new Picture();
                                                Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
                                                canvasBeginRecording.concat(matrix);
                                                view5.draw(canvasBeginRecording);
                                                picture.endRecording();
                                                bitmapCreateBitmap = androidx.compose.foundation.text.contextmenu.internal.z.n(picture);
                                            } else {
                                                bitmapCreateBitmap = Bitmap.createBitmap(iRound7, iRound8, Bitmap.Config.ARGB_8888);
                                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                                canvas.concat(matrix);
                                                view5.draw(canvas);
                                            }
                                        }
                                        if (!zIsAttachedToWindow) {
                                            viewGroup.getOverlay().remove(view5);
                                            viewGroup2.addView(view5, i4);
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                        imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                        view7 = imageView;
                                    }
                                    i5 = i3;
                                    view3 = view2;
                                } else {
                                    i2 = i6;
                                    c2 = 1;
                                    i3 = 0;
                                    view2 = view;
                                    animator = null;
                                }
                                view7 = view6;
                                i5 = i3;
                                view3 = view2;
                            }
                        } else {
                            if (i6 == 4 || view5 == view6) {
                                z = false;
                                view = view6;
                                view6 = null;
                            }
                            if (!z) {
                                i2 = i6;
                                c2 = 1;
                                i3 = 0;
                                view2 = view;
                                animator = null;
                                view7 = view6;
                                i5 = i3;
                                view3 = view2;
                            } else if (view5.getParent() == null) {
                                i2 = i6;
                                c2 = 1;
                                i5 = 0;
                                i3 = 0;
                                view3 = view;
                                animator = null;
                                view7 = view5;
                            } else {
                                if (view5.getParent() instanceof View) {
                                    view4 = (View) view5.getParent();
                                    if (K(r(view4, true), n(view4, true)).f12118a) {
                                        boolean z4 = c0.f12078a;
                                        Matrix matrix2 = new Matrix();
                                        matrix2.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                        g0 g0Var2 = f0.f12095a;
                                        g0Var2.J(view5, matrix2);
                                        g0Var2.K(viewGroup, matrix2);
                                        RectF rectF2 = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view5.getWidth(), view5.getHeight());
                                        matrix2.mapRect(rectF2);
                                        int iRound9 = Math.round(rectF2.left);
                                        int iRound10 = Math.round(rectF2.top);
                                        int iRound11 = Math.round(rectF2.right);
                                        animator = null;
                                        int iRound12 = Math.round(rectF2.bottom);
                                        c2 = 1;
                                        i3 = 0;
                                        imageView = new ImageView(view5.getContext());
                                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        zIsAttachedToWindow = view5.isAttachedToWindow();
                                        if (viewGroup == null) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        if (zIsAttachedToWindow) {
                                            if (z2) {
                                                i2 = i6;
                                                view2 = view;
                                                bitmapCreateBitmap = null;
                                            } else {
                                                viewGroup2 = (ViewGroup) view5.getParent();
                                                int iIndexOfChild2 = viewGroup2.indexOfChild(view5);
                                                x0.b(viewGroup, view5);
                                                i4 = iIndexOfChild2;
                                            }
                                            if (bitmapCreateBitmap != null) {
                                                imageView.setImageBitmap(bitmapCreateBitmap);
                                            }
                                            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound11 - iRound9, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound12 - iRound10, 1073741824));
                                            imageView.layout(iRound9, iRound10, iRound11, iRound12);
                                            view7 = imageView;
                                        } else {
                                            viewGroup2 = null;
                                            i4 = 0;
                                        }
                                        view2 = view;
                                        iRound = Math.round(rectF2.width());
                                        i2 = i6;
                                        int iRound13 = Math.round(rectF2.height());
                                        if (iRound > 0) {
                                            bitmapCreateBitmap = null;
                                        } else {
                                            bitmapCreateBitmap = null;
                                        }
                                        if (!zIsAttachedToWindow) {
                                            viewGroup.getOverlay().remove(view5);
                                            viewGroup2.addView(view5, i4);
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound11 - iRound9, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound12 - iRound10, 1073741824));
                                        imageView.layout(iRound9, iRound10, iRound11, iRound12);
                                        view7 = imageView;
                                    } else {
                                        i2 = i6;
                                        c2 = 1;
                                        i3 = 0;
                                        view2 = view;
                                        animator = null;
                                        id = view4.getId();
                                        if (view4.getParent() == null) {
                                            viewGroup.findViewById(id);
                                        }
                                    }
                                    i5 = i3;
                                    view3 = view2;
                                } else {
                                    i2 = i6;
                                    c2 = 1;
                                    i3 = 0;
                                    view2 = view;
                                    animator = null;
                                }
                                view7 = view6;
                                i5 = i3;
                                view3 = view2;
                            }
                        }
                        z = true;
                        view6 = null;
                        view = null;
                        if (!z) {
                            i2 = i6;
                            c2 = 1;
                            i3 = 0;
                            view2 = view;
                            animator = null;
                            view7 = view6;
                            i5 = i3;
                            view3 = view2;
                        } else if (view5.getParent() == null) {
                            i2 = i6;
                            c2 = 1;
                            i5 = 0;
                            i3 = 0;
                            view3 = view;
                            animator = null;
                            view7 = view5;
                        } else {
                            if (view5.getParent() instanceof View) {
                                view4 = (View) view5.getParent();
                                if (K(r(view4, true), n(view4, true)).f12118a) {
                                    boolean z5 = c0.f12078a;
                                    Matrix matrix3 = new Matrix();
                                    matrix3.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                    g0 g0Var3 = f0.f12095a;
                                    g0Var3.J(view5, matrix3);
                                    g0Var3.K(viewGroup, matrix3);
                                    RectF rectF3 = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view5.getWidth(), view5.getHeight());
                                    matrix3.mapRect(rectF3);
                                    int iRound14 = Math.round(rectF3.left);
                                    int iRound15 = Math.round(rectF3.top);
                                    int iRound16 = Math.round(rectF3.right);
                                    animator = null;
                                    int iRound17 = Math.round(rectF3.bottom);
                                    c2 = 1;
                                    i3 = 0;
                                    imageView = new ImageView(view5.getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    zIsAttachedToWindow = view5.isAttachedToWindow();
                                    if (viewGroup == null) {
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                    }
                                    if (zIsAttachedToWindow) {
                                        if (z2) {
                                            i2 = i6;
                                            view2 = view;
                                            bitmapCreateBitmap = null;
                                        } else {
                                            viewGroup2 = (ViewGroup) view5.getParent();
                                            int iIndexOfChild3 = viewGroup2.indexOfChild(view5);
                                            x0.b(viewGroup, view5);
                                            i4 = iIndexOfChild3;
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound16 - iRound14, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound17 - iRound15, 1073741824));
                                        imageView.layout(iRound14, iRound15, iRound16, iRound17);
                                        view7 = imageView;
                                    } else {
                                        viewGroup2 = null;
                                        i4 = 0;
                                    }
                                    view2 = view;
                                    iRound = Math.round(rectF3.width());
                                    i2 = i6;
                                    int iRound18 = Math.round(rectF3.height());
                                    if (iRound > 0) {
                                        bitmapCreateBitmap = null;
                                    } else {
                                        bitmapCreateBitmap = null;
                                    }
                                    if (!zIsAttachedToWindow) {
                                        viewGroup.getOverlay().remove(view5);
                                        viewGroup2.addView(view5, i4);
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound16 - iRound14, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound17 - iRound15, 1073741824));
                                    imageView.layout(iRound14, iRound15, iRound16, iRound17);
                                    view7 = imageView;
                                } else {
                                    i2 = i6;
                                    c2 = 1;
                                    i3 = 0;
                                    view2 = view;
                                    animator = null;
                                    id = view4.getId();
                                    if (view4.getParent() == null) {
                                        viewGroup.findViewById(id);
                                    }
                                }
                                i5 = i3;
                                view3 = view2;
                            } else {
                                i2 = i6;
                                c2 = 1;
                                i3 = 0;
                                view2 = view;
                                animator = null;
                            }
                            view7 = view6;
                            i5 = i3;
                            view3 = view2;
                        }
                    }
                    if (view7 == null) {
                        if (view3 == null) {
                            return animator;
                        }
                        int visibility = view3.getVisibility();
                        f0.b(view3, i3);
                        ObjectAnimator objectAnimatorM = M(viewGroup, view3, d0Var, d0Var2);
                        if (objectAnimatorM == null) {
                            f0.b(view3, visibility);
                            return objectAnimatorM;
                        }
                        i0 i0Var = new i0(view3, i2);
                        objectAnimatorM.addListener(i0Var);
                        o().a(i0Var);
                        return objectAnimatorM;
                    }
                    if (i5 == 0) {
                        int[] iArr = (int[]) d0Var.f12085a.get("android:visibility:screenLocation");
                        int i7 = iArr[i3];
                        int i8 = iArr[c2];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr2);
                        view7.offsetLeftAndRight((i7 - iArr2[i3]) - view7.getLeft());
                        view7.offsetTopAndBottom((i8 - iArr2[c2]) - view7.getTop());
                        x0.b(viewGroup, view7);
                    }
                    ObjectAnimator objectAnimatorM2 = M(viewGroup, view7, d0Var, d0Var2);
                    if (i5 == 0) {
                        if (objectAnimatorM2 == null) {
                            viewGroup.getOverlay().remove(view7);
                            return objectAnimatorM2;
                        }
                        view5.setTag(m.save_overlay_view, view7);
                        j0 j0Var = new j0(this, viewGroup, view7, view5);
                        objectAnimatorM2.addListener(j0Var);
                        objectAnimatorM2.addPauseListener(j0Var);
                        o().a(j0Var);
                    }
                    return objectAnimatorM2;
                }
            } else if ((this.C & 1) == 1 && d0Var2 != null) {
                View view8 = d0Var2.b;
                if (d0Var == null) {
                    View view9 = (View) view8.getParent();
                }
                return L(viewGroup, view8, d0Var, d0Var2);
            }
        }
        return null;
    }

    @Override // androidx.transition.v
    public final String[] q() {
        return D;
    }

    @Override // androidx.transition.v
    public final boolean s(d0 d0Var, d0 d0Var2) {
        if (d0Var == null && d0Var2 == null) {
            return false;
        }
        if (d0Var != null && d0Var2 != null && d0Var2.f12085a.containsKey("android:visibility:visibility") != d0Var.f12085a.containsKey("android:visibility:visibility")) {
            return false;
        }
        k0 k0VarK = K(d0Var, d0Var2);
        if (k0VarK.f12118a) {
            return k0VarK.f12119c == 0 || k0VarK.f12120d == 0;
        }
        return false;
    }
}
