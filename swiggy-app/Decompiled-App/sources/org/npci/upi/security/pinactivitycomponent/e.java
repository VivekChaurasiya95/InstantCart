package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f90669a = "e";
    private Bundle b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f90670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONObject f90671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private JSONArray f90672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private JSONObject f90673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONArray f90674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f90675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private JSONArray f90676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private JSONArray f90677j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f90678k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private l f90680m;
    private b n;
    private int o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private String t;
    private String u;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Boolean f90679l = null;
    private HashMap<String, String> v = new HashMap<>();
    private JSONObject w = new JSONObject();

    /* JADX WARN: Code duplicated, block: B:19:0x0082 A[Catch: Exception -> 0x01e7, TRY_ENTER, TryCatch #2 {Exception -> 0x01e7, blocks: (B:5:0x004a, B:7:0x0052, B:8:0x0059, B:11:0x0063, B:12:0x0067, B:16:0x0077, B:19:0x0082, B:21:0x008e, B:28:0x00a8, B:30:0x00ac, B:32:0x00b0, B:33:0x00b2, B:35:0x00ba, B:36:0x00c2, B:38:0x00ca, B:39:0x00d2, B:41:0x00da, B:42:0x00e2, B:44:0x00ea, B:46:0x00f9, B:49:0x010d, B:51:0x0119, B:52:0x011d, B:54:0x0126, B:56:0x0132, B:60:0x0142, B:58:0x013a, B:61:0x0144, B:63:0x014c, B:64:0x0153, B:66:0x015b, B:67:0x0162, B:75:0x01be, B:74:0x01b9, B:76:0x01c1, B:78:0x01c9, B:82:0x01e1, B:22:0x0091, B:24:0x0097, B:27:0x00a6, B:13:0x006a, B:15:0x0070, B:79:0x01cb, B:69:0x016a, B:71:0x0180), top: B:91:0x004a, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x008e A[Catch: Exception -> 0x01e7, TryCatch #2 {Exception -> 0x01e7, blocks: (B:5:0x004a, B:7:0x0052, B:8:0x0059, B:11:0x0063, B:12:0x0067, B:16:0x0077, B:19:0x0082, B:21:0x008e, B:28:0x00a8, B:30:0x00ac, B:32:0x00b0, B:33:0x00b2, B:35:0x00ba, B:36:0x00c2, B:38:0x00ca, B:39:0x00d2, B:41:0x00da, B:42:0x00e2, B:44:0x00ea, B:46:0x00f9, B:49:0x010d, B:51:0x0119, B:52:0x011d, B:54:0x0126, B:56:0x0132, B:60:0x0142, B:58:0x013a, B:61:0x0144, B:63:0x014c, B:64:0x0153, B:66:0x015b, B:67:0x0162, B:75:0x01be, B:74:0x01b9, B:76:0x01c1, B:78:0x01c9, B:82:0x01e1, B:22:0x0091, B:24:0x0097, B:27:0x00a6, B:13:0x006a, B:15:0x0070, B:79:0x01cb, B:69:0x016a, B:71:0x0180), top: B:91:0x004a, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0091 A[Catch: Exception -> 0x01e7, TryCatch #2 {Exception -> 0x01e7, blocks: (B:5:0x004a, B:7:0x0052, B:8:0x0059, B:11:0x0063, B:12:0x0067, B:16:0x0077, B:19:0x0082, B:21:0x008e, B:28:0x00a8, B:30:0x00ac, B:32:0x00b0, B:33:0x00b2, B:35:0x00ba, B:36:0x00c2, B:38:0x00ca, B:39:0x00d2, B:41:0x00da, B:42:0x00e2, B:44:0x00ea, B:46:0x00f9, B:49:0x010d, B:51:0x0119, B:52:0x011d, B:54:0x0126, B:56:0x0132, B:60:0x0142, B:58:0x013a, B:61:0x0144, B:63:0x014c, B:64:0x0153, B:66:0x015b, B:67:0x0162, B:75:0x01be, B:74:0x01b9, B:76:0x01c1, B:78:0x01c9, B:82:0x01e1, B:22:0x0091, B:24:0x0097, B:27:0x00a6, B:13:0x006a, B:15:0x0070, B:79:0x01cb, B:69:0x016a, B:71:0x0180), top: B:91:0x004a, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0097 A[Catch: Exception -> 0x01e7, TryCatch #2 {Exception -> 0x01e7, blocks: (B:5:0x004a, B:7:0x0052, B:8:0x0059, B:11:0x0063, B:12:0x0067, B:16:0x0077, B:19:0x0082, B:21:0x008e, B:28:0x00a8, B:30:0x00ac, B:32:0x00b0, B:33:0x00b2, B:35:0x00ba, B:36:0x00c2, B:38:0x00ca, B:39:0x00d2, B:41:0x00da, B:42:0x00e2, B:44:0x00ea, B:46:0x00f9, B:49:0x010d, B:51:0x0119, B:52:0x011d, B:54:0x0126, B:56:0x0132, B:60:0x0142, B:58:0x013a, B:61:0x0144, B:63:0x014c, B:64:0x0153, B:66:0x015b, B:67:0x0162, B:75:0x01be, B:74:0x01b9, B:76:0x01c1, B:78:0x01c9, B:82:0x01e1, B:22:0x0091, B:24:0x0097, B:27:0x00a6, B:13:0x006a, B:15:0x0070, B:79:0x01cb, B:69:0x016a, B:71:0x0180), top: B:91:0x004a, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a6 A[Catch: Exception -> 0x01e7, TryCatch #2 {Exception -> 0x01e7, blocks: (B:5:0x004a, B:7:0x0052, B:8:0x0059, B:11:0x0063, B:12:0x0067, B:16:0x0077, B:19:0x0082, B:21:0x008e, B:28:0x00a8, B:30:0x00ac, B:32:0x00b0, B:33:0x00b2, B:35:0x00ba, B:36:0x00c2, B:38:0x00ca, B:39:0x00d2, B:41:0x00da, B:42:0x00e2, B:44:0x00ea, B:46:0x00f9, B:49:0x010d, B:51:0x0119, B:52:0x011d, B:54:0x0126, B:56:0x0132, B:60:0x0142, B:58:0x013a, B:61:0x0144, B:63:0x014c, B:64:0x0153, B:66:0x015b, B:67:0x0162, B:75:0x01be, B:74:0x01b9, B:76:0x01c1, B:78:0x01c9, B:82:0x01e1, B:22:0x0091, B:24:0x0097, B:27:0x00a6, B:13:0x006a, B:15:0x0070, B:79:0x01cb, B:69:0x016a, B:71:0x0180), top: B:91:0x004a, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba A[Catch: Exception -> 0x01e7, TryCatch #2 {Exception -> 0x01e7, blocks: (B:5:0x004a, B:7:0x0052, B:8:0x0059, B:11:0x0063, B:12:0x0067, B:16:0x0077, B:19:0x0082, B:21:0x008e, B:28:0x00a8, B:30:0x00ac, B:32:0x00b0, B:33:0x00b2, B:35:0x00ba, B:36:0x00c2, B:38:0x00ca, B:39:0x00d2, B:41:0x00da, B:42:0x00e2, B:44:0x00ea, B:46:0x00f9, B:49:0x010d, B:51:0x0119, B:52:0x011d, B:54:0x0126, B:56:0x0132, B:60:0x0142, B:58:0x013a, B:61:0x0144, B:63:0x014c, B:64:0x0153, B:66:0x015b, B:67:0x0162, B:75:0x01be, B:74:0x01b9, B:76:0x01c1, B:78:0x01c9, B:82:0x01e1, B:22:0x0091, B:24:0x0097, B:27:0x00a6, B:13:0x006a, B:15:0x0070, B:79:0x01cb, B:69:0x016a, B:71:0x0180), top: B:91:0x004a, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca A[Catch: Exception -> 0x01e7, TryCatch #2 {Exception -> 0x01e7, blocks: (B:5:0x004a, B:7:0x0052, B:8:0x0059, B:11:0x0063, B:12:0x0067, B:16:0x0077, B:19:0x0082, B:21:0x008e, B:28:0x00a8, B:30:0x00ac, B:32:0x00b0, B:33:0x00b2, B:35:0x00ba, B:36:0x00c2, B:38:0x00ca, B:39:0x00d2, B:41:0x00da, B:42:0x00e2, B:44:0x00ea, B:46:0x00f9, B:49:0x010d, B:51:0x0119, B:52:0x011d, B:54:0x0126, B:56:0x0132, B:60:0x0142, B:58:0x013a, B:61:0x0144, B:63:0x014c, B:64:0x0153, B:66:0x015b, B:67:0x0162, B:75:0x01be, B:74:0x01b9, B:76:0x01c1, B:78:0x01c9, B:82:0x01e1, B:22:0x0091, B:24:0x0097, B:27:0x00a6, B:13:0x006a, B:15:0x0070, B:79:0x01cb, B:69:0x016a, B:71:0x0180), top: B:91:0x004a, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00da A[Catch: Exception -> 0x01e7, TryCatch #2 {Exception -> 0x01e7, blocks: (B:5:0x004a, B:7:0x0052, B:8:0x0059, B:11:0x0063, B:12:0x0067, B:16:0x0077, B:19:0x0082, B:21:0x008e, B:28:0x00a8, B:30:0x00ac, B:32:0x00b0, B:33:0x00b2, B:35:0x00ba, B:36:0x00c2, B:38:0x00ca, B:39:0x00d2, B:41:0x00da, B:42:0x00e2, B:44:0x00ea, B:46:0x00f9, B:49:0x010d, B:51:0x0119, B:52:0x011d, B:54:0x0126, B:56:0x0132, B:60:0x0142, B:58:0x013a, B:61:0x0144, B:63:0x014c, B:64:0x0153, B:66:0x015b, B:67:0x0162, B:75:0x01be, B:74:0x01b9, B:76:0x01c1, B:78:0x01c9, B:82:0x01e1, B:22:0x0091, B:24:0x0097, B:27:0x00a6, B:13:0x006a, B:15:0x0070, B:79:0x01cb, B:69:0x016a, B:71:0x0180), top: B:91:0x004a, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea A[Catch: Exception -> 0x01e7, TryCatch #2 {Exception -> 0x01e7, blocks: (B:5:0x004a, B:7:0x0052, B:8:0x0059, B:11:0x0063, B:12:0x0067, B:16:0x0077, B:19:0x0082, B:21:0x008e, B:28:0x00a8, B:30:0x00ac, B:32:0x00b0, B:33:0x00b2, B:35:0x00ba, B:36:0x00c2, B:38:0x00ca, B:39:0x00d2, B:41:0x00da, B:42:0x00e2, B:44:0x00ea, B:46:0x00f9, B:49:0x010d, B:51:0x0119, B:52:0x011d, B:54:0x0126, B:56:0x0132, B:60:0x0142, B:58:0x013a, B:61:0x0144, B:63:0x014c, B:64:0x0153, B:66:0x015b, B:67:0x0162, B:75:0x01be, B:74:0x01b9, B:76:0x01c1, B:78:0x01c9, B:82:0x01e1, B:22:0x0091, B:24:0x0097, B:27:0x00a6, B:13:0x006a, B:15:0x0070, B:79:0x01cb, B:69:0x016a, B:71:0x0180), top: B:91:0x004a, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9 A[Catch: Exception -> 0x01e7, TRY_LEAVE, TryCatch #2 {Exception -> 0x01e7, blocks: (B:5:0x004a, B:7:0x0052, B:8:0x0059, B:11:0x0063, B:12:0x0067, B:16:0x0077, B:19:0x0082, B:21:0x008e, B:28:0x00a8, B:30:0x00ac, B:32:0x00b0, B:33:0x00b2, B:35:0x00ba, B:36:0x00c2, B:38:0x00ca, B:39:0x00d2, B:41:0x00da, B:42:0x00e2, B:44:0x00ea, B:46:0x00f9, B:49:0x010d, B:51:0x0119, B:52:0x011d, B:54:0x0126, B:56:0x0132, B:60:0x0142, B:58:0x013a, B:61:0x0144, B:63:0x014c, B:64:0x0153, B:66:0x015b, B:67:0x0162, B:75:0x01be, B:74:0x01b9, B:76:0x01c1, B:78:0x01c9, B:82:0x01e1, B:22:0x0091, B:24:0x0097, B:27:0x00a6, B:13:0x006a, B:15:0x0070, B:79:0x01cb, B:69:0x016a, B:71:0x0180), top: B:91:0x004a, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x014c A[Catch: Exception -> 0x01e7, TryCatch #2 {Exception -> 0x01e7, blocks: (B:5:0x004a, B:7:0x0052, B:8:0x0059, B:11:0x0063, B:12:0x0067, B:16:0x0077, B:19:0x0082, B:21:0x008e, B:28:0x00a8, B:30:0x00ac, B:32:0x00b0, B:33:0x00b2, B:35:0x00ba, B:36:0x00c2, B:38:0x00ca, B:39:0x00d2, B:41:0x00da, B:42:0x00e2, B:44:0x00ea, B:46:0x00f9, B:49:0x010d, B:51:0x0119, B:52:0x011d, B:54:0x0126, B:56:0x0132, B:60:0x0142, B:58:0x013a, B:61:0x0144, B:63:0x014c, B:64:0x0153, B:66:0x015b, B:67:0x0162, B:75:0x01be, B:74:0x01b9, B:76:0x01c1, B:78:0x01c9, B:82:0x01e1, B:22:0x0091, B:24:0x0097, B:27:0x00a6, B:13:0x006a, B:15:0x0070, B:79:0x01cb, B:69:0x016a, B:71:0x0180), top: B:91:0x004a, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x015b A[Catch: Exception -> 0x01e7, TryCatch #2 {Exception -> 0x01e7, blocks: (B:5:0x004a, B:7:0x0052, B:8:0x0059, B:11:0x0063, B:12:0x0067, B:16:0x0077, B:19:0x0082, B:21:0x008e, B:28:0x00a8, B:30:0x00ac, B:32:0x00b0, B:33:0x00b2, B:35:0x00ba, B:36:0x00c2, B:38:0x00ca, B:39:0x00d2, B:41:0x00da, B:42:0x00e2, B:44:0x00ea, B:46:0x00f9, B:49:0x010d, B:51:0x0119, B:52:0x011d, B:54:0x0126, B:56:0x0132, B:60:0x0142, B:58:0x013a, B:61:0x0144, B:63:0x014c, B:64:0x0153, B:66:0x015b, B:67:0x0162, B:75:0x01be, B:74:0x01b9, B:76:0x01c1, B:78:0x01c9, B:82:0x01e1, B:22:0x0091, B:24:0x0097, B:27:0x00a6, B:13:0x006a, B:15:0x0070, B:79:0x01cb, B:69:0x016a, B:71:0x0180), top: B:91:0x004a, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0180 A[Catch: Exception -> 0x01b8, TRY_LEAVE, TryCatch #1 {Exception -> 0x01b8, blocks: (B:69:0x016a, B:71:0x0180), top: B:89:0x016a, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01c9 A[Catch: Exception -> 0x01e7, TRY_LEAVE, TryCatch #2 {Exception -> 0x01e7, blocks: (B:5:0x004a, B:7:0x0052, B:8:0x0059, B:11:0x0063, B:12:0x0067, B:16:0x0077, B:19:0x0082, B:21:0x008e, B:28:0x00a8, B:30:0x00ac, B:32:0x00b0, B:33:0x00b2, B:35:0x00ba, B:36:0x00c2, B:38:0x00ca, B:39:0x00d2, B:41:0x00da, B:42:0x00e2, B:44:0x00ea, B:46:0x00f9, B:49:0x010d, B:51:0x0119, B:52:0x011d, B:54:0x0126, B:56:0x0132, B:60:0x0142, B:58:0x013a, B:61:0x0144, B:63:0x014c, B:64:0x0153, B:66:0x015b, B:67:0x0162, B:75:0x01be, B:74:0x01b9, B:76:0x01c1, B:78:0x01c9, B:82:0x01e1, B:22:0x0091, B:24:0x0097, B:27:0x00a6, B:13:0x006a, B:15:0x0070, B:79:0x01cb, B:69:0x016a, B:71:0x0180), top: B:91:0x004a, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x016a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x01be A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x0180, please report this as an issue */
    public e(Bundle bundle) {
        boolean z;
        boolean zHas;
        JSONObject jSONObject;
        int i2;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        JSONObject jSONObjectOptJSONObject;
        String string6;
        int i3;
        this.f90670c = null;
        this.f90671d = null;
        this.f90672e = null;
        this.f90673f = null;
        this.f90674g = null;
        this.f90675h = CLConstants.DEFAULT_LANGUAGE_PREFERENCE;
        this.f90678k = Boolean.FALSE;
        this.o = 2;
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = "";
        this.u = "";
        if (bundle == null) {
            return;
        }
        this.b = bundle;
        try {
            String string7 = bundle.getString(CLConstants.INPUT_CONFIGURATION);
            if (string7 != null) {
                this.f90670c = new JSONObject(string7);
            }
            boolean zHas2 = this.f90670c.has(CLConstants.CONFIGURATION_RESEND_AADHAAR_OTP_FEATURE);
            JSONObject jSONObject2 = this.f90670c;
            try {
                if (!zHas2) {
                    if (!jSONObject2.has(CLConstants.CONFIGURATION_RESEND_BANK_OTP_FEATURE)) {
                        zHas = this.f90670c.has(CLConstants.CONFIGURATION_AADHAAR_RESEND_OTP_LIMIT);
                        jSONObject = this.f90670c;
                        if (zHas) {
                            i3 = Integer.parseInt(jSONObject.getString(CLConstants.CONFIGURATION_AADHAAR_RESEND_OTP_LIMIT));
                            this.o = i3;
                            if (i3 > 3) {
                                this.o = 3;
                            }
                        } else if (jSONObject.has(CLConstants.CONFIGURATION_BANK_RESEND_OTP_LIMIT)) {
                            i2 = Integer.parseInt(this.f90670c.getString(CLConstants.CONFIGURATION_BANK_RESEND_OTP_LIMIT));
                            this.o = i2;
                            if (i2 > 3) {
                                this.o = 3;
                            }
                        } else {
                            this.o = 2;
                        }
                        if (this.p && this.o <= 0) {
                            this.p = false;
                        }
                        if (this.f90670c.has(CLConstants.CONFIGURATION_CAPTURE_CARD_DETAILS)) {
                            this.q = this.f90670c.getBoolean(CLConstants.CONFIGURATION_CAPTURE_CARD_DETAILS);
                        }
                        if (this.f90670c.has(CLConstants.CONFIGURATION_FORGOT_UPIPIN)) {
                            this.r = this.f90670c.getBoolean(CLConstants.CONFIGURATION_FORGOT_UPIPIN);
                        }
                        if (this.f90670c.has("payerBankName")) {
                            this.t = this.f90670c.getString("payerBankName");
                        }
                        string = bundle.getString(CLConstants.INPUT_CONTROLS);
                        if (string != null) {
                            JSONObject jSONObject3 = new JSONObject(string);
                            this.f90671d = jSONObject3;
                            string5 = jSONObject3.getString(CLConstants.FIELD_CRED_ALLOWED);
                            if (string5 != null) {
                                this.f90672e = new JSONArray(string5);
                                t();
                                jSONObjectOptJSONObject = this.f90672e.optJSONObject(0);
                                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optString("subtype", "").equals(CLConstants.CREDTYPE_MPIN)) {
                                    this.f90678k = Boolean.TRUE;
                                }
                                if (this.f90672e.length() == 1 && (((string6 = this.f90672e.getJSONObject(0).getString("subtype")) != null && string6.equals(CLConstants.CREDTYPE_IDENTITY)) || string6.equals(CLConstants.CREDTYPE_SIGNATURE))) {
                                    this.s = true;
                                }
                            }
                        }
                        string2 = bundle.getString(CLConstants.INPUT_SALT);
                        if (string2 != null) {
                            this.f90673f = new JSONObject(string2);
                        }
                        string3 = bundle.getString(CLConstants.INPUT_PAY_INFO);
                        if (string3 != null) {
                            this.f90674g = new JSONArray(string3);
                            for (int i4 = 0; i4 < this.f90674g.length(); i4++) {
                                try {
                                    if (((JSONObject) this.f90674g.get(i4)).optString("name", "").equals(v.account)) {
                                        String strOptString = ((JSONObject) this.f90674g.get(i4)).optString("value", "");
                                        this.u = strOptString;
                                        this.u = strOptString.substring(strOptString.length() - 4, this.u.length());
                                        this.u = CLConstants.MASK_CHARACTER + this.u;
                                        break;
                                    }
                                    continue;
                                } catch (Exception e2) {
                                    q.a(f90669a, e2);
                                }
                            }
                        }
                        string4 = bundle.getString(CLConstants.INPUT_LANGUAGE_PREFERENCE);
                        if (string4 != null) {
                            this.f90675h = string4;
                        }
                        this.f90676i = this.f90673f.getJSONArray(CLConstants.OUTPUT_CRED_TYPE);
                        this.f90677j = this.f90673f.getJSONArray(CLConstants.SALT_FIELD_TXN_ID);
                        return;
                    }
                    z = this.f90670c.getBoolean(CLConstants.CONFIGURATION_RESEND_BANK_OTP_FEATURE);
                    q.a(f90669a, e);
                }
                z = jSONObject2.getBoolean(CLConstants.CONFIGURATION_RESEND_AADHAAR_OTP_FEATURE);
                this.f90676i = this.f90673f.getJSONArray(CLConstants.OUTPUT_CRED_TYPE);
                this.f90677j = this.f90673f.getJSONArray(CLConstants.SALT_FIELD_TXN_ID);
                return;
            } catch (Exception e3) {
                q.a(f90669a, e3);
                return;
            }
            this.p = z;
            zHas = this.f90670c.has(CLConstants.CONFIGURATION_AADHAAR_RESEND_OTP_LIMIT);
            jSONObject = this.f90670c;
            if (zHas) {
                i3 = Integer.parseInt(jSONObject.getString(CLConstants.CONFIGURATION_AADHAAR_RESEND_OTP_LIMIT));
                this.o = i3;
                if (i3 > 3) {
                    this.o = 3;
                }
            } else {
                if (jSONObject.has(CLConstants.CONFIGURATION_BANK_RESEND_OTP_LIMIT)) {
                    i2 = Integer.parseInt(this.f90670c.getString(CLConstants.CONFIGURATION_BANK_RESEND_OTP_LIMIT));
                    this.o = i2;
                    if (i2 > 3) {
                        this.o = 3;
                    }
                    q.a(f90669a, e);
                }
                this.o = 2;
            }
            if (this.p) {
                this.p = false;
            }
            if (this.f90670c.has(CLConstants.CONFIGURATION_CAPTURE_CARD_DETAILS)) {
                this.q = this.f90670c.getBoolean(CLConstants.CONFIGURATION_CAPTURE_CARD_DETAILS);
            }
            if (this.f90670c.has(CLConstants.CONFIGURATION_FORGOT_UPIPIN)) {
                this.r = this.f90670c.getBoolean(CLConstants.CONFIGURATION_FORGOT_UPIPIN);
            }
            if (this.f90670c.has("payerBankName")) {
                this.t = this.f90670c.getString("payerBankName");
            }
            string = bundle.getString(CLConstants.INPUT_CONTROLS);
            if (string != null) {
                JSONObject jSONObject4 = new JSONObject(string);
                this.f90671d = jSONObject4;
                string5 = jSONObject4.getString(CLConstants.FIELD_CRED_ALLOWED);
                if (string5 != null) {
                    this.f90672e = new JSONArray(string5);
                    t();
                    jSONObjectOptJSONObject = this.f90672e.optJSONObject(0);
                    if (jSONObjectOptJSONObject != null) {
                        this.f90678k = Boolean.TRUE;
                    }
                    if (this.f90672e.length() == 1) {
                        this.s = true;
                    }
                }
            }
            string2 = bundle.getString(CLConstants.INPUT_SALT);
            if (string2 != null) {
                this.f90673f = new JSONObject(string2);
            }
            string3 = bundle.getString(CLConstants.INPUT_PAY_INFO);
            if (string3 != null) {
                this.f90674g = new JSONArray(string3);
                while (i4 < this.f90674g.length()) {
                    if (((JSONObject) this.f90674g.get(i4)).optString("name", "").equals(v.account)) {
                        String strOptString2 = ((JSONObject) this.f90674g.get(i4)).optString("value", "");
                        this.u = strOptString2;
                        this.u = strOptString2.substring(strOptString2.length() - 4, this.u.length());
                        this.u = CLConstants.MASK_CHARACTER + this.u;
                        break;
                        break;
                    }
                    continue;
                }
            }
            string4 = bundle.getString(CLConstants.INPUT_LANGUAGE_PREFERENCE);
            if (string4 != null) {
                this.f90675h = string4;
            }
        } catch (Exception e4) {
            q.a(f90669a, e4);
        }
    }

    private void t() {
        JSONArray jSONArray;
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = null;
        JSONObject jSONObject2 = null;
        JSONObject jSONObject3 = null;
        JSONObject jSONObject4 = null;
        JSONObject jSONObject5 = null;
        JSONObject jSONObject6 = null;
        JSONObject jSONObject7 = null;
        int i2 = 0;
        while (true) {
            int length = this.f90672e.length();
            jSONArray = this.f90672e;
            if (i2 >= length) {
                break;
            }
            try {
                String strOptString = ((JSONObject) jSONArray.get(i2)).optString("subtype", "");
                if (strOptString.equals(CLConstants.CREDTYPE_ATM)) {
                    jSONObject = this.f90672e.getJSONObject(i2);
                }
                if (strOptString.equals(CLConstants.CREDTYPE_ATMPIN)) {
                    jSONObject4 = this.f90672e.getJSONObject(i2);
                }
                if (strOptString.matches(CLConstants.CREDTYPE_OTP_SUBTYPES)) {
                    jSONObject2 = this.f90672e.getJSONObject(i2);
                }
                if (strOptString.equals(CLConstants.CREDTYPE_MPIN)) {
                    jSONObject3 = this.f90672e.getJSONObject(i2);
                }
                if (strOptString.equals(CLConstants.CREDTYPE_NMPIN)) {
                    jSONObject6 = this.f90672e.getJSONObject(i2);
                }
                if (strOptString.equals(CLConstants.CREDTYPE_AADHAAR)) {
                    jSONObject5 = this.f90672e.getJSONObject(i2);
                    if (!this.f90670c.has(CLConstants.CONFIGURATION_RESEND_AADHAAR_OTP_FEATURE)) {
                        this.p = false;
                    }
                }
                if (strOptString.equals(CLConstants.CREDTYPE_SIGNATURE)) {
                    jSONObject7 = this.f90672e.getJSONObject(i2);
                }
            } catch (Exception e2) {
                q.a(f90669a, e2);
            }
            i2++;
        }
        if (jSONArray.length() == 3 && jSONObject != null && jSONObject2 != null && jSONObject3 != null) {
            arrayList.add(jSONObject2);
            arrayList.add(jSONObject);
            arrayList.add(jSONObject3);
        }
        if (this.f90672e.length() == 3 && jSONObject4 != null && jSONObject2 != null && jSONObject3 != null) {
            arrayList.add(jSONObject2);
            arrayList.add(jSONObject4);
            arrayList.add(jSONObject3);
        }
        if (this.f90672e.length() == 3 && jSONObject5 != null && jSONObject2 != null && jSONObject3 != null) {
            arrayList.add(jSONObject5);
            arrayList.add(jSONObject2);
            arrayList.add(jSONObject3);
        }
        if (this.f90672e.length() == 2 && jSONObject2 != null && jSONObject3 != null) {
            arrayList.add(jSONObject2);
            arrayList.add(jSONObject3);
        }
        if (this.f90672e.length() == 2 && jSONObject3 != null && jSONObject6 != null) {
            arrayList.add(jSONObject3);
            arrayList.add(jSONObject6);
        }
        if (this.f90672e.length() == 2 && jSONObject3 != null && jSONObject7 != null) {
            arrayList.add(jSONObject3);
            arrayList.add(jSONObject7);
        }
        if (arrayList.size() > 0) {
            this.f90672e = new JSONArray((Collection) arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    public boolean a() {
        Boolean bool;
        Boolean bool2 = this.f90679l;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        if (this.f90672e != null) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.f90672e.length(); i2++) {
                try {
                    String string = this.f90672e.getJSONObject(i2).getString("subtype");
                    if (string != null) {
                        arrayList.add(string);
                    }
                } catch (Exception e2) {
                    q.a(f90669a, e2);
                }
            }
            if (arrayList.contains(CLConstants.CREDTYPE_OTP) || arrayList.contains(CLConstants.CREDTYPE_SMS) || arrayList.contains(CLConstants.CREDTYPE_EMAIL) || arrayList.contains(CLConstants.CREDTYPE_HOTP) || arrayList.contains(CLConstants.CREDTYPE_AADHAAR) || (arrayList.contains(CLConstants.CREDTYPE_TOTP) && arrayList.contains(CLConstants.CREDTYPE_MPIN))) {
                bool = Boolean.TRUE;
            } else {
                bool = Boolean.FALSE;
            }
        } else {
            bool = Boolean.FALSE;
        }
        this.f90679l = bool;
        return bool.booleanValue();
    }

    public void b(String str, String str2) throws JSONException {
        this.w.put(str, str2);
    }

    public JSONObject c() {
        return this.f90670c;
    }

    public JSONObject d() {
        return this.f90673f;
    }

    public JSONArray e() {
        return this.f90674g;
    }

    public Boolean f() {
        return this.f90678k;
    }

    public b g() {
        return this.n;
    }

    public HashMap<String, String> h() {
        return this.v;
    }

    public JSONObject i() {
        return this.w;
    }

    public boolean j() {
        return this.r;
    }

    public boolean k() {
        return this.q;
    }

    public boolean l() {
        return this.p;
    }

    public int m() {
        return this.o;
    }

    public JSONArray n() {
        return this.f90676i;
    }

    public JSONArray o() {
        return this.f90677j;
    }

    public JSONArray p() {
        return this.f90672e;
    }

    public String q() {
        return this.t;
    }

    public String r() {
        return this.u;
    }

    public boolean s() {
        return this.s;
    }

    public void a(String str, String str2) {
        this.v.put(str, str2);
    }

    public String b() {
        return this.f90675h;
    }

    public void a(JSONArray jSONArray) {
        this.f90676i = jSONArray;
    }

    public void b(JSONArray jSONArray) {
        this.f90672e = jSONArray;
    }

    public void a(Context context) {
        l lVar = new l();
        this.f90680m = lVar;
        try {
            this.n = new b(context, lVar);
            this.f90680m.a(this.b, context);
        } catch (Exception e2) {
            if (e2 instanceof c) {
                c cVar = (c) e2;
                ((GetCredential) context).showError(cVar.a(), cVar.b());
                throw e2;
            }
            GetCredential getCredential = (GetCredential) context;
            if (!(e2 instanceof in.org.npci.commonlibrary.c)) {
                getCredential.showError(CLConstants.ERROR_GENERIC, "Unknown error occurred");
                throw e2;
            }
            StringBuilder sb = new StringBuilder();
            in.org.npci.commonlibrary.c cVar2 = (in.org.npci.commonlibrary.c) e2;
            sb.append(cVar2.a());
            sb.append("");
            getCredential.showError(sb.toString(), cVar2.b());
            throw e2;
        }
    }
}
