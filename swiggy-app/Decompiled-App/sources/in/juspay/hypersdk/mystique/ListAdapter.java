package in.juspay.hypersdk.mystique;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.m;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hypersdk.core.DuiCallback;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.core.Renderer;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class ListAdapter extends BaseAdapter {
    private Context context;
    private float density;
    private final DuiCallback duiCallback;
    private JSONArray holderData;
    private JSONObject itemView;
    private Renderer renderer;
    private JSONArray rowData;
    private BitmapCache bitmapCache = BitmapCache.getInstance();
    private LruCache<String, Integer> colorCache = new LruCache<>(20);
    private LruCache<String, Drawable> drawableCache = new LruCache<>(50);
    private LruCache<String, Typeface> typefaceCache = new LruCache<>(20);
    private LruCache<String, Integer> typefaceWeightCache = new LruCache<>(20);

    public class Holder {
        View[] views;

        public Holder(View view) {
            this.views = new View[ListAdapter.this.holderData.length()];
            for (int i2 = 0; i2 < ListAdapter.this.holderData.length(); i2++) {
                try {
                    this.views[i2] = view.findViewById(ListAdapter.this.holderData.getJSONObject(i2).getInt("id"));
                } catch (JSONException unused) {
                }
            }
        }
    }

    public ListAdapter(Context context, Renderer renderer, JSONObject jSONObject, JSONArray jSONArray, JSONArray jSONArray2, DuiCallback duiCallback) {
        this.renderer = renderer;
        this.rowData = jSONArray2;
        this.itemView = jSONObject;
        this.holderData = jSONArray;
        this.duiCallback = duiCallback;
        this.context = context;
        this.density = context.getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c0 A[Catch: Exception -> 0x00cc, TryCatch #0 {Exception -> 0x00cc, blocks: (B:43:0x00b3, B:45:0x00c0, B:47:0x00c8, B:51:0x00da, B:54:0x00e4, B:50:0x00ce), top: B:60:0x00b3, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ce A[Catch: Exception -> 0x00cc, TryCatch #0 {Exception -> 0x00cc, blocks: (B:43:0x00b3, B:45:0x00c0, B:47:0x00c8, B:51:0x00da, B:54:0x00e4, B:50:0x00ce), top: B:60:0x00b3, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0004 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void applyUpdate(View view, JSONObject jSONObject, JSONObject jSONObject2, int i2) {
        JSONObject jSONObject3;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String string = getString(jSONObject2, getString(jSONObject, next, ""), getDefault(next, getString(jSONObject, next, "")));
            try {
                switch (next.hashCode()) {
                    case -1550943582:
                        if (!next.equals("fontStyle")) {
                            try {
                                jSONObject3 = new JSONObject();
                                if (!next.equals("ocl") || next.equals("rj")) {
                                    jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                                } else {
                                    jSONObject3.put(next, string);
                                }
                                if (this.duiCallback.getInflateView() != null && string != null) {
                                    this.duiCallback.getInflateView().putInState("view", view);
                                    this.duiCallback.getInflateView().parseKeys(next, jSONObject3, view, false);
                                }
                            } catch (Exception e2) {
                                this.duiCallback.getLogger().e("Error while adding properties to list item", e2.toString());
                            }
                        } else {
                            setFontStyle(view, string);
                        }
                        break;
                    case -1351902487:
                        if (!next.equals("onClick")) {
                            jSONObject3 = new JSONObject();
                            if (next.equals("ocl")) {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            } else {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            }
                            if (this.duiCallback.getInflateView() != null) {
                            }
                        } else {
                            setClickListener(view, string, i2);
                        }
                        break;
                    case -1332194002:
                        if (!next.equals(AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME)) {
                            jSONObject3 = new JSONObject();
                            if (next.equals("ocl")) {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            } else {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            }
                            if (this.duiCallback.getInflateView() != null) {
                            }
                        } else {
                            setBackground(view, string);
                        }
                        break;
                    case -1003668786:
                        if (!next.equals("textSize")) {
                            jSONObject3 = new JSONObject();
                            if (next.equals("ocl")) {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            } else {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            }
                            if (this.duiCallback.getInflateView() != null) {
                            }
                        } else {
                            setTextSize(view, string);
                        }
                        break;
                    case -859610604:
                        if (!next.equals("imageUrl")) {
                            jSONObject3 = new JSONObject();
                            if (next.equals("ocl")) {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            } else {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            }
                            if (this.duiCallback.getInflateView() != null) {
                            }
                        } else {
                            setImage(view, string);
                        }
                        break;
                    case 3556653:
                        if (!next.equals(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                            jSONObject3 = new JSONObject();
                            if (next.equals("ocl")) {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            } else {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            }
                            if (this.duiCallback.getInflateView() != null) {
                            }
                        } else {
                            setText(view, string);
                        }
                        break;
                    case 92909918:
                        if (!next.equals("alpha")) {
                            jSONObject3 = new JSONObject();
                            if (next.equals("ocl")) {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            } else {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            }
                            if (this.duiCallback.getInflateView() != null) {
                            }
                        } else {
                            setAlpha(view, string);
                        }
                        break;
                    case 94842723:
                        if (!next.equals("color")) {
                            jSONObject3 = new JSONObject();
                            if (next.equals("ocl")) {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            } else {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            }
                            if (this.duiCallback.getInflateView() != null) {
                            }
                        } else {
                            setTextColor(view, string);
                        }
                        break;
                    case 583595847:
                        if (!next.equals("cornerRadius")) {
                            jSONObject3 = new JSONObject();
                            if (next.equals("ocl")) {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            } else {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            }
                            if (this.duiCallback.getInflateView() != null) {
                            }
                        } else {
                            setCornerRadius(view, string);
                        }
                        break;
                    case 908612063:
                        if (!next.equals("packageIcon")) {
                            jSONObject3 = new JSONObject();
                            if (next.equals("ocl")) {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            } else {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            }
                            if (this.duiCallback.getInflateView() != null) {
                            }
                        } else {
                            setPackageIcon(view, string);
                        }
                        break;
                    case 1941332754:
                        if (!next.equals("visibility")) {
                            jSONObject3 = new JSONObject();
                            if (next.equals("ocl")) {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            } else {
                                jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                            }
                            if (this.duiCallback.getInflateView() != null) {
                            }
                        } else {
                            setVisibility(view, string);
                        }
                        break;
                    default:
                        jSONObject3 = new JSONObject();
                        if (next.equals("ocl")) {
                            jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                        } else {
                            jSONObject3.put(next, getArray(jSONObject2, getString(jSONObject, next, ""), null));
                        }
                        if (this.duiCallback.getInflateView() != null) {
                        }
                        break;
                }
            } catch (Exception unused) {
            }
        }
    }

    private View createView() {
        try {
            return this.renderer.createView(this.itemView);
        } catch (Exception unused) {
            return null;
        }
    }

    private JSONArray getArray(JSONObject jSONObject, String str, JSONArray jSONArray) {
        try {
            return jSONObject.getJSONArray(str);
        } catch (Exception unused) {
            return jSONArray;
        }
    }

    private float[] getCorners(String[] strArr) {
        float[] fArr = new float[8];
        int i2 = 0;
        float f2 = Float.parseFloat(strArr[0]);
        for (int i3 = 1; i3 < strArr.length; i3++) {
            if (Boolean.parseBoolean(strArr[i3])) {
                int i4 = i2 + 1;
                fArr[i2] = f2;
                i2 += 2;
                fArr[i4] = f2;
            } else {
                i2 += 2;
            }
        }
        return fArr;
    }

    private String getDefault(String str, String str2) {
        if (str.equals("onClick")) {
            return str2;
        }
        return null;
    }

    private String getString(JSONObject jSONObject, String str, String str2) {
        try {
            return jSONObject.getString(str);
        } catch (Exception unused) {
            return str2;
        }
    }

    private void setAlpha(View view, String str) {
        view.setAlpha(Float.parseFloat(str));
    }

    private void setBackground(View view, String str) {
        if (str == null) {
            if (view.getBackground() instanceof GradientDrawable) {
                ((GradientDrawable) view.getBackground()).setColor(0);
            } else {
                view.setBackgroundDrawable(null);
            }
            view.setBackgroundDrawable(null);
            return;
        }
        Integer numValueOf = this.colorCache.get(str);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(Color.parseColor(str));
            this.colorCache.put(str, numValueOf);
        }
        Drawable background = view.getBackground();
        if (background == null || ((background instanceof ColorDrawable) && ((ColorDrawable) background).getColor() != numValueOf.intValue())) {
            view.setBackgroundColor(numValueOf.intValue());
        } else if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(numValueOf.intValue());
        }
    }

    private void setClickListener(View view, final String str, final int i2) {
        view.setOnClickListener(new View.OnClickListener() { // from class: in.juspay.hypersdk.mystique.ListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ListAdapter.this.duiCallback.addJsToWebView("window.callUICallback('" + str + "'," + i2 + ");");
            }
        });
    }

    private void setCornerRadius(View view, String str) {
        GradientDrawable gradientDrawable;
        if (str != null) {
            String[] strArrSplit = str.split(",");
            float[] corners = new float[8];
            if (strArrSplit.length > 0) {
                try {
                    if (strArrSplit.length == 1) {
                        corners[0] = Float.parseFloat(strArrSplit[0]);
                    } else {
                        corners = getCorners(strArrSplit);
                    }
                    Drawable background = view.getBackground();
                    if (background instanceof ColorDrawable) {
                        gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(((ColorDrawable) background).getColor());
                        view.setBackground(gradientDrawable);
                    } else {
                        gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                    }
                    if (gradientDrawable != null) {
                        if (strArrSplit.length == 1) {
                            gradientDrawable.setCornerRadius(corners[0]);
                        } else {
                            gradientDrawable.setCornerRadii(corners);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX WARN: Code duplicated, block: B:89:0x018c A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:5:0x0012, B:7:0x002a, B:10:0x0032, B:14:0x003d, B:17:0x0043, B:19:0x004b, B:21:0x0057, B:87:0x0185, B:89:0x018c, B:91:0x0199, B:43:0x009a, B:64:0x00d5, B:66:0x00de, B:67:0x00e7, B:50:0x00ae, B:53:0x00b8, B:56:0x00c2, B:68:0x00ec, B:71:0x00f6, B:73:0x0102, B:74:0x010b, B:76:0x0111, B:77:0x0122, B:79:0x012a, B:82:0x0154, B:84:0x015e, B:28:0x0071, B:31:0x007b, B:34:0x0085, B:85:0x0167), top: B:95:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0199 A[Catch: Exception -> 0x003a, TRY_LEAVE, TryCatch #0 {Exception -> 0x003a, blocks: (B:5:0x0012, B:7:0x002a, B:10:0x0032, B:14:0x003d, B:17:0x0043, B:19:0x004b, B:21:0x0057, B:87:0x0185, B:89:0x018c, B:91:0x0199, B:43:0x009a, B:64:0x00d5, B:66:0x00de, B:67:0x00e7, B:50:0x00ae, B:53:0x00b8, B:56:0x00c2, B:68:0x00ec, B:71:0x00f6, B:73:0x0102, B:74:0x010b, B:76:0x0111, B:77:0x0122, B:79:0x012a, B:82:0x0154, B:84:0x015e, B:28:0x0071, B:31:0x007b, B:34:0x0085, B:85:0x0167), top: B:95:0x0012 }] */
    private void setFontStyle(View view, String str) {
        Typeface typefaceCreateFromAsset;
        byte b;
        Typeface typefaceCreate;
        Integer num = 0;
        if (view instanceof TextView) {
            try {
                TextView textView = (TextView) view;
                boolean zContains = str.contains(",");
                Integer num2 = this.typefaceWeightCache.get(str);
                Typeface font = this.typefaceCache.get(str);
                if (font != null) {
                    if (textView.getTypeface() != font) {
                        if (num2 != null) {
                            textView.setTypeface(font, num2.intValue());
                            return;
                        } else {
                            textView.setTypeface(font);
                            return;
                        }
                    }
                    return;
                }
                if (zContains) {
                    String[] strArrSplit = str.split(",");
                    if (strArrSplit.length != 2) {
                        this.duiCallback.getLogger().e("FONT_ERROR", "incorrect font format recieved");
                        return;
                    }
                    String str2 = strArrSplit[0];
                    String str3 = strArrSplit[1];
                    int iHashCode = str2.hashCode();
                    byte b2 = -1;
                    if (iHashCode != 3433509) {
                        if (iHashCode != 108403163) {
                            if (iHashCode == 1544803905 && str2.equals("default")) {
                                b = 2;
                            } else {
                                b = -1;
                            }
                        } else if (str2.equals("resId")) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                    } else if (str2.equals("path")) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    if (b != 0) {
                        if (b == 1) {
                            int i2 = Integer.parseInt(str3);
                            int i3 = Build.VERSION.SDK_INT;
                            Context context = this.context;
                            typefaceCreateFromAsset = i3 >= 26 ? context.getResources().getFont(i2) : m.a(context.getApplicationContext(), i2);
                        } else if (b == 2) {
                            int iHashCode2 = str3.hashCode();
                            if (iHashCode2 != 3029637) {
                                if (iHashCode2 != 1086463900) {
                                    if (iHashCode2 == 1222907667 && str3.equals("semiBold")) {
                                        b2 = 2;
                                    }
                                } else if (str3.equals("regular")) {
                                    b2 = 0;
                                }
                            } else if (str3.equals("bold")) {
                                b2 = 1;
                            }
                            if (b2 == 0) {
                                typefaceCreate = Typeface.create(ComposeSessionReplayConstants.CSS.SANS_SERIF, 0);
                            } else if (b2 == 1) {
                                num = 1;
                                typefaceCreate = Typeface.create(ComposeSessionReplayConstants.CSS.SANS_SERIF, 1);
                            } else if (b2 == 2) {
                                typefaceCreate = Typeface.create("sans-serif-medium", 0);
                            }
                            font = typefaceCreate;
                            num2 = num;
                        }
                    } else if (str3.contains("assets/")) {
                        typefaceCreateFromAsset = Typeface.createFromAsset(this.context.getAssets(), str3.replace("assets/", ""));
                    } else if (str3.contains("res/")) {
                        String[] strArrSplit2 = str3.split(RemoteSettings.FORWARD_SLASH_STRING);
                        int identifier = this.context.getResources().getIdentifier(strArrSplit2[strArrSplit2.length - 1].split("\\.")[0], "font", this.context.getPackageName());
                        int i4 = Build.VERSION.SDK_INT;
                        Context context2 = this.context;
                        font = i4 >= 26 ? context2.getResources().getFont(identifier) : m.a(context2.getApplicationContext(), identifier);
                    }
                    this.typefaceCache.put(str, font);
                    if (num2 != null) {
                        textView.setTypeface(font);
                    } else {
                        this.typefaceWeightCache.put(str, num2);
                        textView.setTypeface(font, num2.intValue());
                    }
                }
                typefaceCreateFromAsset = Typeface.createFromAsset(this.context.getAssets(), "fonts/" + str + ".ttf");
                font = typefaceCreateFromAsset;
                num = num2;
                num2 = num;
                this.typefaceCache.put(str, font);
                if (num2 != null) {
                    textView.setTypeface(font);
                } else {
                    this.typefaceWeightCache.put(str, num2);
                    textView.setTypeface(font, num2.intValue());
                }
            } catch (Exception e2) {
                this.duiCallback.getLogger().e("FONT_ERROR", e2.toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    private void setImage(View view, String str) {
        byte b;
        String strReplace;
        Drawable drawableCreateFromStream;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            try {
                String[] strArrSplit = str.split(",");
                Drawable drawable = null;
                Integer numValueOf = (strArrSplit.length <= 1 || strArrSplit[1].isEmpty()) ? null : Integer.valueOf(this.context.getResources().getIdentifier(strArrSplit[1], "drawable", this.context.getPackageName()));
                String[] strArrSplit2 = strArrSplit[0].split("->");
                String str2 = "";
                if (strArrSplit2.length == 1) {
                    strReplace = strArrSplit2[0];
                    int identifier = this.context.getResources().getIdentifier(strReplace, "drawable", this.context.getPackageName());
                    drawable = this.drawableCache.get(strReplace);
                    if (drawable == null) {
                        drawableCreateFromStream = this.context.getResources().getDrawable(identifier);
                        str2 = strReplace;
                        drawable = drawableCreateFromStream;
                    }
                } else {
                    String str3 = strArrSplit2[0];
                    int iHashCode = str3.hashCode();
                    if (iHashCode != 116079) {
                        if (iHashCode != 3433509) {
                            if (iHashCode == 108403163 && str3.equals("resId")) {
                                b = 1;
                            } else {
                                b = -1;
                            }
                        } else if (str3.equals("path")) {
                            b = 0;
                        } else {
                            b = -1;
                        }
                    } else if (str3.equals(PaymentConstants.URL)) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    if (b != 0) {
                        if (b == 1) {
                            drawable = this.drawableCache.get(strArrSplit2[1]);
                            if (drawable == null) {
                                drawable = this.context.getResources().getDrawable(Integer.parseInt(strArrSplit2[1]));
                                str2 = strArrSplit2[1];
                            }
                        } else if (b == 2) {
                            String str4 = strArrSplit2[1];
                            Bitmap bitmap = this.bitmapCache.get(str4);
                            if (bitmap != null) {
                                imageView.setImageBitmap(bitmap);
                            } else {
                                if (numValueOf != null) {
                                    imageView.setImageDrawable(this.context.getResources().getDrawable(numValueOf.intValue()));
                                }
                                AsyncTaskInstrumentation.execute(new DownloadImageTask(this, numValueOf, this.context.getApplicationContext(), this.bitmapCache, this.duiCallback, imageView), str4);
                            }
                        }
                    } else if (strArrSplit2[1].contains("assets/")) {
                        strReplace = strArrSplit2[1].replace("assets/", "");
                        drawableCreateFromStream = this.drawableCache.get(strReplace);
                        if (drawableCreateFromStream == null) {
                            try {
                                InputStream inputStreamOpen = this.context.getApplicationContext().getAssets().open(strReplace);
                                drawableCreateFromStream = Drawable.createFromStream(inputStreamOpen, null);
                                try {
                                    inputStreamOpen.close();
                                    str2 = strReplace;
                                } catch (Exception unused) {
                                    str2 = strReplace;
                                    this.duiCallback.getLogger().e("IMG_ERR", "Couldn't read from assets");
                                }
                            } catch (Exception unused2) {
                            }
                        }
                        drawable = drawableCreateFromStream;
                    } else if (strArrSplit2[1].contains("res/")) {
                        String[] strArrSplit3 = strArrSplit2[1].split(RemoteSettings.FORWARD_SLASH_STRING);
                        String str5 = strArrSplit3[strArrSplit3.length - 1].split("\\.")[0];
                        int identifier2 = this.context.getResources().getIdentifier(str5, Build.VERSION.SDK_INT >= 26 ? TextUtils.join(RemoteSettings.FORWARD_SLASH_STRING, Arrays.copyOfRange(strArrSplit3, 1, strArrSplit3.length - 1)) : TextUtils.join(RemoteSettings.FORWARD_SLASH_STRING, Arrays.copyOfRange(strArrSplit3, 1, strArrSplit3.length - 1)), this.context.getPackageName());
                        drawable = this.drawableCache.get(str5);
                        if (drawable == null) {
                            drawable = this.context.getResources().getDrawable(identifier2);
                            str2 = str5;
                        }
                    }
                }
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                    if (str2.isEmpty()) {
                        return;
                    }
                    this.drawableCache.put(str2, drawable);
                }
            } catch (Exception unused3) {
                this.duiCallback.getLogger().e("IMG_ERR", "Unable to set drawable, input error");
            }
        }
    }

    private void setPackageIcon(View view, String str) {
        PackageManager packageManager = this.context.getPackageManager();
        ((ImageView) view).setImageDrawable(packageManager.getApplicationInfo(str, 0).loadIcon(packageManager));
    }

    private void setText(View view, String str) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (textView.getText().equals(str)) {
                return;
            }
            textView.setText(str);
        }
    }

    private void setTextColor(View view, String str) {
        if (view instanceof TextView) {
            if (str == null) {
                ((TextView) view).setTextColor(-16777216);
                return;
            }
            Integer numValueOf = this.colorCache.get(str);
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(Color.parseColor(str));
                this.colorCache.put(str, numValueOf);
            }
            ((TextView) view).setTextColor(numValueOf.intValue());
        }
    }

    private void setTextSize(View view, String str) {
        if (view instanceof TextView) {
            float f2 = Integer.parseInt(str) * this.density;
            TextView textView = (TextView) view;
            if (textView.getTextSize() != f2) {
                textView.setTextSize(0, f2);
            }
        }
    }

    private void setVisibility(View view, String str) {
        int i2;
        if (str.equalsIgnoreCase("gone")) {
            i2 = 8;
        } else {
            i2 = str.equalsIgnoreCase("invisible") ? 4 : 0;
        }
        view.setVisibility(i2);
    }

    private void updateView(View view, int i2) throws JSONException {
        if (view.getTag() == null) {
            return;
        }
        Holder holder = (Holder) view.getTag();
        this.duiCallback.setInGlobalState("cellContentView_" + i2, view);
        int i3 = 0;
        while (true) {
            View[] viewArr = holder.views;
            if (i3 >= viewArr.length) {
                return;
            }
            View view2 = viewArr[i3];
            if (view2 != null) {
                applyUpdate(view2, this.holderData.getJSONObject(i3), this.rowData.getJSONObject(i2), i2);
            }
            i3++;
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.rowData.length();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i2) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = createView();
            if (view == null) {
                return new View(this.context);
            }
            view.setTag(new Holder(view));
        }
        try {
            updateView(view, i2);
        } catch (Exception unused) {
        }
        return view;
    }

    public void updateRowData(JSONArray jSONArray) {
        this.rowData = jSONArray;
    }
}
