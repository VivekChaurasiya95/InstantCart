package com.nimbusds.jwt;

import androidx.transition.h;
import com.nimbusds.jose.shaded.json.JSONObject;
import com.nimbusds.jose.shaded.json.f;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class JWTClaimsSet implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f25072a;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("iss");
        hashSet.add("sub");
        hashSet.add("aud");
        hashSet.add("exp");
        hashSet.add("nbf");
        hashSet.add("iat");
        hashSet.add("jti");
        Collections.unmodifiableSet(hashSet);
    }

    public JWTClaimsSet(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.f25072a = linkedHashMap2;
        linkedHashMap2.putAll(linkedHashMap);
    }

    public static JWTClaimsSet b(String str) {
        JSONObject jSONObjectO = h.O(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : jSONObjectO.keySet()) {
            if (str2.equals("iss")) {
                linkedHashMap.put("iss", (String) h.B(jSONObjectO, "iss", String.class));
            } else if (str2.equals("sub")) {
                linkedHashMap.put("sub", (String) h.B(jSONObjectO, "sub", String.class));
            } else if (str2.equals("aud")) {
                Object obj = jSONObjectO.get("aud");
                if (obj instanceof String) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((String) h.B(jSONObjectO, "aud", String.class));
                    linkedHashMap.put("aud", arrayList);
                } else if (obj instanceof List) {
                    linkedHashMap.put("aud", h.G("aud", jSONObjectO));
                } else if (obj == null) {
                    linkedHashMap.put("aud", null);
                }
            } else if (str2.equals("exp")) {
                linkedHashMap.put("exp", new Date(h.D(jSONObjectO, "exp") * 1000));
            } else if (str2.equals("nbf")) {
                linkedHashMap.put("nbf", new Date(h.D(jSONObjectO, "nbf") * 1000));
            } else if (str2.equals("iat")) {
                linkedHashMap.put("iat", new Date(h.D(jSONObjectO, "iat") * 1000));
            } else if (str2.equals("jti")) {
                linkedHashMap.put("jti", (String) h.B(jSONObjectO, "jti", String.class));
            } else {
                linkedHashMap.put(str2, jSONObjectO.get(str2));
            }
        }
        return new JWTClaimsSet(linkedHashMap);
    }

    public final List a() throws ParseException {
        String[] strArr;
        LinkedHashMap linkedHashMap = this.f25072a;
        if (linkedHashMap.get("aud") == null) {
            strArr = null;
        } else {
            try {
                List list = (List) linkedHashMap.get("aud");
                int size = list.size();
                strArr = new String[size];
                for (int i2 = 0; i2 < size; i2++) {
                    try {
                        strArr[i2] = (String) list.get(i2);
                    } catch (ClassCastException unused) {
                        throw new ParseException("The \"aud\" claim is not a list / JSON array of strings", 0);
                    }
                }
            } catch (ClassCastException unused2) {
                throw new ParseException("The \"aud\" claim is not a list / JSON array", 0);
            }
        }
        if (strArr == null) {
            return null;
        }
        return Collections.unmodifiableList(Arrays.asList(strArr));
    }

    public final HashMap c() {
        List listUnmodifiableList;
        HashMap map = new HashMap();
        LinkedHashMap linkedHashMap = this.f25072a;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry.getValue() instanceof Date) {
                map.put(entry.getKey(), Long.valueOf(((Date) entry.getValue()).getTime() / 1000));
            } else if ("aud".equals(entry.getKey())) {
                Object obj = linkedHashMap.get("aud");
                if (obj instanceof String) {
                    listUnmodifiableList = Collections.singletonList((String) obj);
                } else {
                    try {
                        List listA = a();
                        listUnmodifiableList = listA != null ? Collections.unmodifiableList(listA) : Collections.EMPTY_LIST;
                    } catch (ParseException unused) {
                        listUnmodifiableList = Collections.EMPTY_LIST;
                    }
                }
                if (listUnmodifiableList != null && !listUnmodifiableList.isEmpty()) {
                    if (listUnmodifiableList.size() == 1) {
                        map.put("aud", listUnmodifiableList.get(0));
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(listUnmodifiableList);
                        map.put("aud", arrayList);
                    }
                }
            } else if (entry.getValue() != null) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JWTClaimsSet) {
            return Objects.equals(this.f25072a, ((JWTClaimsSet) obj).f25072a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f25072a);
    }

    public final String toString() {
        HashMap mapC = c();
        int i2 = JSONObject.f25036a;
        return JSONObject.e(mapC, f.f25041a);
    }
}
