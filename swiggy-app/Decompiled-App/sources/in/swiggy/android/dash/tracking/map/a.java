package in.swiggy.android.dash.tracking.map;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commonsui.ui.j;
import in.swiggy.android.commonsui.ui.l;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f41308a;
    public WeakReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference f41309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakReference f41310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference f41311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f41312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WeakReference f41313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference f41314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference f41315i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public WeakReference f41316j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public WeakReference f41317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference f41318l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WeakReference f41319m;
    public WeakReference n;
    public final int o;
    public final int p;

    public a(Fragment fragment) {
        WindowManager windowManager;
        Display defaultDisplay;
        fragment.getClass();
        this.f41308a = fragment;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && (windowManager = activity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        this.p = displayMetrics.heightPixels;
        this.o = displayMetrics.widthPixels;
    }

    public static Bitmap a(View view) {
        view.measure(0, 0);
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1, PorterDuff.Mode.SRC_IN);
        Drawable background = view.getBackground();
        if (background != null) {
            background.draw(canvas);
        }
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final Bitmap b(int i2, String str) {
        LayoutInflater layoutInflater;
        View view;
        View view2;
        View view3;
        View view4;
        TextView textView;
        View view5;
        ImageView imageView;
        FragmentActivity activity = this.f41308a.getActivity();
        if (activity != null && (layoutInflater = activity.getLayoutInflater()) != null) {
            WeakReference weakReference = this.f41312f;
            if (weakReference == null || ((View) weakReference.get()) == null) {
                this.f41312f = new WeakReference(layoutInflater.inflate(l.custom_marker_eta, (ViewGroup) null, false));
                WeakReference weakReference2 = this.f41312f;
                this.f41313g = new WeakReference((weakReference2 == null || (view3 = (View) weakReference2.get()) == null) ? null : (ImageView) view3.findViewById(j.custom_marker_image));
                WeakReference weakReference3 = this.f41312f;
                this.f41314h = new WeakReference((weakReference3 == null || (view2 = (View) weakReference3.get()) == null) ? null : view2.findViewById(j.custom_marker_eta_text_root));
                WeakReference weakReference4 = this.f41312f;
                this.f41315i = new WeakReference((weakReference4 == null || (view = (View) weakReference4.get()) == null) ? null : (TextView) view.findViewById(j.custom_marker_eta_text));
            }
            WeakReference weakReference5 = this.f41313g;
            if (weakReference5 != null && (imageView = (ImageView) weakReference5.get()) != null) {
                imageView.setImageResource(i2);
            }
            boolean zE0 = com.bumptech.glide.d.e0(str);
            WeakReference weakReference6 = this.f41314h;
            if (zE0) {
                if (weakReference6 != null && (view5 = (View) weakReference6.get()) != null) {
                    view5.setVisibility(0);
                }
                WeakReference weakReference7 = this.f41315i;
                if (weakReference7 != null && (textView = (TextView) weakReference7.get()) != null) {
                    textView.setText(str);
                }
            } else if (weakReference6 != null && (view4 = (View) weakReference6.get()) != null) {
                view4.setVisibility(8);
            }
            WeakReference weakReference8 = this.f41312f;
            View view6 = weakReference8 != null ? (View) weakReference8.get() : null;
            if (view6 != null) {
                return a(view6);
            }
        }
        return null;
    }

    public final Bitmap c(Bitmap bitmap, String str) {
        LayoutInflater layoutInflater;
        View view;
        View view2;
        View view3;
        View view4;
        TextView textView;
        View view5;
        ImageView imageView;
        FragmentActivity activity = this.f41308a.getActivity();
        if (activity != null && (layoutInflater = activity.getLayoutInflater()) != null) {
            WeakReference weakReference = this.f41312f;
            if (weakReference == null || ((View) weakReference.get()) == null) {
                this.f41312f = new WeakReference(layoutInflater.inflate(l.custom_marker_eta, (ViewGroup) null, false));
                WeakReference weakReference2 = this.f41312f;
                this.f41313g = new WeakReference((weakReference2 == null || (view3 = (View) weakReference2.get()) == null) ? null : (ImageView) view3.findViewById(j.custom_marker_image));
                WeakReference weakReference3 = this.f41312f;
                this.f41314h = new WeakReference((weakReference3 == null || (view2 = (View) weakReference3.get()) == null) ? null : view2.findViewById(j.custom_marker_eta_text_root));
                WeakReference weakReference4 = this.f41312f;
                this.f41315i = new WeakReference((weakReference4 == null || (view = (View) weakReference4.get()) == null) ? null : (TextView) view.findViewById(j.custom_marker_eta_text));
            }
            WeakReference weakReference5 = this.f41313g;
            if (weakReference5 != null && (imageView = (ImageView) weakReference5.get()) != null) {
                imageView.setImageBitmap(bitmap);
            }
            boolean zE0 = com.bumptech.glide.d.e0(str);
            WeakReference weakReference6 = this.f41314h;
            if (zE0) {
                if (weakReference6 != null && (view5 = (View) weakReference6.get()) != null) {
                    view5.setVisibility(0);
                }
                WeakReference weakReference7 = this.f41315i;
                if (weakReference7 != null && (textView = (TextView) weakReference7.get()) != null) {
                    textView.setText(str);
                }
            } else if (weakReference6 != null && (view4 = (View) weakReference6.get()) != null) {
                view4.setVisibility(8);
            }
            WeakReference weakReference8 = this.f41312f;
            View view6 = weakReference8 != null ? (View) weakReference8.get() : null;
            if (view6 != null) {
                return a(view6);
            }
        }
        return null;
    }

    public final Bitmap d(int i2, String str) {
        LayoutInflater layoutInflater;
        View view;
        View view2;
        View view3;
        View view4;
        TextView textView;
        View view5;
        ImageView imageView;
        FragmentActivity activity = this.f41308a.getActivity();
        if (activity != null && (layoutInflater = activity.getLayoutInflater()) != null) {
            WeakReference weakReference = this.b;
            if (weakReference == null || ((View) weakReference.get()) == null) {
                this.b = new WeakReference(layoutInflater.inflate(l.custom_marker_label, (ViewGroup) null, false));
                WeakReference weakReference2 = this.b;
                this.f41309c = new WeakReference((weakReference2 == null || (view3 = (View) weakReference2.get()) == null) ? null : (ImageView) view3.findViewById(j.custom_marker_image));
                WeakReference weakReference3 = this.b;
                this.f41310d = new WeakReference((weakReference3 == null || (view2 = (View) weakReference3.get()) == null) ? null : view2.findViewById(j.custom_marker_label_text_root));
                WeakReference weakReference4 = this.b;
                this.f41311e = new WeakReference((weakReference4 == null || (view = (View) weakReference4.get()) == null) ? null : (TextView) view.findViewById(j.custom_marker_label_text));
            }
            WeakReference weakReference5 = this.f41309c;
            if (weakReference5 != null && (imageView = (ImageView) weakReference5.get()) != null) {
                imageView.setImageResource(i2);
            }
            boolean zE0 = com.bumptech.glide.d.e0(str);
            WeakReference weakReference6 = this.f41310d;
            if (zE0) {
                if (weakReference6 != null && (view5 = (View) weakReference6.get()) != null) {
                    view5.setVisibility(0);
                }
                WeakReference weakReference7 = this.f41311e;
                if (weakReference7 != null && (textView = (TextView) weakReference7.get()) != null) {
                    textView.setText(str);
                }
            } else if (weakReference6 != null && (view4 = (View) weakReference6.get()) != null) {
                view4.setVisibility(8);
            }
            WeakReference weakReference8 = this.b;
            View view6 = weakReference8 != null ? (View) weakReference8.get() : null;
            if (view6 != null) {
                return a(view6);
            }
        }
        return null;
    }

    public final Bitmap e(Bitmap bitmap, String str) {
        LayoutInflater layoutInflater;
        View view;
        View view2;
        View view3;
        View view4;
        TextView textView;
        View view5;
        ImageView imageView;
        FragmentActivity activity = this.f41308a.getActivity();
        if (activity != null && (layoutInflater = activity.getLayoutInflater()) != null) {
            WeakReference weakReference = this.b;
            if (weakReference == null || ((View) weakReference.get()) == null) {
                this.b = new WeakReference(layoutInflater.inflate(l.custom_marker_label, (ViewGroup) null, false));
                WeakReference weakReference2 = this.b;
                this.f41309c = new WeakReference((weakReference2 == null || (view3 = (View) weakReference2.get()) == null) ? null : (ImageView) view3.findViewById(j.custom_marker_image));
                WeakReference weakReference3 = this.b;
                this.f41310d = new WeakReference((weakReference3 == null || (view2 = (View) weakReference3.get()) == null) ? null : view2.findViewById(j.custom_marker_label_text_root));
                WeakReference weakReference4 = this.b;
                this.f41311e = new WeakReference((weakReference4 == null || (view = (View) weakReference4.get()) == null) ? null : (TextView) view.findViewById(j.custom_marker_label_text));
            }
            WeakReference weakReference5 = this.f41309c;
            if (weakReference5 != null && (imageView = (ImageView) weakReference5.get()) != null) {
                imageView.setImageBitmap(bitmap);
            }
            boolean zE0 = com.bumptech.glide.d.e0(str);
            WeakReference weakReference6 = this.f41310d;
            if (zE0) {
                if (weakReference6 != null && (view5 = (View) weakReference6.get()) != null) {
                    view5.setVisibility(0);
                }
                WeakReference weakReference7 = this.f41311e;
                if (weakReference7 != null && (textView = (TextView) weakReference7.get()) != null) {
                    textView.setText(str);
                }
            } else if (weakReference6 != null && (view4 = (View) weakReference6.get()) != null) {
                view4.setVisibility(4);
            }
            WeakReference weakReference8 = this.b;
            View view6 = weakReference8 != null ? (View) weakReference8.get() : null;
            if (view6 != null) {
                return a(view6);
            }
        }
        return null;
    }

    public final Bitmap f(String str) {
        LayoutInflater layoutInflater;
        View view;
        View view2;
        FragmentActivity activity = this.f41308a.getActivity();
        if (activity != null && (layoutInflater = activity.getLayoutInflater()) != null) {
            WeakReference weakReference = this.f41316j;
            if (weakReference == null || ((View) weakReference.get()) == null) {
                this.f41316j = new WeakReference(layoutInflater.inflate(l.custom_tag_marker, (ViewGroup) null, false));
            }
            WeakReference weakReference2 = this.f41316j;
            TextView textView = (weakReference2 == null || (view2 = (View) weakReference2.get()) == null) ? null : (TextView) view2.findViewById(j.tag_text);
            if (textView != null) {
                textView.setText(str.substring(0, 1));
            }
            WeakReference weakReference3 = this.f41316j;
            if (weakReference3 != null && (view = (View) weakReference3.get()) != null) {
                return a(view);
            }
        }
        return null;
    }
}
