---
name: Aura Scientific
colors:
  surface: '#101415'
  surface-dim: '#101415'
  surface-bright: '#363a3b'
  surface-container-lowest: '#0b0f10'
  surface-container-low: '#191c1e'
  surface-container: '#1d2022'
  surface-container-high: '#272a2c'
  surface-container-highest: '#323537'
  on-surface: '#e0e3e5'
  on-surface-variant: '#e4beb1'
  inverse-surface: '#e0e3e5'
  inverse-on-surface: '#2d3133'
  outline: '#ab897d'
  outline-variant: '#5b4137'
  surface-tint: '#ffb59a'
  primary: '#ffb59a'
  on-primary: '#5a1b00'
  primary-container: '#ff5c00'
  on-primary-container: '#521800'
  inverse-primary: '#a73a00'
  secondary: '#b9c7e4'
  on-secondary: '#233148'
  secondary-container: '#3c4962'
  on-secondary-container: '#abb9d6'
  tertiary: '#00dbe9'
  on-tertiary: '#00363a'
  tertiary-container: '#00a2ac'
  on-tertiary-container: '#003135'
  error: '#ffb4ab'
  on-error: '#690005'
  error-container: '#93000a'
  on-error-container: '#ffdad6'
  primary-fixed: '#ffdbce'
  primary-fixed-dim: '#ffb59a'
  on-primary-fixed: '#370e00'
  on-primary-fixed-variant: '#802a00'
  secondary-fixed: '#d6e3ff'
  secondary-fixed-dim: '#b9c7e4'
  on-secondary-fixed: '#0d1c32'
  on-secondary-fixed-variant: '#39475f'
  tertiary-fixed: '#7df4ff'
  tertiary-fixed-dim: '#00dbe9'
  on-tertiary-fixed: '#002022'
  on-tertiary-fixed-variant: '#004f54'
  background: '#101415'
  on-background: '#e0e3e5'
  surface-variant: '#323537'
typography:
  display-lg:
    fontFamily: Geist
    fontSize: 48px
    fontWeight: '700'
    lineHeight: 56px
    letterSpacing: -0.02em
  headline-lg:
    fontFamily: Geist
    fontSize: 32px
    fontWeight: '600'
    lineHeight: 40px
    letterSpacing: -0.01em
  headline-md:
    fontFamily: Geist
    fontSize: 24px
    fontWeight: '600'
    lineHeight: 32px
  body-lg:
    fontFamily: Geist
    fontSize: 18px
    fontWeight: '400'
    lineHeight: 28px
  body-md:
    fontFamily: Geist
    fontSize: 16px
    fontWeight: '400'
    lineHeight: 24px
  label-md:
    fontFamily: JetBrains Mono
    fontSize: 14px
    fontWeight: '500'
    lineHeight: 20px
    letterSpacing: 0.05em
  label-sm:
    fontFamily: JetBrains Mono
    fontSize: 12px
    fontWeight: '500'
    lineHeight: 16px
    letterSpacing: 0.08em
  headline-lg-mobile:
    fontFamily: Geist
    fontSize: 28px
    fontWeight: '600'
    lineHeight: 36px
rounded:
  sm: 0.125rem
  DEFAULT: 0.25rem
  md: 0.375rem
  lg: 0.5rem
  xl: 0.75rem
  full: 9999px
spacing:
  unit: 4px
  gutter: 24px
  margin-desktop: 48px
  margin-mobile: 16px
  container-max: 1440px
---

## Brand & Style
This design system is built for a future-forward, data-driven climate interface. It balances the authoritative weight of a scientific institution with the sleek, high-fidelity aesthetics of modern aerospace software. The experience is designed to feel immersive and urgent yet precise and calm.

The visual language utilizes a **Glassmorphism** approach, where critical data is layered over high-resolution, atmospheric imagery. The aesthetic is clean and systematic, drawing from **Minimalism** for content clarity and **Modern Corporate** for structural reliability. The result is a "Mission Control" feel that prioritizes legibility and deep analytical insight.

