package in.swiggy.android.mvvm;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.WindowManager;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes.dex */
public final class l implements in.swiggy.android.mvvm.services.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f57877a;

    public l(Context context) {
        context.getClass();
        this.f57877a = context;
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int a(int i2) {
        return this.f57877a.getColor(i2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String b(int i2) {
        return w.k(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, Integer.toHexString(this.f57877a.getColor(i2) & 16777215));
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String c(int i2) {
        try {
            InputStream inputStreamOpenRawResource = this.f57877a.getResources().openRawResource(i2);
            inputStreamOpenRawResource.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192);
            try {
                String strS = com.facebook.appevents.cloudbridge.c.S(bufferedReader);
                bufferedReader.close();
                return strS;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (IOException unused) {
            return "";
        }
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String d(int i2, Object... objArr) {
        String string = this.f57877a.getString(i2, Arrays.copyOf(objArr, objArr.length));
        string.getClass();
        return string;
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int e() {
        Resources resources = this.f57877a.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final Drawable f(int i2) {
        Drawable drawableQ = com.bumptech.glide.e.q(this.f57877a, i2);
        return drawableQ == null ? new ColorDrawable(0) : drawableQ;
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String g(Object[] objArr, int i2, int i3) {
        String quantityString = this.f57877a.getResources().getQuantityString(i2, i3, Arrays.copyOf(objArr, objArr.length));
        quantityString.getClass();
        return quantityString;
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String getString(int i2) {
        String string = this.f57877a.getString(i2);
        string.getClass();
        return string;
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final long h() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) this.f57877a.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final float i(int i2, int i3) {
        TypedArray typedArrayObtainStyledAttributes = new ContextThemeWrapper(this.f57877a, i3).obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        typedArrayObtainStyledAttributes.recycle();
        return dimension;
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String j(int i2, int i3) {
        String quantityString = this.f57877a.getResources().getQuantityString(i2, i3, Integer.valueOf(i3));
        quantityString.getClass();
        return quantityString;
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final float k(TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        Resources resources = this.f57877a.getResources();
        resources.getClass();
        return com.facebook.appevents.cloudbridge.c.v(textStyleV2, resources);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String l(int i2, int i3) {
        return String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(t(i2, i3))}, 1));
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int m(int i2) {
        return this.f57877a.getResources().getDimensionPixelOffset(i2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int n(int i2) {
        return this.f57877a.getResources().getDimensionPixelSize(i2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int o(int i2, String str) {
        int length = str.length() - 1;
        int i3 = 0;
        boolean z = false;
        while (i3 <= length) {
            boolean z2 = Intrinsics.f(str.charAt(!z ? i3 : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i3++;
            } else {
                z = true;
            }
        }
        int length2 = str.subSequence(i3, length + 1).toString().length();
        if (6 <= length2 && length2 < 10) {
            try {
                int length3 = str.length() - 1;
                int i4 = 0;
                boolean z3 = false;
                while (i4 <= length3) {
                    boolean z4 = Intrinsics.f(str.charAt(!z3 ? i4 : length3), 32) <= 0;
                    if (z3) {
                        if (!z4) {
                            break;
                        }
                        length3--;
                    } else if (z4) {
                        i4++;
                    } else {
                        z3 = true;
                    }
                }
                return Color.parseColor(str.subSequence(i4, length3 + 1).toString());
            } catch (Exception unused) {
            }
        }
        return i2;
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int p() {
        Context context = this.f57877a;
        try {
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                return context.getResources().getDimensionPixelSize(identifier);
            }
            return 0;
        } catch (Throwable unused) {
            return context.getResources().getDimensionPixelSize(i.default_status_bar_height);
        }
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int q() {
        Object systemService = this.f57877a.getSystemService("window");
        systemService.getClass();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        defaultDisplay.getClass();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final Uri r(int i2) {
        Uri.Builder builderScheme = new Uri.Builder().scheme("android.resource");
        Context context = this.f57877a;
        return builderScheme.authority(context.getResources().getResourcePackageName(i2)).appendPath(context.getResources().getResourceTypeName(i2)).appendPath(context.getResources().getResourceEntryName(i2)).build();
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final float s(int i2) {
        return this.f57877a.getResources().getDimension(i2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int t(int i2, int i3) {
        Context context = this.f57877a;
        TypedArray typedArrayObtainStyledAttributes = new ContextThemeWrapper(context, i3).obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return context.getColor(resourceId);
    }
}
