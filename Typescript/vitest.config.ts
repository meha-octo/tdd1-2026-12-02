import { defineConfig } from "vitest/config"

export default defineConfig({
  test: {
    chaiConfig: {
      truncateThreshold: 0,
    },
    coverage: {
      exclude: ["src/**/*.test.ts"],
      include: ["src/**/*"],
      provider: "istanbul",
      skipFull: true,
      watermarks: {
        branches: [90, 100],
        functions: [90, 100],
        lines: [90, 100],
        statements: [90, 100],
      },
    },
    globals: true,
    include: ["src/**/*.test.ts"],
    reporters: ["verbose"],
    sequence: { shuffle: true },
  },
})
