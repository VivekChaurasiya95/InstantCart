package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.j0;
import j$.util.DesugarTimeZone;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f18287a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

    @Override // com.google.android.exoplayer2.upstream.j0
    public final Object k(Uri uri, com.google.android.exoplayer2.upstream.k kVar) throws IOException {
        String line = new BufferedReader(new InputStreamReader(kVar, com.google.common.base.i.f22913c)).readLine();
        try {
            Matcher matcher = f18287a.matcher(line);
            if (!matcher.matches()) {
                String strValueOf = String.valueOf(line);
                throw ParserException.b(strValueOf.length() != 0 ? "Couldn't parse timestamp: ".concat(strValueOf) : new String("Couldn't parse timestamp: "), null);
            }
            String strGroup = matcher.group(1);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
            long time = simpleDateFormat.parse(strGroup).getTime();
            if (!"Z".equals(matcher.group(2))) {
                long j2 = "+".equals(matcher.group(4)) ? 1L : -1L;
                long j3 = Long.parseLong(matcher.group(5));
                String strGroup2 = matcher.group(7);
                time -= (((j3 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60000) * j2;
            }
            return Long.valueOf(time);
        } catch (ParseException e2) {
            throw ParserException.b(null, e2);
        }
    }
}