## Colors
The palette is rooted in deep space and atmospheric tones. The primary **NASA Orange** has been refined to a vibrant, high-contrast hue used exclusively for critical calls to action and active data alerts. The secondary **Obsidian Blue** serves as the primary canvas, providing a sophisticated, low-glare background for long-term data monitoring.

- **Primary (Alert/Action):** A high-saturation orange for emergency alerts and active states.
- **Secondary (Base):** A deep, midnight navy for the main interface environment.
- **Tertiary (Data/Cyan):** A technical cyan for secondary metrics, active sensors, and connectivity status.
- **Neutral:** A range of cool grays and whites, optimized for maximum legibility against dark backgrounds.

## Typography
The typographic system uses **Geist** for its technical precision and modern, Swiss-inspired clarity. It provides a neutral yet premium feel that doesn't distract from complex data visualizations. 

For technical readouts, coordinates, and sensor data, **JetBrains Mono** is utilized. This monospaced addition reinforces the scientific, developer-centric nature of the product and ensures that numerical data aligns perfectly in tables and dashboard widgets. Hierarchy is established through significant weight variance rather than excessive size changes to maintain a compact, information-dense layout.

## Layout & Spacing
The system employs a **Fluid Grid** model based on a 12-column structure for desktop and a 4-column structure for mobile. A 4px baseline shift ensures all components and text blocks align to a mathematical rhythm, reflective of scientific precision.

- **Desktop:** 12 columns with 24px gutters. Content is housed in "data modules" that typically span 3, 4, or 6 columns.
- **Mobile:** 4 columns with 16px margins. High-resolution imagery remains full-bleed, while data cards utilize the safe area.
- **Density:** High-density spacing is preferred for dashboards, while editorial or storytelling sections (Climate News) utilize increased white space (padding-xl) to allow the imagery to breathe.

## Elevation & Depth
Depth is created through **Glassmorphism** and tonal layering rather than traditional drop shadows. This simulates a head-up display (HUD) projected over satellite imagery.

1.  **Base Layer:** High-resolution Earth/Atmosphere imagery or a solid #0A192F fill.
2.  **Surface Layer:** Semi-transparent panels (15-20% opacity white) with a 20px-40px backdrop blur.
3.  **Accent Outlines:** 1px solid borders at 10% opacity white to define panel edges without adding visual weight.
4.  **Active Elevation:** Elements in an "active" or "hover" state use a subtle internal glow (inner shadow) in the primary orange or tertiary cyan to indicate interaction.

## Shapes
The design system utilizes **Soft** roundedness (0.25rem / 4px). This subtle radius maintains a rigid, professional structure while preventing the UI from feeling overly aggressive or sharp. 

Buttons and input fields follow this 4px rule, while larger "Data Containers" may scale up to 8px (rounded-lg) to accommodate higher backdrop blur radii. Circular shapes are reserved strictly for status indicators (online/offline) and progress rings.

## Components
- **Buttons:** Primary buttons are solid Orange with white text. Secondary buttons use a glass background with a 1px white border. All buttons use uppercase Geist Medium for a refined, authoritative look.
- **Data Cards:** The core of the system. These use the glassmorphic style (blur + transparency) with a "Label-sm" header in JetBrains Mono.
- **Inputs:** Dark, recessed fields with a subtle 1px border that glows Cyan when focused.
- **Chips/Status:** Small, pill-shaped indicators. For example, a "CRITICAL" chip would use a subtle orange tint with bold orange text.
- **Charts:** Line and bar charts use the Tertiary Cyan for data paths, with a Primary Orange "Alert" threshold line where applicable. Grid lines in charts should be kept at 5% opacity.
- **Navigation:** A slim, vertical sidebar or a top-fixed translucent blur bar to maximize the viewing area for maps and data visualizations.