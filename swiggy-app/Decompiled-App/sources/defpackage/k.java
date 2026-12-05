package defpackage;

import com.bureau.devicefingerprint.security.SecureJNI;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.facebook.appevents.c;
import com.facebook.appevents.ml.g;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.moengage.core.internal.utils.a;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.swiggy.android.commonsui.ui.fragment.e;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.TreeMap;
import java.util.zip.GZIPOutputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f87249a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f87250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f87251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f87252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f87253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f87254g;

    public k(a aVar, e eVar) {
        Deobfuscator$devicefingerprint$Release.getString(-49784816522627L);
        Deobfuscator$devicefingerprint$Release.getString(-49913665541507L);
        this.f87249a = aVar;
        this.b = eVar;
        String string = Deobfuscator$devicefingerprint$Release.getString(-50038219593091L);
        try {
            string = SecureJNI.f15735a.getPKP1c();
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
        }
        this.f87250c = string;
        String string2 = Deobfuscator$devicefingerprint$Release.getString(-50042514560387L);
        try {
            string2 = SecureJNI.f15735a.getPKP2c();
        } catch (Throwable th2) {
            ExceptionSafeExecutorKt.logError(th2);
        }
        this.f87251d = string2;
        String string3 = Deobfuscator$devicefingerprint$Release.getString(-50046809527683L);
        try {
            string3 = SecureJNI.f15735a.getPKP3c();
        } catch (Throwable th3) {
            ExceptionSafeExecutorKt.logError(th3);
        }
        this.f87252e = string3;
    }

    public final String a(Object obj) throws JSONException, BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Gson gsonCreate = new GsonBuilder().serializeNulls().disableHtmlEscaping().create();
        String json = gsonCreate == null ? gsonCreate.toJson(obj) : GsonInstrumentation.toJson(gsonCreate, obj);
        Deobfuscator$devicefingerprint$Release.getString(-50210018284931L);
        json.getClass();
        JSONObject jSONObject = new JSONObject(json);
        TreeMap treeMap = new TreeMap();
        if (!jSONObject.equals(JSONObject.NULL)) {
            treeMap = g.i(jSONObject);
        }
        String str = this.f87252e;
        String str2 = this.f87251d;
        treeMap.put(str2, str);
        String json2 = gsonCreate == null ? gsonCreate.toJson(treeMap) : GsonInstrumentation.toJson(gsonCreate, treeMap);
        MessageDigest messageDigest = MessageDigest.getInstance(Deobfuscator$devicefingerprint$Release.getString(-50300212598147L));
        Deobfuscator$devicefingerprint$Release.getString(-50334572336515L);
        json2.getClass();
        Charset charset = Charsets.UTF_8;
        byte[] bytes = json2.getBytes(charset);
        Deobfuscator$devicefingerprint$Release.getString(-50484896191875L);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        Deobfuscator$devicefingerprint$Release.getString(-50673874752899L);
        bArrDigest.getClass();
        treeMap.put(this.f87250c, com.bureau.base.g.d(bArrDigest));
        treeMap.remove(str2);
        String json3 = gsonCreate == null ? gsonCreate.toJson(treeMap) : GsonInstrumentation.toJson(gsonCreate, treeMap);
        if (json3 == null) {
            json3 = Deobfuscator$devicefingerprint$Release.getString(-50205723317635L);
        }
        byte[] bytes2 = json3.getBytes(charset);
        Deobfuscator$devicefingerprint$Release.getString(-50699644556675L);
        bytes2.getClass();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                byte[] bytes3 = json3.getBytes(charset);
                Deobfuscator$devicefingerprint$Release.getString(-50888623117699L);
                bytes3.getClass();
                gZIPOutputStream.write(bytes3);
                gZIPOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Deobfuscator$devicefingerprint$Release.getString(-51077601678723L);
                byteArray.getClass();
                bytes2 = byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.j(gZIPOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            ExceptionSafeExecutorKt.logError(th3);
        }
        String str3 = this.f87254g;
        if (str3 == null) {
            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-50124118939011L));
            throw null;
        }
        String str4 = this.f87253f;
        if (str4 == null) {
            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-50051104494979L));
            throw null;
        }
        this.f87249a.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-51193565795715L);
        Deobfuscator$devicefingerprint$Release.getString(-51227925534083L);
        Deobfuscator$devicefingerprint$Release.getString(-51275170174339L);
        Charset charset2 = StandardCharsets.UTF_8;
        Deobfuscator$devicefingerprint$Release.getString(-51313824880003L);
        charset2.getClass();
        byte[] bytes4 = str3.getBytes(charset2);
        Deobfuscator$devicefingerprint$Release.getString(-51339594683779L);
        bytes4.getClass();
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes4, Deobfuscator$devicefingerprint$Release.getString(-51528573244803L));
        Deobfuscator$devicefingerprint$Release.getString(-51545753113987L);
        byte[] bytes5 = str4.getBytes(charset2);
        Deobfuscator$devicefingerprint$Release.getString(-51571522917763L);
        bytes5.getClass();
        Cipher cipher = Cipher.getInstance(Deobfuscator$devicefingerprint$Release.getString(-52095508927875L));
        cipher.init(1, secretKeySpec, new IvParameterSpec(bytes5));
        byte[] bArrDoFinal = cipher.doFinal(bytes2);
        Deobfuscator$devicefingerprint$Release.getString(-52185703241091L);
        bArrDoFinal.getClass();
        return com.bureau.base.g.a(bArrDoFinal);
    }
}
