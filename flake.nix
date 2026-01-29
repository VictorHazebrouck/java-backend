{
  description = "Java 21 + Maven dev shell";

  inputs = {
    nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";
  };

  outputs =
    { self, nixpkgs }:
    let
      system = "x86_64-linux";
      pkgs = import nixpkgs { inherit system; };
    in
    {
      devShells.${system}.default = pkgs.mkShell {
        packages = [
          pkgs.openjdk21
          pkgs.maven
        ];
        shellHook = ''
          export JAVA_HOME=${pkgs.openjdk21}/lib/openjdk
          export PATH=$JAVA_HOME/bin:$PATH
        '';
      };
    };
}
