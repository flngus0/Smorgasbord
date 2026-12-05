#version 330
#moj_import <minecraft:globals.glsl>

uniform sampler2D InSamplerSampler;

in vec2 texCoord;
out vec4 fragColor;

void main() {
    float warp = 0.45;
    float scan = 0.75;
    float scanSpeed = 2.25;

    vec2 uv = texCoord;

    vec2 dc = abs(0.5 - uv);
    dc *= dc;

    uv.x -= 0.5;
    uv.x *= 1.0 + (dc.y * (0.3 * warp));
    uv.x += 0.5;

    uv.y -= 0.5;
    uv.y *= 1.0 + (dc.x * (0.4 * warp));
    uv.y += 0.5;

    if (uv.x < 0.0 || uv.x > 1.0 ||
    uv.y < 0.0 || uv.y > 1.0) {
        fragColor = vec4(0.0, 0.0, 0.0, 1.0);
        return;
    }

    vec3 baseRgb = texture(InSamplerSampler, uv).rgb;

    float time = GameTime * 24000.0 * (scanSpeed / 20.0);

    float apply = abs(
        sin(gl_FragCoord.y - time) * 0.5 * scan
    );

    vec3 scannedRgb = mix(baseRgb, vec3(0.0), apply);

    scannedRgb *= vec3(0.82, 0.92, 1.5);

    fragColor = vec4(scannedRgb, 1.0);
}
