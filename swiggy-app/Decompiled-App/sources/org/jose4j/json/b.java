package org.jose4j.json;

import androidx.compose.foundation.lazy.staggeredgrid.j;
import java.util.Map;
import org.apache.commons.io.file.d;
import org.jose4j.json.internal.json_simple.parser.ParseException;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {
    public static Map a(String str) throws JoseException {
        try {
            Object objA = new j(20).A(str);
            if (objA != null) {
                return (Map) objA;
            }
            throw new JoseException("Parsing returned null");
        } catch (ClassCastException e2) {
            d.u("Expecting a JSON object at the root but ", e2);
            return null;
        } catch (IllegalArgumentException e3) {
            e = e3;
            d.u("Parsing error: ", e);
            return null;
        } catch (ParseException e4) {
            e = e4;
            d.u("Parsing error: ", e);
            return null;
        }
    }
}
