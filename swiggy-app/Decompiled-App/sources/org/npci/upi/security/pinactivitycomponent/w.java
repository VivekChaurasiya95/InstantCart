package org.npci.upi.security.pinactivitycomponent;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.org.npci.commonlibrary.Message;
import java.util.ArrayList;
import java.util.Timer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.widget.FormItemPager;
import org.npci.upi.security.pinactivitycomponent.widget.FormItemView;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public class w extends s implements FormItemView.a {
    private static final String v = "s";
    private View A;
    private boolean B;
    private Boolean C;
    private String D;
    private Boolean E;
    private int F;
    private int G;
    private int H;
    private boolean I;
    private Boolean J;
    private Boolean K;
    private boolean L;
    private e M;
    LinearLayout p;
    LinearLayout q;
    LinearLayout r;
    LinearLayout s;
    WebView t;
    Message u;
    private int w = 0;
    private Boolean x;
    private Timer y;
    private ViewFlipper z;

    public w() {
        Boolean bool = Boolean.FALSE;
        this.x = bool;
        this.y = null;
        this.z = null;
        this.s = null;
        this.t = null;
        this.A = null;
        this.B = false;
        this.C = bool;
        this.D = "";
        this.E = bool;
        this.I = false;
        this.J = bool;
        this.K = bool;
        this.L = false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0276 A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x029a A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a3 A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x02ab A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x02ba A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02c2 A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x02d4 A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x02dc A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02eb A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02f3 A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0302 A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x030a A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0319 A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0321 A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0330 A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x033f A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0477 A[Catch: Exception -> 0x044a, TRY_LEAVE, TryCatch #3 {Exception -> 0x044a, blocks: (B:170:0x045f, B:172:0x0477, B:158:0x042c, B:160:0x0438, B:162:0x0444, B:165:0x044d), top: B:197:0x045f }] */
    /* JADX WARN: Code duplicated, block: B:178:0x048e A[Catch: Exception -> 0x048b, TryCatch #2 {Exception -> 0x048b, blocks: (B:174:0x047b, B:175:0x0484, B:178:0x048e, B:179:0x049c, B:181:0x04a8, B:183:0x0504, B:182:0x04d8), top: B:195:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:181:0x04a8 A[Catch: Exception -> 0x048b, TryCatch #2 {Exception -> 0x048b, blocks: (B:174:0x047b, B:175:0x0484, B:178:0x048e, B:179:0x049c, B:181:0x04a8, B:183:0x0504, B:182:0x04d8), top: B:195:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:182:0x04d8 A[Catch: Exception -> 0x048b, TryCatch #2 {Exception -> 0x048b, blocks: (B:174:0x047b, B:175:0x0484, B:178:0x048e, B:179:0x049c, B:181:0x04a8, B:183:0x0504, B:182:0x04d8), top: B:195:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0556  */
    /* JADX WARN: Code duplicated, block: B:218:0x034a A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:57:0x011c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0264 A[Catch: Exception -> 0x00f5, TryCatch #5 {Exception -> 0x00f5, blocks: (B:39:0x00e0, B:41:0x00e8, B:51:0x0106, B:53:0x010e, B:55:0x0114, B:58:0x0124, B:61:0x0137, B:63:0x013d, B:65:0x0153, B:67:0x0170, B:71:0x017c, B:73:0x019d, B:76:0x01ad, B:78:0x01c5, B:79:0x01d5, B:81:0x01d9, B:83:0x01e5, B:86:0x01ff, B:87:0x0207, B:88:0x020e, B:91:0x0226, B:92:0x022f, B:94:0x0243, B:95:0x0254, B:97:0x0258, B:99:0x0264, B:101:0x0276, B:104:0x028a, B:106:0x029a, B:107:0x029e, B:128:0x0330, B:115:0x02d0, B:130:0x0346, B:109:0x02a3, B:111:0x02ab, B:112:0x02ba, B:114:0x02c2, B:116:0x02d4, B:118:0x02dc, B:119:0x02eb, B:121:0x02f3, B:122:0x0302, B:124:0x030a, B:125:0x0319, B:127:0x0321, B:129:0x033f, B:131:0x034a, B:132:0x0368, B:137:0x0379, B:139:0x037f, B:141:0x0385, B:143:0x038b, B:146:0x0394, B:148:0x039a, B:149:0x03a9, B:151:0x03b1, B:152:0x03ec), top: B:201:0x00e0 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void a(View view, Integer num) {
        String str;
        View view2;
        int i2;
        FormItemView formItemViewA;
        FormItemView formItemViewA2;
        String string;
        String str2;
        String str3;
        String string2;
        int i3;
        String string3;
        Object obj;
        View viewFindViewById;
        View view3 = view;
        String str4 = CLConstants.FIELD_DLENGTH;
        if (this.M.p() != null) {
            int iIntValue = num.intValue();
            while (iIntValue < this.M.p().length()) {
                try {
                    JSONObject jSONObject = this.M.p().getJSONObject(iIntValue);
                    String string4 = jSONObject.getString("subtype");
                    int iOptInt = jSONObject.optInt(str4) == 0 ? 6 : jSONObject.optInt(str4);
                    if (jSONObject.has("securePinUrl") || !CLConstants.CREDTYPE_ATMPIN.equals(string4)) {
                        str = str4;
                        if (string4.equals(CLConstants.CREDTYPE_MPIN)) {
                            i2 = iIntValue;
                            if (string4.equals(CLConstants.CREDTYPE_NMPIN)) {
                                view2 = view;
                                iIntValue = i2;
                                this.D = getString(R.string.educational_info_upi);
                                if (this.I) {
                                    formItemViewA = a(getString(R.string.npci_new_mpin_title, Integer.valueOf(iOptInt)), iIntValue, iOptInt, this.D, this.E, string4);
                                    formItemViewA2 = a(getString(R.string.npci_confirm_new_mpin_title, Integer.valueOf(iOptInt)), iIntValue, iOptInt, this.D, this.E, string4);
                                    this.I = false;
                                } else {
                                    formItemViewA = a(getString(R.string.npci_set_mpin_title, Integer.valueOf(iOptInt)), iIntValue, iOptInt, this.D, this.E, string4);
                                    formItemViewA2 = a(getString(R.string.npci_confirm_mpin_title, Integer.valueOf(iOptInt)), iIntValue, iOptInt, this.D, this.E, string4);
                                }
                                ArrayList<FormItemView> arrayList = new ArrayList<>();
                                arrayList.add(formItemViewA);
                                arrayList.add(formItemViewA2);
                                FormItemPager formItemPager = new FormItemPager(getActivity());
                                formItemPager.a(arrayList, this);
                                formItemPager.setFormDataTag(jSONObject);
                                this.f90716d.add(formItemPager);
                                a(view2, R.id.switcherLayout2, iIntValue);
                                ((LinearLayout) view2.findViewById(R.id.switcherLayout2)).addView(formItemPager);
                            } else {
                                view2 = view;
                                iIntValue = i2;
                                this.D = getString(R.string.educational_info_upi);
                                if (this.I) {
                                    formItemViewA = a(getString(R.string.npci_new_mpin_title, Integer.valueOf(iOptInt)), iIntValue, iOptInt, this.D, this.E, string4);
                                    formItemViewA2 = a(getString(R.string.npci_confirm_new_mpin_title, Integer.valueOf(iOptInt)), iIntValue, iOptInt, this.D, this.E, string4);
                                    this.I = false;
                                } else {
                                    formItemViewA = a(getString(R.string.npci_set_mpin_title, Integer.valueOf(iOptInt)), iIntValue, iOptInt, this.D, this.E, string4);
                                    formItemViewA2 = a(getString(R.string.npci_confirm_mpin_title, Integer.valueOf(iOptInt)), iIntValue, iOptInt, this.D, this.E, string4);
                                }
                                ArrayList<FormItemView> arrayList2 = new ArrayList<>();
                                arrayList2.add(formItemViewA);
                                arrayList2.add(formItemViewA2);
                                FormItemPager formItemPager2 = new FormItemPager(getActivity());
                                formItemPager2.a(arrayList2, this);
                                formItemPager2.setFormDataTag(jSONObject);
                                this.f90716d.add(formItemPager2);
                                a(view2, R.id.switcherLayout2, iIntValue);
                                ((LinearLayout) view2.findViewById(R.id.switcherLayout2)).addView(formItemPager2);
                            }
                        } else {
                            try {
                                if (string4.equals(CLConstants.CREDTYPE_NMPIN) || CLConstants.CREDTYPE_ATMPIN.equals(string4) || CLConstants.CREDTYPE_OTP.equals(string4) || CLConstants.CREDTYPE_SMS.equals(string4) || CLConstants.CREDTYPE_EMAIL.equals(string4) || CLConstants.CREDTYPE_HOTP.equals(string4) || CLConstants.CREDTYPE_TOTP.equals(string4) || CLConstants.CREDTYPE_AADHAAR.equals(string4)) {
                                    i2 = iIntValue;
                                } else {
                                    i2 = iIntValue;
                                    try {
                                        if (!CLConstants.CREDTYPE_DEBIT.equals(string4) && !CLConstants.CREDTYPE_SIGNATURE.equals(string4)) {
                                            view2 = view;
                                            iIntValue = i2;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        view2 = view;
                                        iIntValue = i2;
                                        q.a(v, "Error while inflating Layout" + e);
                                        iIntValue++;
                                        view3 = view2;
                                        str4 = str;
                                    }
                                }
                                if (string4.equals(CLConstants.CREDTYPE_NMPIN) || (string4.equals(CLConstants.CREDTYPE_MPIN) && this.M.a())) {
                                    view2 = view;
                                    iIntValue = i2;
                                    this.D = getString(R.string.educational_info_upi);
                                    if (this.I) {
                                        formItemViewA = a(getString(R.string.npci_new_mpin_title, Integer.valueOf(iOptInt)), iIntValue, iOptInt, this.D, this.E, string4);
                                        formItemViewA2 = a(getString(R.string.npci_confirm_new_mpin_title, Integer.valueOf(iOptInt)), iIntValue, iOptInt, this.D, this.E, string4);
                                        this.I = false;
                                    } else {
                                        formItemViewA = a(getString(R.string.npci_set_mpin_title, Integer.valueOf(iOptInt)), iIntValue, iOptInt, this.D, this.E, string4);
                                        formItemViewA2 = a(getString(R.string.npci_confirm_mpin_title, Integer.valueOf(iOptInt)), iIntValue, iOptInt, this.D, this.E, string4);
                                    }
                                    ArrayList<FormItemView> arrayList3 = new ArrayList<>();
                                    arrayList3.add(formItemViewA);
                                    arrayList3.add(formItemViewA2);
                                    FormItemPager formItemPager3 = new FormItemPager(getActivity());
                                    formItemPager3.a(arrayList3, this);
                                    formItemPager3.setFormDataTag(jSONObject);
                                    this.f90716d.add(formItemPager3);
                                    a(view2, R.id.switcherLayout2, iIntValue);
                                    ((LinearLayout) view2.findViewById(R.id.switcherLayout2)).addView(formItemPager3);
                                } else {
                                    String strOptString = "";
                                    if (this.M.p().length() > 1 && string4.equals(CLConstants.CREDTYPE_MPIN) && this.M.p().getJSONObject(i2 + 1).getString("subtype").equals(CLConstants.CREDTYPE_NMPIN)) {
                                        this.I = true;
                                        string = getString(R.string.npci_old_mpin_title, Integer.valueOf(iOptInt));
                                        this.D = getString(R.string.educational_info_upi);
                                        this.F = iOptInt;
                                    } else {
                                        string = "";
                                    }
                                    try {
                                        if (string.equals("")) {
                                            try {
                                                if (string4.equals(CLConstants.CREDTYPE_MPIN)) {
                                                    string2 = getString(R.string.npci_mpin_title, Integer.valueOf(iOptInt));
                                                    e eVar = this.M;
                                                    eVar.a(eVar.d().getJSONArray(CLConstants.OUTPUT_CRED_TYPE));
                                                    String strOptString2 = CLConstants.CRED_TYPE_MANDATE;
                                                    for (int i4 = 0; i4 < this.M.e().length(); i4++) {
                                                        if (((JSONObject) this.M.e().get(i4)).optString("name", "").equals(CLConstants.LABEL_MANDATE_TXN_SUBTYPE)) {
                                                            strOptString2 = ((JSONObject) this.M.e().get(i4)).optString("value", "");
                                                        }
                                                    }
                                                    for (int i5 = 0; i5 < this.M.e().length(); i5++) {
                                                        boolean zEquals = ((JSONObject) this.M.e().get(i5)).optString("name", "").equals(CLConstants.LABEL_PAYEE_NAME);
                                                        e eVar2 = this.M;
                                                        if (zEquals) {
                                                            obj = eVar2.e().get(i5);
                                                        } else {
                                                            boolean zEquals2 = ((JSONObject) eVar2.e().get(i5)).optString("name", "").equals(CLConstants.LABEL_ACCOUNT);
                                                            e eVar3 = this.M;
                                                            if (zEquals2) {
                                                                obj = eVar3.e().get(i5);
                                                            } else if (((JSONObject) eVar3.e().get(i5)).optString("name", "").equals("mobileNumber")) {
                                                                strOptString = ((JSONObject) this.M.e().get(i5)).optString("mobileNumber", "");
                                                            }
                                                            for (i3 = 0; i3 < this.M.n().length(); i3++) {
                                                                if (this.M.n().getString(i3).equals("pay") && !this.M.n().getString(i3).equals("collect")) {
                                                                    if (this.M.n().getString(i3).equals(CLConstants.CRED_TYPE_MANDATE)) {
                                                                        switch (strOptString2.hashCode()) {
                                                                            case -1352294148:
                                                                                if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_CREATE)) {
                                                                                    string3 = getString(R.string.educational_info_upi_mandate_create, strOptString.toUpperCase());
                                                                                } else {
                                                                                    string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                                }
                                                                                break;
                                                                            case -1068795718:
                                                                                if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_MODIFY)) {
                                                                                    string3 = getString(R.string.educational_info_upi_mandate_modify, strOptString.toUpperCase());
                                                                                } else {
                                                                                    string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                                }
                                                                                break;
                                                                            case -934343034:
                                                                                if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_REVOKE)) {
                                                                                    string3 = getString(R.string.educational_info_upi_mandate_revoke, strOptString.toUpperCase());
                                                                                } else {
                                                                                    string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                                }
                                                                                break;
                                                                            case -690213213:
                                                                                if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_REGISTER)) {
                                                                                    string3 = getString(R.string.educational_info_upi_mandate_register, strOptString.toUpperCase());
                                                                                } else {
                                                                                    string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                                }
                                                                                break;
                                                                            case -280604931:
                                                                                if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_UNPAUSE)) {
                                                                                    string3 = getString(R.string.educational_info_upi_mandate_unpause, strOptString.toUpperCase());
                                                                                } else {
                                                                                    string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                                }
                                                                                break;
                                                                            case 106440182:
                                                                                if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_PAUSE)) {
                                                                                    string3 = getString(R.string.educational_info_upi_mandate_pause, strOptString.toUpperCase());
                                                                                } else {
                                                                                    string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                                }
                                                                                break;
                                                                            default:
                                                                                string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        string3 = getString(R.string.educational_info_upi);
                                                                    }
                                                                    this.D = string3;
                                                                }
                                                                this.D = getString(R.string.educational_info_upi_debitnew, this.M.d().optString("txnAmount", "0.00"), strOptString.toUpperCase());
                                                                this.F = iOptInt;
                                                            }
                                                            this.F = iOptInt;
                                                        }
                                                        strOptString = ((JSONObject) obj).optString("value", "");
                                                        while (i3 < this.M.n().length()) {
                                                            if (this.M.n().getString(i3).equals("pay")) {
                                                                if (this.M.n().getString(i3).equals(CLConstants.CRED_TYPE_MANDATE)) {
                                                                    switch (strOptString2.hashCode()) {
                                                                        case -1352294148:
                                                                            if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_CREATE)) {
                                                                                string3 = getString(R.string.educational_info_upi_mandate_create, strOptString.toUpperCase());
                                                                            } else {
                                                                                string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                            }
                                                                            break;
                                                                        case -1068795718:
                                                                            if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_MODIFY)) {
                                                                                string3 = getString(R.string.educational_info_upi_mandate_modify, strOptString.toUpperCase());
                                                                            } else {
                                                                                string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                            }
                                                                            break;
                                                                        case -934343034:
                                                                            if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_REVOKE)) {
                                                                                string3 = getString(R.string.educational_info_upi_mandate_revoke, strOptString.toUpperCase());
                                                                            } else {
                                                                                string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                            }
                                                                            break;
                                                                        case -690213213:
                                                                            if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_REGISTER)) {
                                                                                string3 = getString(R.string.educational_info_upi_mandate_register, strOptString.toUpperCase());
                                                                            } else {
                                                                                string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                            }
                                                                            break;
                                                                        case -280604931:
                                                                            if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_UNPAUSE)) {
                                                                                string3 = getString(R.string.educational_info_upi_mandate_unpause, strOptString.toUpperCase());
                                                                            } else {
                                                                                string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                            }
                                                                            break;
                                                                        case 106440182:
                                                                            if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_PAUSE)) {
                                                                                string3 = getString(R.string.educational_info_upi_mandate_pause, strOptString.toUpperCase());
                                                                            } else {
                                                                                string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                            }
                                                                            break;
                                                                        default:
                                                                            string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                            break;
                                                                    }
                                                                } else {
                                                                    string3 = getString(R.string.educational_info_upi);
                                                                }
                                                                this.D = string3;
                                                            }
                                                            this.D = getString(R.string.educational_info_upi_debitnew, this.M.d().optString("txnAmount", "0.00"), strOptString.toUpperCase());
                                                            this.F = iOptInt;
                                                        }
                                                        this.F = iOptInt;
                                                    }
                                                    while (i3 < this.M.n().length()) {
                                                        if (this.M.n().getString(i3).equals("pay")) {
                                                            if (this.M.n().getString(i3).equals(CLConstants.CRED_TYPE_MANDATE)) {
                                                                switch (strOptString2.hashCode()) {
                                                                    case -1352294148:
                                                                        if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_CREATE)) {
                                                                            string3 = getString(R.string.educational_info_upi_mandate_create, strOptString.toUpperCase());
                                                                        } else {
                                                                            string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                        }
                                                                        break;
                                                                    case -1068795718:
                                                                        if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_MODIFY)) {
                                                                            string3 = getString(R.string.educational_info_upi_mandate_modify, strOptString.toUpperCase());
                                                                        } else {
                                                                            string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                        }
                                                                        break;
                                                                    case -934343034:
                                                                        if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_REVOKE)) {
                                                                            string3 = getString(R.string.educational_info_upi_mandate_revoke, strOptString.toUpperCase());
                                                                        } else {
                                                                            string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                        }
                                                                        break;
                                                                    case -690213213:
                                                                        if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_REGISTER)) {
                                                                            string3 = getString(R.string.educational_info_upi_mandate_register, strOptString.toUpperCase());
                                                                        } else {
                                                                            string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                        }
                                                                        break;
                                                                    case -280604931:
                                                                        if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_UNPAUSE)) {
                                                                            string3 = getString(R.string.educational_info_upi_mandate_unpause, strOptString.toUpperCase());
                                                                        } else {
                                                                            string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                        }
                                                                        break;
                                                                    case 106440182:
                                                                        if (strOptString2.equals(CLConstants.CRED_SUB_TYPE_MANDATE_PAUSE)) {
                                                                            string3 = getString(R.string.educational_info_upi_mandate_pause, strOptString.toUpperCase());
                                                                        } else {
                                                                            string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                        }
                                                                        break;
                                                                    default:
                                                                        string3 = getString(R.string.educational_info_upi_mandate, strOptString.toUpperCase());
                                                                        break;
                                                                }
                                                            } else {
                                                                string3 = getString(R.string.educational_info_upi);
                                                            }
                                                            this.D = string3;
                                                        }
                                                        this.D = getString(R.string.educational_info_upi_debitnew, this.M.d().optString("txnAmount", "0.00"), strOptString.toUpperCase());
                                                        this.F = iOptInt;
                                                    }
                                                    this.F = iOptInt;
                                                } else {
                                                    if (CLConstants.CREDTYPE_OTP.equals(string4) || CLConstants.CREDTYPE_SMS.equals(string4) || CLConstants.CREDTYPE_EMAIL.equals(string4) || CLConstants.CREDTYPE_HOTP.equals(string4) || CLConstants.CREDTYPE_TOTP.equals(string4)) {
                                                        str2 = CLConstants.CREDTYPE_AADHAAR;
                                                        string = getString(R.string.npci_bank_otp_title, Integer.valueOf(iOptInt));
                                                        String string5 = getString(R.string.educational_info_bank_otp);
                                                        this.D = string5;
                                                        this.D = string5.concat(" " + getString(R.string.bank_otp_info_2));
                                                        iIntValue = i2;
                                                        this.f90717e = iIntValue;
                                                        this.G = iOptInt;
                                                        if (getActivity() instanceof GetCredential) {
                                                            if (((GetCredential) getActivity()).checkSMSReadPermission()) {
                                                                a(this.G);
                                                            } else {
                                                                this.D = getString(R.string.otp_permission_info);
                                                            }
                                                        }
                                                        str3 = string;
                                                    } else if (CLConstants.CREDTYPE_ATMPIN.equals(string4)) {
                                                        string2 = getString(R.string.npci_atm_title, Integer.valueOf(iOptInt));
                                                    } else {
                                                        str2 = CLConstants.CREDTYPE_AADHAAR;
                                                        if (str2.equals(string4)) {
                                                            this.f90725m = true;
                                                            String string6 = getString(R.string.npci_aadhaar_otp_title, Integer.valueOf(iOptInt));
                                                            String string7 = getString(R.string.educational_info_aadhaar_otp);
                                                            this.D = string7;
                                                            this.D = string7.concat(" " + getString(R.string.aadhaar_otp_info_2));
                                                            this.G = iOptInt;
                                                            str3 = string6;
                                                            iIntValue = i2;
                                                        } else if (CLConstants.CREDTYPE_SIGNATURE.equals(string4)) {
                                                            if (this.J.booleanValue()) {
                                                                this.K = Boolean.TRUE;
                                                                this.J = Boolean.FALSE;
                                                                this.z.showNext();
                                                                this.w++;
                                                            }
                                                        }
                                                    }
                                                    FormItemView formItemViewA3 = a(str3, iIntValue, iOptInt, this.D, this.E, string4);
                                                    formItemViewA3.setFormDataTag(jSONObject);
                                                    this.f90716d.add(formItemViewA3);
                                                    if (str2.equals(string4)) {
                                                        view2 = view;
                                                        try {
                                                            a(view2, R.id.switcherLayout3, iIntValue);
                                                            viewFindViewById = view2.findViewById(R.id.switcherLayout3);
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            q.a(v, "Error while inflating Layout" + e);
                                                        }
                                                    } else {
                                                        view2 = view;
                                                        a(view2, R.id.switcherLayout1, iIntValue);
                                                        viewFindViewById = view2.findViewById(R.id.switcherLayout1);
                                                    }
                                                    ((LinearLayout) viewFindViewById).addView(formItemViewA3);
                                                }
                                                str3 = string2;
                                                iIntValue = i2;
                                                str2 = CLConstants.CREDTYPE_AADHAAR;
                                                FormItemView formItemViewA4 = a(str3, iIntValue, iOptInt, this.D, this.E, string4);
                                                formItemViewA4.setFormDataTag(jSONObject);
                                                this.f90716d.add(formItemViewA4);
                                                if (str2.equals(string4)) {
                                                    view2 = view;
                                                    a(view2, R.id.switcherLayout3, iIntValue);
                                                    viewFindViewById = view2.findViewById(R.id.switcherLayout3);
                                                } else {
                                                    view2 = view;
                                                    a(view2, R.id.switcherLayout1, iIntValue);
                                                    viewFindViewById = view2.findViewById(R.id.switcherLayout1);
                                                }
                                                ((LinearLayout) viewFindViewById).addView(formItemViewA4);
                                            } catch (Exception e4) {
                                                e = e4;
                                                iIntValue = i2;
                                                view2 = view;
                                                q.a(v, "Error while inflating Layout" + e);
                                                iIntValue++;
                                                view3 = view2;
                                                str4 = str;
                                            }
                                        } else {
                                            str2 = CLConstants.CREDTYPE_AADHAAR;
                                        }
                                        FormItemView formItemViewA5 = a(str3, iIntValue, iOptInt, this.D, this.E, string4);
                                        formItemViewA5.setFormDataTag(jSONObject);
                                        this.f90716d.add(formItemViewA5);
                                        if (str2.equals(string4)) {
                                            view2 = view;
                                            a(view2, R.id.switcherLayout3, iIntValue);
                                            viewFindViewById = view2.findViewById(R.id.switcherLayout3);
                                        } else {
                                            view2 = view;
                                            a(view2, R.id.switcherLayout1, iIntValue);
                                            viewFindViewById = view2.findViewById(R.id.switcherLayout1);
                                        }
                                        ((LinearLayout) viewFindViewById).addView(formItemViewA5);
                                    } catch (Exception e5) {
                                        e = e5;
                                        view2 = view;
                                        q.a(v, "Error while inflating Layout" + e);
                                        iIntValue++;
                                        view3 = view2;
                                        str4 = str;
                                    }
                                    iIntValue = i2;
                                    str3 = string;
                                }
                            } catch (Exception e6) {
                                e = e6;
                                view2 = view;
                                q.a(v, "Error while inflating Layout" + e);
                                iIntValue++;
                                view3 = view2;
                                str4 = str;
                            }
                        }
                    } else {
                        this.x = Boolean.TRUE;
                        FormItemView formItemViewA6 = a(getString(R.string.npci_atm_title, Integer.valueOf(iOptInt)), iIntValue, iOptInt, getString(R.string.educational_info_atm), this.E, string4);
                        formItemViewA6.setFormDataTag(jSONObject);
                        this.f90716d.add(formItemViewA6);
                        a(view3, R.id.switcherLayout3, iIntValue);
                        ((LinearLayout) view3.findViewById(R.id.switcherLayout3)).addView(formItemViewA6);
                        this.H = iOptInt;
                        str = str4;
                        view2 = view3;
                    }
                } catch (Exception e7) {
                    e = e7;
                    str = str4;
                    view2 = view3;
                }
                iIntValue++;
                view3 = view2;
                str4 = str;
            }
            if (this.J.booleanValue()) {
                this.K = Boolean.TRUE;
                this.J = Boolean.FALSE;
                this.z.showNext();
                this.w++;
            }
        }
    }

    private void b(View view) {
        try {
            JSONObject jSONObject = this.M.p().getJSONObject(0);
            String string = jSONObject.getString("subtype");
            int iOptInt = jSONObject.optInt(CLConstants.FIELD_DLENGTH) == 0 ? 6 : jSONObject.optInt(CLConstants.FIELD_DLENGTH);
            this.D = getString(R.string.card_info, this.M.r(), this.M.q());
            FormItemView formItemViewA = a(getString(R.string.card_number_title), 0, iOptInt, this.D, this.E, string);
            FormItemView formItemViewA2 = a(getString(R.string.card_expiry_title), 0, 4, this.D, this.E, string);
            ArrayList<FormItemView> arrayList = new ArrayList<>();
            arrayList.add(formItemViewA);
            arrayList.add(formItemViewA2);
            FormItemPager formItemPager = new FormItemPager(getActivity());
            formItemPager.a(arrayList, this);
            formItemPager.setFormDataTag(jSONObject);
            this.f90716d.add(formItemPager);
            a(view, R.id.debitLayout, 0);
            ((LinearLayout) view.findViewById(R.id.debitLayout)).addView(formItemPager);
        } catch (Exception e2) {
            q.a(v, e2);
        }
    }

    private void c(int i2) {
        if (this.f90717e != -1 && (this.f90716d.get(d()) instanceof FormItemView)) {
            FormItemView formItemView = (FormItemView) this.f90716d.get(d());
            b(formItemView);
            formItemView.setNonMaskedField();
            if (!new g(this.f90724l).a(CLConstants.SHARED_PREFERENCE_BANK_OTP, "").isEmpty()) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: org.npci.upi.security.pinactivitycomponent.w.3
                    @Override // java.lang.Runnable
                    public void run() {
                        t tVar = new t();
                        tVar.b(CLConstants.CREDTYPE_SMS);
                        w.this.b(tVar);
                    }
                }, 1500L);
            }
        }
        int size = this.f90716d.size();
        while (i2 < size) {
            if (i2 != d() && (this.f90717e == -1 || !(this.f90716d.get(i2) instanceof FormItemView) || ((!a(this.f90716d.get(i2)) || !this.f90725m) && !b(this.f90716d.get(i2))))) {
                final org.npci.upi.security.pinactivitycomponent.widget.a aVar = this.f90716d.get(i2);
                final Drawable drawable = getActivity().getDrawable(R.drawable.ic_visibility_on);
                Drawable drawable2 = getActivity().getDrawable(R.drawable.ic_visibility_blue_24px);
                final Drawable drawable3 = getActivity().getDrawable(R.drawable.ic_visibility_off);
                final String string = getString(R.string.action_hide);
                final String string2 = getString(R.string.action_show);
                aVar.a(string2, drawable2, new View.OnClickListener() { // from class: org.npci.upi.security.pinactivitycomponent.w.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        AnonymousClass4 anonymousClass4;
                        String str;
                        Drawable drawable4;
                        boolean z;
                        boolean z2;
                        int i3;
                        int iE = aVar.e();
                        boolean zC = aVar.c();
                        org.npci.upi.security.pinactivitycomponent.widget.a aVar2 = aVar;
                        if (iE == 0) {
                            str = zC ? string : string2;
                            drawable4 = zC ? drawable3 : drawable;
                            z = true;
                            z2 = false;
                            i3 = 0;
                            anonymousClass4 = this;
                        } else {
                            anonymousClass4 = this;
                            str = zC ? string : string2;
                            drawable4 = zC ? drawable3 : drawable;
                            z = true;
                            z2 = true;
                            i3 = 0;
                        }
                        aVar2.a(str, drawable4, anonymousClass4, i3, z, z2);
                    }
                }, 0, false, false);
            }
            i2++;
        }
    }

    private void g() {
        FormItemView formItemView;
        String inputValue;
        if (this.f90717e != -1 && (this.f90716d.get(d()) instanceof FormItemView) && ((inputValue = (formItemView = (FormItemView) this.f90716d.get(d())).getInputValue()) == null || inputValue.length() != formItemView.getInputLength())) {
            a(formItemView, getString(R.string.invalid_otp));
            return;
        }
        for (int i2 = 0; i2 < this.f90716d.size(); i2++) {
            if (this.f90716d.get(i2) instanceof FormItemView) {
                FormItemView formItemView2 = (FormItemView) this.f90716d.get(i2);
                if (formItemView2.getInputValue().length() != formItemView2.getInputLength()) {
                    a(formItemView2, getString(R.string.error_message_mpin, Integer.valueOf(this.F)));
                    return;
                }
            }
        }
        if (this.B) {
            return;
        }
        this.B = true;
        for (int i3 = 0; i3 < this.f90716d.size(); i3++) {
            try {
                JSONObject jSONObject = (JSONObject) this.f90716d.get(i3).getFormDataTag();
                String string = jSONObject.getString("type");
                String string2 = jSONObject.getString("subtype");
                this.M.d().put(CLConstants.SALT_FIELD_CREDENTIAL, this.f90716d.get(i3).getInputValue());
                JSONObject jSONObjectD = this.M.d();
                JSONArray jSONArray = new JSONArray();
                for (int i4 = 0; i4 < this.M.n().length(); i4++) {
                    jSONObjectD.put(CLConstants.SALT_FIELD_TXN_ID, this.M.o().get(i4));
                    jSONObjectD.put(CLConstants.OUTPUT_CRED_TYPE, this.M.n().get(i4));
                    jSONArray.put(((GetCredential) this.f90724l).getCredBlockBuilder().g().a().a(jSONObjectD));
                    Message messageA = ((GetCredential) this.f90724l).getCredBlockBuilder().g().b().a(jSONArray.getString(i4), string, string2, jSONObjectD, Boolean.FALSE);
                    this.u = messageA;
                    if (messageA != null) {
                        ((GetCredential) this.f90724l).getCredBlockBuilder().b(this.M.n().getString(i4), m.a(this.u));
                    }
                }
                e credBlockBuilder = ((GetCredential) this.f90724l).getCredBlockBuilder();
                JSONObject jSONObjectI = ((GetCredential) this.f90724l).getCredBlockBuilder().i();
                credBlockBuilder.a(string2, jSONObjectI == null ? jSONObjectI.toString() : JSONObjectInstrumentation.toString(jSONObjectI));
            } catch (Exception e2) {
                q.a(v, e2);
            }
        }
        Boolean boolValueOf = Boolean.FALSE;
        if (this.M.c() != null) {
            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(this.M.c().optString(CLConstants.FIELD_GET_DEVICE_DETAILS, in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)));
        }
        if (boolValueOf.booleanValue()) {
            ((GetCredential) this.f90724l).getCredBlockBuilder().a(CLConstants.OUTPUT_CRED_DEV_DET_TAG, ((GetCredential) this.f90724l).getCredBlockBuilder().g().b().a(this.M.d(), new h(this.f90724l).a()));
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable(CLConstants.OUTPUT_CRED_CREDBLOCK_TAG, ((GetCredential) this.f90724l).getCredBlockBuilder().h());
        ((GetCredential) this.f90724l).getCredBlockBuilder().g().c().send(1, bundle);
        getActivity().finish();
    }

    private void h() {
        final org.npci.upi.security.pinactivitycomponent.widget.a aVar = this.f90716d.get(0);
        final Drawable drawable = getActivity().getDrawable(R.drawable.btn_checkbox_off);
        final Drawable drawable2 = getActivity().getDrawable(R.drawable.btn_checkbox_on);
        try {
            aVar.a(getString(R.string.edit_card_number), drawable, new View.OnClickListener() { // from class: org.npci.upi.security.pinactivitycomponent.w.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    aVar.a("", aVar.d() ? drawable2 : drawable, this, 0, true, true);
                }
            }, 0, true, true);
        } catch (Exception e2) {
            q.a(v, e2);
        }
    }

    private JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", CLConstants.CREDTYPE_DEBIT_TYPE);
            jSONObject.put("subtype", CLConstants.CREDTYPE_DEBIT);
            jSONObject.put(CLConstants.FIELD_DTYPE, CLConstants.CREDTYPE_DEBIT_NUM);
            jSONObject.put(CLConstants.FIELD_DLENGTH, CLConstants.CREDTYPE_DEBIT_DLENGTH);
            return jSONObject;
        } catch (Exception e2) {
            q.a(v, "Error while creating JSON Obj" + e2);
            return jSONObject;
        }
    }

    public void f() {
        WebView webView = this.t;
        if (webView != null) {
            webView.destroy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_pin, viewGroup, false);
    }

    @Override // org.npci.upi.security.pinactivitycomponent.s, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        this.A = view;
        super.onViewCreated(view, bundle);
        this.M = ((GetCredential) this.f90724l).getCredBlockBuilder();
        this.q = (LinearLayout) view.findViewById(R.id.main_inner_layout);
        this.p = (LinearLayout) view.findViewById(R.id.main_layout);
        this.r = (LinearLayout) view.findViewById(R.id.progressbar_layout);
        this.s = (LinearLayout) view.findViewById(R.id.progressbar_otp);
        if (((GetCredential) this.f90724l).getCredBlockBuilder().f().booleanValue()) {
            this.E = Boolean.TRUE;
        }
        a(view);
    }

    private void a(View view) {
        e eVar;
        this.z = (ViewFlipper) view.findViewById(R.id.view_switcher);
        if (this.M.a() && c().booleanValue()) {
            JSONArray jSONArray = new JSONArray();
            try {
                jSONArray.put(0, i());
                int i2 = 0;
                while (true) {
                    int length = this.M.p().length();
                    eVar = this.M;
                    if (i2 >= length) {
                        break;
                    }
                    int i3 = i2 + 1;
                    jSONArray.put(i3, eVar.p().get(i2));
                    i2 = i3;
                }
                eVar.b(jSONArray);
                b(view);
                h();
            } catch (JSONException e2) {
                q.a(v, "Error while creating JSON Obj" + e2);
            }
        } else {
            a(view, (Integer) 0);
            c(0);
        }
        view.getFocusables(2).get(0).requestFocus();
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.FormItemView.a
    public void b(int i2) {
        if (this.f90716d.get(i2) instanceof FormItemPager) {
            return;
        }
        this.w = i2;
    }

    private void a(View view, int i2, int i3) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = new LinearLayout(getActivity());
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setDividerDrawable(getResources().getDrawable(R.drawable.fragment_transparent_divider));
        linearLayout.setPadding(16, 0, 16, 0);
        linearLayout.setGravity(1);
        linearLayout.setOrientation(1);
        linearLayout.setId(i2);
        this.z.addView(linearLayout, i3);
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.FormItemView.a
    public void b(View view, String str) {
        a(view, str);
    }

    @Override // org.npci.upi.security.pinactivitycomponent.s
    public void b() {
        if (this.C.booleanValue()) {
            this.C = Boolean.FALSE;
            a(Boolean.TRUE);
            ((FormItemView) this.f90716d.get(((FormItemView) this.f90716d.get(d())).isShown() ? d() : this.f90717e)).a(getActivity().getDrawable(R.drawable.ic_tick_ok), false);
        }
    }

    public void a(String str) {
        FormItemView formItemView;
        int i2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("type") || !jSONObject.has("data") || jSONObject.getJSONObject("data").getInt("status") != -1) {
                this.f90716d.get(this.w).a(getString(R.string.bank_error));
                return;
            }
            if (jSONObject.getString("type").equals(CLConstants.OTP_RESULT_TYPE_TRIGGERED)) {
                formItemView = (FormItemView) this.f90716d.get(this.w);
                i2 = R.string.bank_error;
            } else {
                if (!jSONObject.getString("type").equals(CLConstants.OTP_RESULT_TYPE_TRIGGERED_AADHAAR)) {
                    return;
                }
                formItemView = (FormItemView) this.f90716d.get(this.w);
                i2 = R.string.uidai_error;
            }
            a(formItemView, getString(i2));
        } catch (Exception e2) {
            q.a(v, e2);
        }
    }

    @Override // org.npci.upi.security.pinactivitycomponent.s
    public void a() {
        if (((GetCredential) this.f90724l).getCredBlockBuilder().a()) {
            int size = this.f90716d.size();
            ArrayList<org.npci.upi.security.pinactivitycomponent.widget.a> arrayList = this.f90716d;
            if (size == 1) {
                if (arrayList.get(this.w).a()) {
                    try {
                        if (this.n < 0) {
                            org.npci.upi.security.pinactivitycomponent.widget.a aVar = this.f90716d.get(this.w);
                            aVar.a(getString(((FormItemView) aVar).getSubtype().equals(CLConstants.CREDTYPE_AADHAAR) ? R.string.aadhaar_otp_limit_info : R.string.bank_otp_limit_info));
                            return;
                        } else {
                            if (this.K.booleanValue()) {
                                return;
                            }
                            this.J = Boolean.TRUE;
                            a(this.A, (Integer) 1);
                            c(1);
                            return;
                        }
                    } catch (Exception e2) {
                        q.a(v, e2);
                        return;
                    }
                }
                final org.npci.upi.security.pinactivitycomponent.widget.a aVar2 = this.f90716d.get(this.w);
                Drawable drawable = getActivity().getDrawable(R.drawable.ic_edit_icon);
                final Drawable drawable2 = getActivity().getDrawable(R.drawable.btn_checkbox_off);
                final Drawable drawable3 = getActivity().getDrawable(R.drawable.btn_checkbox_on);
                FormItemView formItemView = new FormItemView(getActivity(), this.f90724l);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: org.npci.upi.security.pinactivitycomponent.w.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        w wVar = w.this;
                        wVar.f90716d.get(wVar.w).b();
                        org.npci.upi.security.pinactivitycomponent.widget.a aVar3 = aVar2;
                        boolean textEntered = aVar3.getTextEntered();
                        org.npci.upi.security.pinactivitycomponent.widget.a aVar4 = aVar2;
                        aVar3.a(CLConstants.DEBIT_CARD_TYPE, (textEntered ? !aVar4.getToggleCheckBox() : !aVar4.d()) ? drawable2 : drawable3, this, 0, true, true);
                        aVar2.setTextEntered(false);
                    }
                };
                String string = getString(R.string.edit_card_number);
                if (formItemView.getTextEntered()) {
                    drawable3 = drawable;
                } else if (!aVar2.getToggleCheckBox()) {
                    drawable3 = drawable2;
                }
                aVar2.a(string, drawable3, onClickListener, 0, true, true);
                return;
            }
            if (arrayList.size() == 4) {
                int i2 = this.w;
                if (i2 == 1) {
                    if (((FormItemView) this.f90716d.get(i2)).getInputLength() != this.f90716d.get(this.w).getInputValue().length()) {
                        a((View) this.f90716d.get(this.w), getString(R.string.error_message_bank_otp, Integer.valueOf(this.G)));
                        return;
                    } else {
                        this.z.setDisplayedChild(this.w + 1);
                        this.w++;
                        return;
                    }
                }
                if (i2 == 2 && this.x.booleanValue()) {
                    if (((FormItemView) this.f90716d.get(this.w)).getInputLength() != this.f90716d.get(this.w).getInputValue().length()) {
                        a((View) this.f90716d.get(this.w), getString(R.string.error_message_atm_pin, Integer.valueOf(this.H)));
                        return;
                    } else {
                        this.z.showNext();
                        this.w++;
                        return;
                    }
                }
                int i3 = this.w;
                if (i3 == 3 && this.f90716d.get(i3).a()) {
                    g();
                    return;
                }
                return;
            }
            if (this.f90716d.size() == 3) {
                int i4 = this.w;
                if (i4 == 0) {
                    if (((FormItemView) this.f90716d.get(i4)).getInputLength() != this.f90716d.get(this.w).getInputValue().length()) {
                        View view = (View) this.f90716d.get(this.w);
                        boolean zEquals = ((FormItemView) this.f90716d.get(this.w)).getSubtype().equals(CLConstants.CREDTYPE_AADHAAR);
                        int i5 = this.G;
                        a(view, zEquals ? getString(R.string.error_message_aadhaar_otp, Integer.valueOf(i5)) : getString(R.string.error_message_bank_otp, Integer.valueOf(i5)));
                        return;
                    }
                    this.z.setDisplayedChild(this.w + 1);
                    this.w++;
                    if (this.f90725m) {
                        e();
                        FormItemView formItemView2 = (FormItemView) this.f90716d.get(this.f90717e);
                        b(formItemView2);
                        formItemView2.setNonMaskedField();
                        return;
                    }
                    return;
                }
                if (i4 != 1) {
                    if (i4 == 2 && this.f90716d.get(i4).a()) {
                        g();
                        return;
                    }
                    return;
                }
                if (this.x.booleanValue()) {
                    if (((FormItemView) this.f90716d.get(this.w)).getInputLength() != this.f90716d.get(this.w).getInputValue().length()) {
                        a((View) this.f90716d.get(this.w), getString(R.string.error_message_atm_pin, Integer.valueOf(this.H)));
                        return;
                    } else {
                        this.z.showNext();
                        this.w++;
                        return;
                    }
                }
                boolean z = this.f90725m;
                ArrayList<org.npci.upi.security.pinactivitycomponent.widget.a> arrayList2 = this.f90716d;
                if (!z) {
                    if ((arrayList2.get(this.w) instanceof FormItemView) && ((FormItemView) this.f90716d.get(this.w)).getInputLength() != this.f90716d.get(this.w).getInputValue().length()) {
                        a((View) this.f90716d.get(this.w), getString(R.string.error_message_bank_otp, Integer.valueOf(this.G)));
                        return;
                    } else {
                        this.z.showNext();
                        this.w++;
                        return;
                    }
                }
                if (((FormItemView) arrayList2.get(this.w)).getInputLength() == this.f90716d.get(this.w).getInputValue().length()) {
                    this.z.showNext();
                    this.w++;
                    this.f90725m = false;
                    return;
                } else {
                    View view2 = (View) this.f90716d.get(this.w);
                    boolean zEquals2 = ((FormItemView) this.f90716d.get(this.w)).getSubtype().equals(CLConstants.CREDTYPE_AADHAAR);
                    int i6 = this.G;
                    a(view2, zEquals2 ? getString(R.string.error_message_aadhaar_otp, Integer.valueOf(i6)) : getString(R.string.error_message_bank_otp, Integer.valueOf(i6)));
                    return;
                }
            }
            if (this.f90716d.size() == 2) {
                int i7 = this.w;
                if (i7 != 0) {
                    if (i7 == 1 && this.f90716d.get(i7).a()) {
                        g();
                        return;
                    }
                    return;
                }
                if (((FormItemView) this.f90716d.get(i7)).getInputLength() != this.f90716d.get(this.w).getInputValue().length()) {
                    a((View) this.f90716d.get(this.w), getString(R.string.error_message_bank_otp, Integer.valueOf(this.G)));
                    return;
                } else {
                    this.z.setDisplayedChild(this.w + 1);
                    this.w++;
                    return;
                }
            }
        }
        JSONArray jSONArrayP = this.M.p();
        boolean zContains = (jSONArrayP == null ? jSONArrayP.toString() : JSONArrayInstrumentation.toString(jSONArrayP)).contains(CLConstants.CREDTYPE_SIGNATURE);
        ArrayList<org.npci.upi.security.pinactivitycomponent.widget.a> arrayList3 = this.f90716d;
        if (zContains) {
            int inputLength = ((FormItemView) arrayList3.get(this.w)).getInputLength();
            int length = this.f90716d.get(this.w).getInputValue().length();
            ArrayList<org.npci.upi.security.pinactivitycomponent.widget.a> arrayList4 = this.f90716d;
            if (inputLength != length) {
                a((View) arrayList4.get(this.w), getString(R.string.error_message_mpin, Integer.valueOf(this.F)));
                return;
            } else {
                if (arrayList4.get(this.w).a()) {
                    ((GetCredential) this.f90724l).getLiteInstace().a(this.f90716d.get(0).getInputValue());
                    return;
                }
                return;
            }
        }
        if (arrayList3.size() == 1) {
            int inputLength2 = ((FormItemView) this.f90716d.get(this.w)).getInputLength();
            int length2 = this.f90716d.get(this.w).getInputValue().length();
            ArrayList<org.npci.upi.security.pinactivitycomponent.widget.a> arrayList5 = this.f90716d;
            if (inputLength2 != length2) {
                a((View) arrayList5.get(this.w), getString(R.string.error_message_mpin, Integer.valueOf(this.F)));
                return;
            } else {
                if (arrayList5.get(this.w).a()) {
                    g();
                    return;
                }
                return;
            }
        }
        int i8 = this.w;
        if (i8 != 0) {
            if (i8 == 1 && this.f90716d.get(i8).a()) {
                g();
                return;
            }
            return;
        }
        if (((FormItemView) this.f90716d.get(i8)).getInputLength() != this.f90716d.get(this.w).getInputValue().length()) {
            a((View) this.f90716d.get(this.w), getString(R.string.error_message_mpin, Integer.valueOf(this.F)));
        } else {
            this.z.showNext();
            this.w++;
        }
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.FormItemView.a
    public void a(int i2, String str) {
        int i3 = this.f90717e;
        if ((i3 == -1 || i3 != i2) && !this.f90725m) {
            return;
        }
        FormItemView formItemView = (FormItemView) this.f90716d.get(((FormItemView) this.f90716d.get(d())).isShown() ? d() : this.f90717e);
        a(this.y);
        a(this.b);
        formItemView.a(false);
        formItemView.a("", null, false, false);
        formItemView.a(getActivity().getDrawable(R.drawable.ic_tick_ok), true);
        this.C = Boolean.TRUE;
    }
}
